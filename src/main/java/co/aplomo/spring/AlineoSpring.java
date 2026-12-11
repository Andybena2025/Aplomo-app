package co.aplomo.spring;

import co.aplomo.web.Router;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.EventListener;

import java.util.Map;

/**
 * Migración a Spring Boot (RNF-008, RNF-011): arranque con Spring Boot y Tomcat.
 * Los controladores de este paquete deciden las rutas; las que faltan pasan al Router (RestoControlador).
 */
@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class AlineoSpring {

    /**
     * Pool de conexiones a MySQL con los mismos datos de config/db.properties (paso 3, RNF-001).
     * Las pruebas HTTP lo apagan para usar sus propias conexiones.
     */
    @Bean(destroyMethod = "close")
    @ConditionalOnProperty(name = "alineo.pool.activo", havingValue = "true", matchIfMissing = true)
    public com.zaxxer.hikari.HikariDataSource fuenteDatos() {
        var config = new com.zaxxer.hikari.HikariConfig();
        config.setJdbcUrl(co.aplomo.config.Config.url());
        config.setUsername(co.aplomo.config.Config.usuario());
        config.setPassword(co.aplomo.config.Config.clave());
        config.setDriverClassName("com.mysql.cj.jdbc.Driver");
        config.setMaximumPoolSize(10);
        config.setPoolName("alineo");
        var fuente = new com.zaxxer.hikari.HikariDataSource(config);
        co.aplomo.db.Conexion.usarPool(fuente);
        return fuente;
    }

    /**
     * Al apagar Spring, las conexiones vuelven a abrirse sueltas antes de cerrar el pool (RNF-001).
     */
    @EventListener(ContextClosedEvent.class)
    public void soltarPool() {
        co.aplomo.db.Conexion.usarPool(null);
    }

    /**
     * Inicia Spring Boot con el Router real, escuchando en toda la red local.
     */
    public static ConfigurableApplicationContext iniciar(int puerto, String... args) {
        return iniciar(puerto, new RouterActual(new Router()), true, args);
    }

    /**
     * Inicia Spring Boot con el Router indicado; pool=false deja las conexiones como antes (pruebas, RNF-011).
     */
    public static ConfigurableApplicationContext iniciar(int puerto, RouterActual router, boolean pool,
            String... args) {
        SpringApplication aplicacion = new SpringApplication(AlineoSpring.class);
        aplicacion.setDefaultProperties(Map.of(
                "server.port", String.valueOf(puerto),
                "server.address", "0.0.0.0",
                "alineo.pool.activo", String.valueOf(pool)));
        aplicacion.addInitializers(contexto -> contexto.getBeanFactory().registerSingleton("routerActual", router));
        return aplicacion.run(args);
    }
}
