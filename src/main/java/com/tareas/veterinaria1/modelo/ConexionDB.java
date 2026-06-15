package com.tareas.veterinaria1.modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/veterinaria_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    //Static para ser usadas en un metodo static y final para que no cambien
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }
}
