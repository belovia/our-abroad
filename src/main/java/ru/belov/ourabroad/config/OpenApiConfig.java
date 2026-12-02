package ru.belov.ourabroad.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Метаданные OpenAPI для springdoc: заголовок, описание и версия API.
 * См. openspec/docs/ssot/layers.md.
 */
@Configuration
public class OpenApiConfig {

    /** Бин описания OpenAPI, который публикует springdoc. */
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Our Abroad API")
                        .description("REST API for the Our Abroad application.")
                        .version("0.0.1"));
    }
}
