package co.aplomo.spring;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.io.IOException;

/**
 * Migración a Spring Boot, paso 7 (RF-014 a RF-023, RNF-006, RF-002): Spring decide la evaluación guiada
 * y las fotos. Las fotos (multipart) llegan intactas porque el multipart de Spring está apagado.
 */
@Controller
public class EvaluacionesControlador {
    private final RouterActual router;

    /** Recibe el Router compartido. */
    public EvaluacionesControlador(RouterActual router) {
        this.router = router;
    }

    /** Evaluación, cálculo RULA, fotos y su visor protegido. */
    @RequestMapping(path = {"/evaluaciones/**", "/fotos/**"}, method = {RequestMethod.GET, RequestMethod.POST})
    public void evaluaciones(HttpServletRequest peticion, HttpServletResponse respuesta) throws IOException {
        router.get().evaluaciones(new IntercambioServlet(peticion, respuesta));
    }
}
