package com.aydsii.demo.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import lombok.extern.slf4j.Slf4j;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@Slf4j
public final class ConexionDB {

    // volatile + doble verificación: instancia única y thread-safe
    private static volatile ConexionDB instancia;   

    /*
    * Abrir una conexión cada vez que se necesite es costoso, por eso usamos un pool de conexiones (HikariCP)
    * Cada vez qeu se necesite una conexión, se obtiene del pool y cuando se termina de usar, se devuelve al pool
    */
    private final HikariDataSource dataSource;

    private ConexionDB(String url, String usuario, String password) {
        HikariConfig cfg = new HikariConfig();
        cfg.setJdbcUrl(url);
        cfg.setUsername(usuario);
        cfg.setPassword(password);
        cfg.setPoolName("TecnoRAEE-Pool");
        this.dataSource = new HikariDataSource(cfg);
        log.info("ConexionDB creada: pool único '{}'", cfg.getPoolName());
    }

    public static ConexionDB getInstance(String url, String usuario, String password) {
        if (instancia == null) {
            synchronized (ConexionDB.class) { // Doble verificación para evitar crear múltiples instancias en entornos multi-thread
                if (instancia == null) {
                    instancia = new ConexionDB(url, usuario, password); // Creamos la instancia única de ConexionDB
                }
            }
        }
        return instancia;
    }

    public DataSource getDataSource() {
        return dataSource; //Devolvemos el pool de conexiones
    }

    public Connection getConnection() throws SQLException {
        return dataSource.getConnection(); //Obtenemos una conexión del pool
    }
}