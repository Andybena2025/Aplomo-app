package co.aplomo.spring;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.web.servlet.context.ServletWebServerApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Migración a Spring Boot, paso 2: Spring arranca y el Router responde igual (RNF-011).
 */
class PuenteRouterTest {
    private static ConfigurableApplicationContext contexto;
    private static String raiz;
    private static final HttpClient CLIENTE = HttpClient.newHttpClient();

    @BeforeAll
    static void arrancar() {
        contexto = AlineoSpring.iniciar(0);
        int puerto = ((ServletWebServerApplicationContext) contexto).getWebServer().getPort();
        raiz = "http://localhost:" + puerto;
    }

    @AfterAll
    static void detener() {
        if (contexto != null) contexto.close();
        // Al apagar Spring, Conexion vuelve a conexiones sueltas para las demás pruebas.
        try (var conexion = co.aplomo.db.Conexion.obtener()) {
            assertTrue(!conexion.toString().startsWith("HikariProxyConnection"));
        } catch (java.sql.SQLException error) {
            throw new AssertionError(error);
        }
    }

    private HttpResponse<String> get(String ruta) throws Exception {
        return CLIENTE.send(HttpRequest.newBuilder(URI.create(raiz + ruta)).GET().build(),
                HttpResponse.BodyHandlers.ofString());
    }

    @Test
    void lasConexionesSalenDelPool() throws Exception {
        try (var conexion = co.aplomo.db.Conexion.obtener()) {
            assertTrue(conexion.isValid(2));
            assertTrue(conexion.toString().startsWith("HikariProxyConnection"), conexion.toString());
        }
    }

    @Test
    void loginSeVeComoAntes() throws Exception {
        var respuesta = get("/login");
        assertEquals(200, respuesta.statusCode());
        assertTrue(respuesta.body().contains("ALINEO"));
    }

    @Test
    void sinSesionRedirigeAlLogin() throws Exception {
        var respuesta = get("/empresas");
        assertEquals(303, respuesta.statusCode());
        assertTrue(respuesta.headers().firstValue("Location").orElse("").contains("/login"));
    }

    @Test
    void cssSaleDelRouter() throws Exception {
        var respuesta = get("/static/css/aplomo.css");
        assertEquals(200, respuesta.statusCode());
        assertTrue(respuesta.headers().firstValue("Content-Type").orElse("").contains("css"));
    }

    @Test
    void formularioConCookieYCsrfLlegaAlRouter() throws Exception {
        var cliente = HttpClient.newBuilder()
                .cookieHandler(new java.net.CookieManager(null, java.net.CookiePolicy.ACCEPT_ALL)).build();
        var ingreso = cliente.send(HttpRequest.newBuilder(URI.create(raiz + "/login")).GET().build(),
                HttpResponse.BodyHandlers.ofString());
        var csrf = java.util.regex.Pattern.compile("name=\"csrf\" value=\"([^\"]+)\"").matcher(ingreso.body());
        assertTrue(csrf.find());
        var respuesta = cliente.send(HttpRequest.newBuilder(URI.create(raiz + "/login"))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString("csrf=" + csrf.group(1) +
                        "&correo=nadie.puente%40rula.local&clave=NoExiste2026")).build(),
                HttpResponse.BodyHandlers.ofString());
        // Ingreso fallido = 401 con el mensaje genérico, igual que con el servidor del JDK (RF-001a).
        assertEquals(401, respuesta.statusCode());
        assertTrue(!respuesta.body().contains("El formulario venció"), "el CSRF debe ser válido");
    }

    @Test
    void postSinCsrfNoRompeElServidor() throws Exception {
        var respuesta = CLIENTE.send(HttpRequest.newBuilder(URI.create(raiz + "/login"))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString("correo=x%40y.co&clave=mala")).build(),
                HttpResponse.BodyHandlers.ofString());
        assertTrue(respuesta.statusCode() < 500, "estado " + respuesta.statusCode());
    }
}
