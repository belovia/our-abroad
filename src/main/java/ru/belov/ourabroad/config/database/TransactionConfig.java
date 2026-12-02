package ru.belov.ourabroad.config.database;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

/**
 * Менеджер транзакций JDBC ({@link DataSourceTransactionManager}) для сценариев.
 * См. openspec/docs/ssot/layers.md и openspec/docs/ssot/persistence.md.
 */
@Configuration
@EnableTransactionManagement
public class TransactionConfig {


    @Bean
    public PlatformTransactionManager transactionManager(DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }
}