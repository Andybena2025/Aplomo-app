package co.aplomo.spring;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;

/**
 * Migración a Spring Boot (RNF-011): toda ruta que aún no tiene controlador propio pasa al Router
 * de siempre. Spring prefiere las rutas más específicas, así que esta va de última.
 */
@Controller
public class RestoControlador {
    private final RouterActual router;

    /** Recibe el Router compartido. */
    public RestoControlador(RouterActual router) {
        this.router = router;
    }

    /** Entrega la petición completa al Router. */
    @RequestMapping(path = "/**")
    public void resto(HttpServletRequest peticion, HttpServletResponse respuesta) throws IOException {
        router.get().handle(new IntercambioServlet(peticion, respuesta));
    }
}
