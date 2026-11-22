package com.aydsii.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {

    @Bean //Para que Spring use este DataSource en lugar del que crea automáticamente uno propio
    public DataSource dataSource(
            @Value("${spring.datasource.url}") String url,
            @Value("${spring.datasource.username}") String usuario,
            @Value("${spring.datasource.password:}") String password) {
        return ConexionDB.getInstance(url, usuario, password).getDataSource(); //Obtenemos el DataSource de nuestra clase ConexionDB
    }
}