package co.aplomo.spring;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.io.IOException;

/**
 * Migración a Spring Boot, paso 4 (RF-001a, RF-001b, RF-001c): Spring decide las rutas de ingreso,
 * salida y Mi cuenta. La sesión, el CSRF y los permisos se siguen revisando en el servidor (RF-002).
 */
@Controller
public class AccesoControlador {
    private final RouterActual router;

    /** Recibe el Router compartido. */
    public AccesoControlador(RouterActual router) {
        this.router = router;
    }

    /** Página y formulario de ingreso. */
    @RequestMapping(path = "/login", method = {RequestMethod.GET, RequestMethod.POST})
    public void login(HttpServletRequest peticion, HttpServletResponse respuesta) throws IOException {
        router.get().login(new IntercambioServlet(peticion, respuesta));
    }

    /** Cerrar sesión, contraseña temporal y Mi cuenta. */
    @RequestMapping(path = {"/logout", "/cuenta", "/cuenta/**"}, method = {RequestMethod.GET, RequestMethod.POST})
    public void cuenta(HttpServletRequest peticion, HttpServletResponse respuesta) throws IOException {
        router.get().cuenta(new IntercambioServlet(peticion, respuesta));
    }
}
