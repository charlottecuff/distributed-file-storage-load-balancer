/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author ntu-user
 */
public class DatabaseSync {
     // Database credentials
    private static final String MYSQL_URL = "jdbc:mysql://localhost:3306/mysql_db";
    private static final String MYSQL_USER = "root";
    private static final String MYSQL_PASSWORD = "";

    private static final String SQLITE_URL = "jdbc:sqlite:sqlite_db.db";

    public static void main(String[] args) {
        syncMySQLToSQLite();
    }
    
     public static void syncMySQLToSQLite() {
        try (
            // Connect to MySQL
            Connection mysqlConn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
            Statement mysqlStmt = mysqlConn.createStatement();

            // Connect to SQLite
            Connection sqliteConn = DriverManager.getConnection(SQLITE_URL);
            Statement sqliteStmt = sqliteConn.createStatement()
        ) {
            // Create table in SQLite if it doesn't exist
            sqliteStmt.executeUpdate("CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY, name TEXT, email TEXT)");

            // Fetch all rows from MySQL
            ResultSet mysqlRs = mysqlStmt.executeQuery("SELECT id, name, email FROM users");

            // Insert/Update in SQLite
            String insertQuery = "REPLACE INTO users (id, name, email) VALUES (?, ?, ?)";
            try (PreparedStatement sqliteInsert = sqliteConn.prepareStatement(insertQuery)) {
                while (mysqlRs.next()) {
                    sqliteInsert.setInt(1, mysqlRs.getInt("id"));
                    sqliteInsert.setString(2, mysqlRs.getString("name"));
                    sqliteInsert.setString(3, mysqlRs.getString("email"));
                    sqliteInsert.executeUpdate();
                }
            }
            System.out.println("✅ Data successfully synced from MySQL to SQLite!");

        } catch(SQLException e) {
            e.printStackTrace();
        }
     }
    
}
