package ru.belov.ourabroad;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Точка входа Spring Boot: поднимает контекст приложения.
 * См. openspec/docs/ssot/layers.md.
 */
@SpringBootApplication
public class OurAbroadApplication {

    public static void main(String[] args) {
        SpringApplication.run(OurAbroadApplication.class, args);
    }

}
