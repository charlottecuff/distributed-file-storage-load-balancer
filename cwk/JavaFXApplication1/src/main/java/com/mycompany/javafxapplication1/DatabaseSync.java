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
public class DatabaseSync {
     // MySQL Docker Connection 
    private static final String MYSQL_URL = "jdbc:mysql://mySQL_container:3306/COMP20081";
    private static final String databaseName = "COMP20081";
    private static final String MYSQL_USER = "user";
    private static final String MYSQL_PASSWORD = "password";
    public SQLiteDB logger = new SQLiteDB();

    // SQLite Connection
    private static final String SQLITE_URL = "jdbc:sqlite:comp20081.db";

    public  void main(String[] args) throws ClassNotFoundException {
        syncMySQLToSQLite();
    }
    
    public  void syncMySQLToSQLite()throws ClassNotFoundException {
        
        
        try {
            // Connect to MySQL (Docker)
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection mysqlConn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
            Statement mysqlStmt = mysqlConn.createStatement();

            // Connect to SQLite
            Class.forName("org.sqlite.JDBC");
            Connection sqliteConn = DriverManager.getConnection(SQLITE_URL);
            Statement sqliteStmt = sqliteConn.createStatement();
        
            // Create tables in SQLite (if not exists)
            sqliteStmt.executeUpdate("CREATE TABLE IF NOT EXISTS Users (id integer primary key autoincrement, name string, password string, isAdmin string)");
            sqliteStmt.executeUpdate("create table if not exists Files (id integer primary key autoincrement, name string, MD5 string, server_loaction string, file_type string)");
            sqliteStmt.executeUpdate("create table if not exists Sharing (user_id int, file_id int, password string, permissions string)");

            
            // Fetch MySQL Data
            ResultSet mysqlRs = mysqlStmt.executeQuery("SELECT * FROM Users");

            // Insert Data into SQLite
            String insertQuery = "REPLACE INTO Users (id, name, password, isAdmin) VALUES (?, ?, ?,?)";
            try (PreparedStatement sqliteInsert = sqliteConn.prepareStatement(insertQuery)) {
                while (mysqlRs.next()) {
                    sqliteInsert.setInt(1, mysqlRs.getInt("id"));
                    sqliteInsert.setString(2, mysqlRs.getString("name"));
                    sqliteInsert.setString(3, mysqlRs.getString("password"));
                    sqliteInsert.setString(4, mysqlRs.getString("isAdmin"));
                    sqliteInsert.executeUpdate();
                }
            }
            mysqlRs = mysqlStmt.executeQuery("SELECT * FROM Files");

            // Insert Data into SQLite
            insertQuery = "REPLACE INTO Files (id, name, MD5, server_location) VALUES (?, ?, ?,?)";
            try (PreparedStatement sqliteInsert = sqliteConn.prepareStatement(insertQuery)) {
                while (mysqlRs.next()) {
                    sqliteInsert.setInt(1, mysqlRs.getInt("id"));
                    sqliteInsert.setString(2, mysqlRs.getString("name"));
                    sqliteInsert.setString(3, mysqlRs.getString("MD5"));
                    sqliteInsert.setString(4, mysqlRs.getString("server_location"));
                    sqliteInsert.executeUpdate();
                }
            }
            mysqlRs = mysqlStmt.executeQuery("SELECT * FROM Sharing");

            // Insert Data into SQLite
            insertQuery = "REPLACE INTO Files (user_id, file_id, permissions) VALUES (?, ?, ?)";
            try (PreparedStatement sqliteInsert = sqliteConn.prepareStatement(insertQuery)) {
                while (mysqlRs.next()) {
                    sqliteInsert.setInt(1, mysqlRs.getInt("user_is"));
                    sqliteInsert.setString(2, mysqlRs.getString("file_id"));
                    sqliteInsert.setString(3, mysqlRs.getString("permissions"));
                    sqliteInsert.executeUpdate();
                }
            }
            
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void syncSQLiteToMySQL()throws ClassNotFoundException {
       
    
        try {
            Class.forName("org.sqlite.JDBC");
            Connection sqliteConn = DriverManager.getConnection(SQLITE_URL);
            var sqliteStmt = sqliteConn.createStatement();
            sqliteStmt.setQueryTimeout(30);
           
            ResultSet sqliteRs = sqliteStmt.executeQuery("SELECT * FROM Users");

       
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection mysqlConn = DriverManager.getConnection("jdbc:mysql://mySQL_container:3306/COMP20081", "user", "password");
            var mysqlStmt = mysqlConn.createStatement();

        
        String insertQuery = "REPLACE INTO Users (id, name, password, isAdmin) VALUES (?, ?, ?,?)";
        try (PreparedStatement mysqlInsert = mysqlConn.prepareStatement(insertQuery)) {
            while (sqliteRs.next()) {
                mysqlInsert.setInt(1, sqliteRs.getInt("id"));
                mysqlInsert.setString(2, sqliteRs.getString("name"));
                mysqlInsert.setString(3, sqliteRs.getString("password"));
                mysqlInsert.setString(4, sqliteRs.getString("isAdmin"));
                mysqlInsert.executeUpdate();
            }
        }
   

    } catch (SQLException e) {
        e.printStackTrace();
    }
    }
   
    private void startAutoSync() {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        //scheduler.scheduleAtFixedRate(this::syncSQLiteToMySQL, 0, 5, TimeUnit.MINUTES);
    }

    
}


