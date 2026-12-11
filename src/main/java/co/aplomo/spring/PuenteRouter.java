package co.aplomo.spring;

import co.aplomo.web.Router;
import com.sun.net.httpserver.HttpHandler;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Migración a Spring Boot, paso 2 (RNF-011, RF-002): Tomcat recibe cada petición y se la entrega
 * al Router de siempre. Las secciones pasarán a @Controller en los pasos 4 a 7.
 */
public final class PuenteRouter extends HttpServlet {
    private final transient HttpHandler router;

    /** Usa el Router real con sus servicios. */
    public PuenteRouter() {
        this(new Router());
    }

    /** Permite probar el puente con otro manejador (RNF-011). */
    public PuenteRouter(HttpHandler router) {
        this.router = router;
    }

    /** Entrega la petición al Router y cierra la respuesta. */
    @Override
    protected void service(HttpServletRequest peticion, HttpServletResponse respuesta) throws IOException {
        IntercambioServlet intercambio = new IntercambioServlet(peticion, respuesta);
        try {
            router.handle(intercambio);
        } finally {
            intercambio.close();
        }
    }
}
