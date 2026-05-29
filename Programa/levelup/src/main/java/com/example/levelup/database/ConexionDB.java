package com.example.levelup.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static Connection conexion = null;

    private static final String URL = "jdbc:mysql://localhost:3306/levelup";
    private static final String USER = "root";
    private static final String PASSWORD = "curso";

    public static Connection getConexion() {
        if (conexion == null) {
            conectar();
        }

        return conexion;
    }

    private static void conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión establecida con la base de datos LevelUp");
        } catch (ClassNotFoundException e) {
            System.out.println("No se ha encontrado el driver de MySQL");
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos");
            System.out.println(e.getMessage());
        }
    }

    public static boolean cerrar() {
        if (conexion == null) {
            return false;
        }

        try {
            conexion.close();
            conexion = null;
            System.out.println("Conexión cerrada correctamente");
            return true;
        } catch (SQLException e) {
            System.out.println("Error al cerrar la conexión");
            return false;
        }
    }
}