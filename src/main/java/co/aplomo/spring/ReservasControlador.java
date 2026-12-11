package co.aplomo.spring;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.io.IOException;

/**
 * Migración a Spring Boot, paso 6 (RF-010 a RF-013, RF-033, RF-002): Spring decide Reservas, Visitas,
 * Mi agenda, notas, avisos y solicitudes de visita. Los permisos se siguen revisando en el servidor.
 */
@Controller
public class ReservasControlador {
    private final RouterActual router;

    /** Recibe el Router compartido. */
    public ReservasControlador(RouterActual router) {
        this.router = router;
    }

    /** Reservas, visitas, agenda y sus mensajes. */
    @RequestMapping(path = {"/reservas/**", "/visitas/**", "/agenda/**", "/notas/**", "/avisos/**",
            "/solicitar-visita/**", "/solicitudes-visita/**"}, method = {RequestMethod.GET, RequestMethod.POST})
    public void reservas(HttpServletRequest peticion, HttpServletResponse respuesta) throws IOException {
        router.get().reservasYAgenda(new IntercambioServlet(peticion, respuesta));
    }
}
