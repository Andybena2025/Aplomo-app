package co.aplomo.soporte;

import co.aplomo.spring.AlineoSpring;
import co.aplomo.spring.RouterActual;
import co.aplomo.web.Router;
import org.springframework.boot.web.servlet.context.ServletWebServerApplicationContext;

/**
 * Un solo Spring Boot para todas las pruebas HTTP; cada prueba pone su Router con datos aislados.
 * Conserva createContext/removeContext para que las pruebas que cambian el Router sigan igual.
 */
public final class ServidorPrueba {
    private static ServidorPrueba compartido;
    private final RouterActual router;
    private final int puerto;

    private ServidorPrueba(RouterActual router, int puerto) {
        this.router = router;
        this.puerto = puerto;
    }

    /** Arranca Spring la primera vez (sin pool: las pruebas usan sus conexiones). */
    public static synchronized ServidorPrueba compartido() {
        if (compartido == null) {
            RouterActual router = new RouterActual(null);
            var contexto = AlineoSpring.iniciar(0, router, false);
            int puerto = ((ServletWebServerApplicationContext) contexto).getWebServer().getPort();
            compartido = new ServidorPrueba(router, puerto);
        }
        return compartido;
    }

    /** Puerto local de Spring. */
    public int puerto() {
        return puerto;
    }

    /** Pone el Router que atiende las peticiones de la prueba. */
    public void createContext(String ruta, Router nuevo) {
        router.set(nuevo);
    }

    /** Quita el Router de la prueba. */
    public void removeContext(String ruta) {
        router.set(null);
    }
}
