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
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author ntu-user
 */
public class DockerMySQLtoSQLite {
     // MySQL Docker Connection 
    private static final String MYSQL_URL = "jdbc:mysql://localhost:3306/mydb";
    private static final String databaseName = "COMP20081";
    private static final String MYSQL_USER = "user";
    private static final String MYSQL_PASSWORD = "password";

    // SQLite Connection
    private static final String SQLITE_URL = "jdbc:sqlite:localdb.db";

    public  void main(String[] args) {
        syncMySQLToSQLite();
    }
    
    public  void syncMySQLToSQLite() {
        
        
        try (
            // Connect to MySQL (Docker)
            Connection mysqlConn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
            Statement mysqlStmt = mysqlConn.createStatement();

            // Connect to SQLite
            Connection sqliteConn = DriverManager.getConnection(SQLITE_URL);
            Statement sqliteStmt = sqliteConn.createStatement()
        ) {
            // Create table in SQLite (if not exists)
            sqliteStmt.executeUpdate("USE COMP20081; CREATE TABLE IF NOT EXISTS Users (id integer primary key autoincrement, name string, password string, isAdmin string)");

            // Fetch MySQL Data
            ResultSet mysqlRs = mysqlStmt.executeQuery("USE COMP20081; SELECT id, name, password, isAdmin FROM Users");

            // Insert Data into SQLite
            String insertQuery = "REPLACE INTO users (id, name, password, isAdmin) VALUES (?, ?, ?,?)";
            try (PreparedStatement sqliteInsert = sqliteConn.prepareStatement(insertQuery)) {
                while (mysqlRs.next()) {
                    sqliteInsert.setInt(1, mysqlRs.getInt("id"));
                    sqliteInsert.setString(2, mysqlRs.getString("name"));
                    sqliteInsert.setString(3, mysqlRs.getString("email"));
                    sqliteInsert.executeUpdate();
                }
            }
            System.out.println("✅ Data successfully synced from MySQL (Docker) to SQLite!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void syncSQLiteToMySQL() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ MySQL JDBC Driver Loaded Successfully!");
        } catch (ClassNotFoundException e) {
             System.err.println("❌ MySQL JDBC Driver not found!");
            e.printStackTrace();
        }
    
        try (
        Connection sqliteConn = DriverManager.getConnection(SQLITE_URL);
        Statement sqliteStmt = sqliteConn.createStatement();

        Connection mysqlConn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
        Statement mysqlStmt = mysqlConn.createStatement()
    ) {
        ResultSet sqliteRs = sqliteStmt.executeQuery("SELECT * FROM Users");

        String insertQuery = "USE COMP20081; REPLACE INTO Users (id, name, password, isAdmin) VALUES (?, ?, ?,?)";
        try (PreparedStatement mysqlInsert = mysqlConn.prepareStatement(insertQuery)) {
            while (sqliteRs.next()) {
                mysqlInsert.setInt(1, sqliteRs.getInt("id"));
                mysqlInsert.setString(2, sqliteRs.getString("name"));
                mysqlInsert.setString(3, sqliteRs.getString("password"));
                mysqlInsert.setString(4, sqliteRs.getString("isAdmin"));
                mysqlInsert.executeUpdate();
            }
        }
        System.out.println("✅ Data successfully synced from SQLite to MySQL (Docker)!");

    } catch (SQLException e) {
        e.printStackTrace();
    }
    }
   
    private void startAutoSync() {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(this::syncSQLiteToMySQL, 0, 5, TimeUnit.MINUTES);
    }

    
}


