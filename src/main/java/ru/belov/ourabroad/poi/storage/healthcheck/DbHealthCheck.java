package ru.belov.ourabroad.poi.storage.healthcheck;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

/**
 * Проверка БД при старте контекста: конструктор выполняет {@code select 1} через {@link JdbcTemplate}.
 * См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/layers.md.
 */
@Component
public class DbHealthCheck {


    public DbHealthCheck(JdbcTemplate jdbcTemplate) {
        jdbcTemplate.execute("select 1");
    }
}
