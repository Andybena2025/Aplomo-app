package co.aplomo.spring;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.io.IOException;

/**
 * Migración a Spring Boot, paso 5 (RF-004 a RF-009, RF-002): Spring decide las rutas de Empresas
 * (con sedes, salones, áreas, cargos y puestos) y de Usuarios. Los permisos se revisan en el servidor.
 */
@Controller
public class EmpresasControlador {
    private final RouterActual router;

    /** Recibe el Router compartido. */
    public EmpresasControlador(RouterActual router) {
        this.router = router;
    }

    /** Empresas y su estructura: listas, detalle, formularios y activar/desactivar. */
    @RequestMapping(path = {"/empresas/**", "/sedes/**", "/salones/**", "/areas/**", "/cargos/**", "/puestos/**"},
            method = {RequestMethod.GET, RequestMethod.POST})
    public void empresas(HttpServletRequest peticion, HttpServletResponse respuesta) throws IOException {
        router.get().empresasYUsuarios(new IntercambioServlet(peticion, respuesta));
    }

    /** Cuentas (solo Administrador). */
    @RequestMapping(path = "/usuarios/**", method = {RequestMethod.GET, RequestMethod.POST})
    public void usuarios(HttpServletRequest peticion, HttpServletResponse respuesta) throws IOException {
        router.get().empresasYUsuarios(new IntercambioServlet(peticion, respuesta));
    }
}
