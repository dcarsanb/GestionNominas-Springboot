package com.mycompany.conexion;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.commons.dbcp2.BasicDataSource;

/**
 * Patrón Singleton: solo existe una instancia de Conexion en toda la aplicación.
 * Esa instancia tiene un pool de conexiones (BasicDataSource de DBCP2), que son
 * conexiones que se reutilizan en vez de abrir una nueva en cada consulta.
 */
public class Conexion {

    private static final String USER = "root";
    private static final String PASS = "123456";
    private static final String DB_NAME = "gestionnominas";
    private static final String CONN_URL = "jdbc:mariadb://localhost:3306/" + DB_NAME;

    private static Conexion instancia = null;

    private BasicDataSource dataSource;

    private Conexion() {
        dataSource = new BasicDataSource();
        dataSource.setDriverClassName("org.mariadb.jdbc.Driver");
        dataSource.setUrl(CONN_URL);
        dataSource.setUsername(USER);
        dataSource.setPassword(PASS);
        dataSource.setInitialSize(2);
        dataSource.setMaxTotal(10);
    }

    public static synchronized Conexion getInstance() {
        if (instancia == null) {
            instancia = new Conexion();
        }
        return instancia;
    }

    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}