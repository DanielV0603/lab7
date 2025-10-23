package com.example.lab7.Daos;

import com.example.lab7.Beans.libro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class DaoBase {
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        String user = "root";
        String password = "12345678";
        String url = "jdbc:mysql://localhost:3306/libreria?serverTimezone=America/Lima&useUnicode=true&characterEncoding=UTF-8";
        return DriverManager.getConnection(url, user, password);
    }
    public abstract void insertar(libro libro);

    public abstract void borrar(int id);
}
