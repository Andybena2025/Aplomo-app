package co.aplomo.db;

import co.aplomo.config.Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.sql.DataSource;

/**
 * Entrega conexiones JDBC a la base de datos rula_ergonomia. Cada peticion pide su propia conexion y la cierra al
 * terminar (RNF-001). Con Spring Boot (migración, paso 3) las conexiones salen de un pool; cerrar una conexión
 * la devuelve al pool.
 */
public class Conexion {
    private static volatile DataSource pool;

    private Conexion() {
    }

    /**
     * Usa el pool de Spring para las conexiones siguientes; null vuelve a abrir conexiones sueltas. RNF-001.
     */
    public static void usarPool(DataSource nuevo) {
        pool = nuevo;
    }

    /**
     * Abre y devuelve una conexion nueva a MySQL. Quien la llame debe cerrarla. RNF-011.
     */
    public static Connection obtener() throws SQLException {
        DataSource actual = pool;
        if (actual != null) return actual.getConnection();

        // RNF-001: el hilo HTTP de Maven puede no descubrir proveedores JDBC automáticamente.
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException error) {
            throw new SQLException("No está disponible el controlador de MySQL.", error);
        }
        return DriverManager.getConnection(Config.url(), Config.usuario(), Config.clave());
    }
}
