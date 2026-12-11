package co.aplomo;

import java.io.IOException;

/**
 * RNF-008, RF-001a: arranque de ALINEO con Spring Boot (migración, paso 2).
 */
public final class App {
    private App() {
    }

    /**
     * Inicia ALINEO en el puerto 8080 y registra el control de acceso central (RF-002).
     */
    public static void main(String[] args) throws IOException {
        if ((args.length == 1 || args.length == 2) &&
                (args[0].equals("--cargar-demo") || args[0].equals("--reiniciar-demo"))) {
            if (args.length == 2)
                System.setProperty("aplomo.demo.fecha", java.time.LocalDate.parse(args[1]).toString());
            co.aplomo.instalacion.Demo.ejecutar(args[0].equals("--reiniciar-demo"));
            return;
        }
        if (args.length == 1 && args[0].equals("--cargar-demo-entorno")) {
            co.aplomo.instalacion.Demo.ejecutarEntorno();
            return;
        }
        try (var conexion = co.aplomo.db.Conexion.obtener()) {
            co.aplomo.db.Esquema.verificar(conexion);
        } catch (java.sql.SQLException error) {
            throw new IllegalStateException(
                    "No pudimos conectar con la base de datos. Revisa MySQL y la configuración.");
        }
        int puerto = co.aplomo.config.Config.puerto();
        // Migración a Spring Boot, paso 2: Tomcat atiende y entrega cada petición al Router.
        co.aplomo.spring.AlineoSpring.iniciar(puerto);
        System.out.println("ALINEO. corriendo en http://0.0.0.0:" + puerto + " (accesible desde la red local)");
    }
}
