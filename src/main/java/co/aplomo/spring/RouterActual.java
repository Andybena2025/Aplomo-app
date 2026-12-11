package co.aplomo.spring;

import co.aplomo.web.Router;

/**
 * Migración a Spring Boot (RNF-011): guarda el Router que usan los controladores de Spring.
 * La app real lo fija una vez; las pruebas HTTP lo cambian entre una prueba y otra.
 */
public final class RouterActual {
    private volatile Router router;

    /** Crea el contenedor con un Router inicial. */
    public RouterActual(Router router) {
        this.router = router;
    }

    /** Router que atiende ahora. */
    public Router get() {
        return router;
    }

    /** Cambia el Router (solo pruebas). */
    public void set(Router nuevo) {
        router = nuevo;
    }
}
