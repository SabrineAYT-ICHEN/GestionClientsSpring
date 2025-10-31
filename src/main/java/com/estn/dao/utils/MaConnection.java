package com.estn.dao.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MaConnection {

    private static Connection connection;

    static {
        String url = "jdbc:mysql://localhost:3306/taf";
        String user = "root";
        String password = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    private MaConnection() {}

    public static Connection getConnection() {
        return connection;
    }
}




