package org.example.config;

import java.sql.Connection;
import java.sql.DriverAction;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

    private  final String url = "jdbc:mysql://localhost:3306/VTI_2506_User_Management";
    private  final String username = "root";
    private  final String password = "admin";

    public  Connection getConnection()  {
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to database successfully");
        } catch(SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return connection;
    }


}
