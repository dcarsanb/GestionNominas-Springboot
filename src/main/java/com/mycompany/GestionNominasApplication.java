package com.mycompany;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de arranque. @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan.
 * Escanea este paquete y todos los de debajo (business y web).
 */
@SpringBootApplication
public class GestionNominasApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionNominasApplication.class, args);
    }
}