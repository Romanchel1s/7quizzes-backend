package it.sevenbits.sixthpractice.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.flyway.FlywayDataSource;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class QuizzDataBaseConfig {
    @Bean
    @Qualifier("quizzDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.quizz")
    @FlywayDataSource
    public DataSource quizzDataSource() {
        return DataSourceBuilder.create().build();
    }
    @Bean
    @Qualifier("quizzJdbcOperations")
    public JdbcOperations quizzJdbcOperations(@Qualifier("quizzDataSource") final DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
