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
 * Esta clase reemplaza la clase Connection.cs del proyecto original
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
    
    /**
     * Configura el DataSource para PostgreSQL
     * Equivalente al método CreateConnection en C#
     */
    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        
        try {
            dataSource.setDriverClassName(driverClassName);
            dataSource.setUrl(dbUrl);
            dataSource.setUsername(dbUsername);
            dataSource.setPassword(dbPassword);
            
            logger.info("Connection is successful");
            logger.info("Database URL: " + dbUrl);
            
        } catch (Exception ex) {
            logger.severe("Error creating database connection: " + ex.getMessage());
            throw ex;
        }
        
        return dataSource;
    }
    
    /**
     * Crea el JdbcTemplate que se usará en los controladores
     * para ejecutar queries SQL
     */
    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
