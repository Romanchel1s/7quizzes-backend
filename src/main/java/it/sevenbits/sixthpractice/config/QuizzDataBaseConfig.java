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
/**
 * QuizzDataBaseConfig is a configuration class for setting up database-related beans.
 */
@Configuration
public class QuizzDataBaseConfig {
    /**
     * Creates a `DataSource` bean for the "seven-quizzes" database.
     * @return a `DataSource` for the "seven-quizzes" database
     */
    @Bean
    @FlywayDataSource
    @Qualifier("quizzDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.seven-quizzes")
    public DataSource quizzDataSource() {
        return DataSourceBuilder.create().build();
    }
    /**
     * Creates a `JdbcOperations` bean using the specified `DataSource`.
     * @param dataSource the `DataSource` for creating the `JdbcOperations`
     * @return a `JdbcOperations` instance for interacting with the database
     */
    @Bean
    @Qualifier("quizzJdbcOperations")
    public JdbcOperations quizzJdbcOperations(@Qualifier("quizzDataSource") final DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
