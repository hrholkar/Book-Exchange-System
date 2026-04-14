package com.bookexchange;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/bookexchange";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Harsh@28"; // 🔥 put your pgAdmin password

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("✅ Connected to DB: " + con.getCatalog());

            return con;

        } catch (ClassNotFoundException e) {
            throw new SQLException("PostgreSQL Driver not found.");
        }
    }
}