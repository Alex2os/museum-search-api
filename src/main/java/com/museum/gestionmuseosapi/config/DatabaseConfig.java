package com.museum.gestionmuseosapi.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.util.logging.Logger;

/**
 * Configuración de conexión a la base de datos PostgreSQL
 */
@Configuration
public class DatabaseConfig {
    
    private static final Logger logger = Logger.getLogger(DatabaseConfig.class.getName());
    
    @Value("${spring.datasource.url}")
    private String dbUrl;
    
    @Value("${spring.datasource.username}")
    private String dbUsername;
    
    @Value("${spring.datasource.password}")
    private String dbPassword;
    
    @Value("${spring.datasource.driver-class-name}")
    private String driverClassName;

    @Bean
    @SuppressWarnings("null") 
    public DataSource dataSource() {
        if (driverClassName == null || dbUrl == null || dbUsername == null || dbPassword == null) {
            throw new IllegalStateException("Database configuration properties cannot be null. " +
                "Please check your environment variables.");
        }

        String driver = driverClassName;
        String url = dbUrl;
        String username = dbUsername;
        String password = dbPassword;
        
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        
        try {
            dataSource.setDriverClassName(driver);
            dataSource.setUrl(url);
            dataSource.setUsername(username);
            dataSource.setPassword(password);
            
            logger.info("Connection is successful");
            logger.info("Database URL: " + url);
            
        } catch (Exception ex) {
            logger.severe("Error creating database connection: " + ex.getMessage());
            throw ex;
        }
        
        return dataSource;
    }
  
    @Bean
    @SuppressWarnings("null") 
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        if (dataSource == null) {
            throw new IllegalStateException("DataSource cannot be null");
        }
        return new JdbcTemplate(dataSource);
    }
}
