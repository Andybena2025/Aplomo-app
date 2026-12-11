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
