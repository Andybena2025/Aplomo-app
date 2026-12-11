package co.aplomo.spring;

import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpContext;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpPrincipal;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Migración a Spring Boot, paso 2 (RNF-011): presenta una petición de Tomcat como el HttpExchange
 * que el Router ya conoce, para que todas las rutas, permisos (RF-002) y CSRF sigan iguales.
 */
public final class IntercambioServlet extends HttpExchange {
    private final HttpServletRequest peticion;
    private final HttpServletResponse respuesta;
    private final Headers encabezadosPeticion = new Headers();
    private final Headers encabezadosRespuesta = new Headers();
    private final Map<String, Object> atributos = new HashMap<>();
    private InputStream entrada;
    private OutputStream salida;
    private int codigo = -1;

    /**
     * Copia los encabezados de la petición de Tomcat (RNF-011).
     */
    public IntercambioServlet(HttpServletRequest peticion, HttpServletResponse respuesta) throws IOException {
        this.peticion = peticion;
        this.respuesta = respuesta;
        for (String nombre : Collections.list(peticion.getHeaderNames()))
            for (String valor : Collections.list(peticion.getHeaders(nombre))) encabezadosPeticion.add(nombre, valor);
        this.entrada = peticion.getInputStream();
        this.salida = respuesta.getOutputStream();
    }

    /** Encabezados recibidos del navegador. */
    @Override
    public Headers getRequestHeaders() {
        return encabezadosPeticion;
    }

    /** Encabezados que el Router quiere enviar. */
    @Override
    public Headers getResponseHeaders() {
        return encabezadosRespuesta;
    }

    /** Ruta y consulta tal como llegaron, sin decodificar. */
    @Override
    public URI getRequestURI() {
        String consulta = peticion.getQueryString();
        return URI.create(peticion.getRequestURI() + (consulta == null ? "" : "?" + consulta));
    }

    /** GET, POST, etc. */
    @Override
    public String getRequestMethod() {
        return peticion.getMethod();
    }

    /** No hay contexto del servidor del JDK en Spring. */
    @Override
    public HttpContext getHttpContext() {
        return null;
    }

    /** Termina la respuesta. */
    @Override
    public void close() {
        try {
            salida.close();
        } catch (IOException ignorada) {
            // El navegador cerró la conexión; no hay nada más que enviar.
        }
    }

    /** Cuerpo de la petición (formularios y fotos sin procesar). */
    @Override
    public InputStream getRequestBody() {
        return entrada;
    }

    /** Cuerpo de la respuesta. */
    @Override
    public OutputStream getResponseBody() {
        return salida;
    }

    /**
     * Envía el estado y los encabezados con las mismas reglas del HttpServer del JDK:
     * largo -1 = sin cuerpo, 0 = largo desconocido.
     */
    @Override
    public void sendResponseHeaders(int estado, long largo) {
        codigo = estado;
        respuesta.setStatus(estado);
        for (Map.Entry<String, List<String>> fila : encabezadosRespuesta.entrySet())
            for (String valor : fila.getValue()) respuesta.addHeader(fila.getKey(), valor);
        if (largo > 0) respuesta.setContentLengthLong(largo);
        else if (largo < 0) respuesta.setContentLengthLong(0);
    }

    /** Dirección del navegador (se usa para limitar solicitudes). */
    @Override
    public InetSocketAddress getRemoteAddress() {
        return new InetSocketAddress(peticion.getRemoteAddr(), peticion.getRemotePort());
    }

    /** Estado enviado, o -1 si aún no se envió. */
    @Override
    public int getResponseCode() {
        return codigo;
    }

    /** Dirección local del servidor. */
    @Override
    public InetSocketAddress getLocalAddress() {
        return new InetSocketAddress(peticion.getLocalAddr(), peticion.getLocalPort());
    }

    /** Protocolo, por ejemplo HTTP/1.1. */
    @Override
    public String getProtocol() {
        return peticion.getProtocol();
    }

    /** Atributo guardado durante esta petición. */
    @Override
    public Object getAttribute(String nombre) {
        return atributos.get(nombre);
    }

    /** Guarda un atributo durante esta petición. */
    @Override
    public void setAttribute(String nombre, Object valor) {
        atributos.put(nombre, valor);
    }

    /** Cambia los flujos de entrada o salida. */
    @Override
    public void setStreams(InputStream nuevaEntrada, OutputStream nuevaSalida) {
        if (nuevaEntrada != null) entrada = nuevaEntrada;
        if (nuevaSalida != null) salida = nuevaSalida;
    }

    /** No se usa autenticación del servidor del JDK. */
    @Override
    public HttpPrincipal getPrincipal() {
        return null;
    }
}
