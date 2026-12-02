package ru.belov.ourabroad.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Переключает MVC на {@link AntPathMatcher}, чтобы springdoc зарегистрировал ресурсы Swagger UI.
 * См. {@code spring.mvc.pathmatch.matching-strategy} и openspec/docs/ssot/layers.md.
 */
@Configuration
@Order(Ordered.LOWEST_PRECEDENCE)
public class SpringdocCompatiblePathMatchConfiguration implements WebMvcConfigurer {

    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {
        configurer.setPathMatcher(new AntPathMatcher());
    }
}
