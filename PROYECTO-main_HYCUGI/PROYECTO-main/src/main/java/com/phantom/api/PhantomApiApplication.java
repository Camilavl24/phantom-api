package com.phantom.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la API REST - Tienda Gamer PHANTOM
 * Arquitectura en capas: Controller → Service → Repository
 */
@SpringBootApplication
public class PhantomApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(PhantomApiApplication.class, args);
    }
}
