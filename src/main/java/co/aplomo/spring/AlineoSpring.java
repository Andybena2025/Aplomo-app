package co.aplomo.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import java.util.Map;

/**
 * Migración a Spring Boot, paso 2 (RNF-008, RNF-011): arranque con Spring Boot y Tomcat.
 * Todas las rutas siguen pasando por el Router mediante PuenteRouter.
 */
@SpringBootApplication
public class AlineoSpring {

    /** Registra el puente para todas las rutas ("/*" gana a las de Spring). */
    @Bean
    public ServletRegistrationBean<PuenteRouter> puenteRouter() {
        ServletRegistrationBean<PuenteRouter> registro = new ServletRegistrationBean<>(new PuenteRouter(), "/*");
        registro.setName("puenteRouter");
        registro.setLoadOnStartup(1);
        return registro;
    }

    /**
     * Pool de conexiones a MySQL con los mismos datos de config/db.properties (migración, paso 3, RNF-001).
     */
    @Bean(destroyMethod = "close")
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
    @org.springframework.context.event.EventListener(org.springframework.context.event.ContextClosedEvent.class)
    public void soltarPool() {
        co.aplomo.db.Conexion.usarPool(null);
    }

    /**
     * Inicia Spring Boot en el puerto pedido, escuchando en toda la red local.
     */
    public static ConfigurableApplicationContext iniciar(int puerto, String... args) {
        SpringApplication aplicacion = new SpringApplication(AlineoSpring.class);
        aplicacion.setDefaultProperties(Map.of(
                "server.port", String.valueOf(puerto),
                "server.address", "0.0.0.0"));
        return aplicacion.run(args);
    }
}
