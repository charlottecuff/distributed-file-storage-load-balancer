/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;
import java.util.Base64;
import java.util.Random;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author ntu-user
 */
public class MySQLContainer {
    private final String MYSQL_URL = "jdbc:mysql://mySQL_container:3306/COMP20081";
    private final String MYSQL_USER = "user";
    private final String MYSQL_PASSWORD = "password";
    private int timeout = 30;
    private String dataBaseName = "COMP20081";
   Connection connection = null;
    private Random random = new SecureRandom();
    private String characters = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private int iterations = 10000;
    private int keylength = 256;
    private String saltValue;
    
    public MySQLContainer(){
         try {
            File fp = new File(".salt");
            if (!fp.exists()) {
                saltValue = this.getSaltvalue(30);
                FileWriter myWriter = new FileWriter(fp);
                myWriter.write(saltValue);
                myWriter.close();
            } else {
                Scanner myReader = new Scanner(fp);
                while (myReader.hasNextLine()) {
                    saltValue = myReader.nextLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
     public void CreateDB()throws ClassNotFoundException {
        try{
            // create a database connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection mysqlConn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
            Statement mysqlStmt = mysqlConn.createStatement();
            mysqlStmt.setQueryTimeout(timeout);
            mysqlStmt.executeUpdate("create table if not exists Users (id integer primary key autoincrement, name string, password string, isAdmin string)");
            mysqlStmt.executeUpdate("create table if not exists Files (id integer primary key autoincrement, name string, MD5 string, server_loaction string, file_type string)");
            mysqlStmt.executeUpdate("create table if not exists Sharing (user_id int, file_id int, password string, permissions string)");

        } catch (SQLException ex) {
            Logger.getLogger(SQLiteDB.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
        
    }
     
    public void DropDB() throws ClassNotFoundException{
        try{
            // create a database connection
           Class.forName("com.mysql.cj.jdbc.Driver");
            Connection mysqlConn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
            Statement mysqlStmt = mysqlConn.createStatement();
            mysqlStmt.executeUpdate("drop table if not exists Users (id integer primary key autoincrement, name string, password string, isAdmin string)");
            mysqlStmt.executeUpdate("drop table if not exists Files (id integer primary key autoincrement, name string, MD5 string, server_loaction string, file_type string)");
            mysqlStmt.executeUpdate("drop table if not exists Sharing (user_id int, file_id int, password string, permissions string)");

        } catch (SQLException ex) {
            Logger.getLogger(SQLiteDB.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
    }
    
    public void ResetDB() throws ClassNotFoundException{
        DropDB();
        CreateDB();
    }
    
    public void upgradeAcc(String user)throws InvalidKeySpecException, ClassNotFoundException{
        try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection mysqlConn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
                Statement mysqlStmt = mysqlConn.createStatement();
                mysqlStmt.setQueryTimeout(timeout);
                String query ="REPLACE isAdmin FROM Users WHERE name = ?"; //? is used to prevent sql injection
                PreparedStatement preparedStatement = mysqlConn.prepareStatement(query);
                preparedStatement.setString(1, user);

                ResultSet rs = preparedStatement.executeQuery();
        }catch(Exception e){
            e.printStackTrace();
        }
        
    }
    
    public void addDataToDB(String user, String isAdmin, String databaseTableName) throws InvalidKeySpecException, ClassNotFoundException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection mysqlConn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
            Statement mysqlStmt = mysqlConn.createStatement();
            mysqlStmt.setQueryTimeout(timeout);
            mysqlStmt.executeUpdate("UPTATE " + databaseTableName + "UPDATE isAdmin = TRUE WHERE name = ''"+user);
        } catch (SQLException ex) {
            Logger.getLogger(SQLiteDB.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException ex) {
                Logger.getLogger(SQLiteDB.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                try {
                    if (connection != null) {
                        connection.close();
                    }
                } catch (SQLException e) {
                    // connection close failed.
                    System.err.println(e.getMessage());
                }
            }
        }
    }
     
    public boolean isAdmin(String user) throws ClassNotFoundException{
            String result="";
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection mysqlConn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
                Statement mysqlStmt = mysqlConn.createStatement();
                mysqlStmt.setQueryTimeout(timeout);
                String query ="SELECT isAdmin FROM Users WHERE name = ?"; //? is used to prevent sql injection
                PreparedStatement preparedStatement = mysqlConn.prepareStatement(query);
                preparedStatement.setString(1,user);

                ResultSet rs = preparedStatement.executeQuery();
                if (rs.next()) {
                    // read the result set
                    result = rs.getString("isAdmin"); // Assuming isAdmin is stored as INT (1 or 0)
                    if(result.equals("TRUE")){
                        return true;
         
                    }   
                }
                
                       } catch (SQLException ex) {
                Logger.getLogger(SQLiteDB.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                try {
                    if (connection != null) {
                        connection.close();
                    }
                } catch (SQLException e) {
                    // connection close failed.
                    System.err.println(e.getMessage());
                }
            }
          
            return false;
        }

    public void registerUserDetails(String name, String password) throws InvalidKeySpecException, ClassNotFoundException{
            try {
                 Class.forName("com.mysql.cj.jdbc.Driver");
                Connection mysqlConn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
                Statement mysqlStmt = mysqlConn.createStatement();

                String insertQuery = "INSERT INTO Users ( name, password, isAdmin) VALUES ( ?, ?,?)";
                PreparedStatement stmt = mysqlConn.prepareStatement(insertQuery);

                // Set the values to be inserted into the database

                stmt.setString(1, name);   // Name
                stmt.setString(2, generateSecurePassword(password)); // password
                stmt.setString(3,"FALSE");


                // Execute the insert statement
                int rowsAffected =  stmt.executeUpdate();
                // Check how many rows were inserted
                if (rowsAffected > 0) {
                    System.out.println("Data inserted successfully!");
                } else {
                    System.out.println("No data was inserted.");
                }

            } catch (SQLException ex) {
                Logger.getLogger(SQLiteDB.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                try {
                    if (connection != null) {
                        connection.close();
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(SQLiteDB.class.getName()).log(Level.SEVERE, null, ex);
                } finally {
                    try {
                        if (connection != null) {
                            connection.close();
                        }
                    } catch (SQLException e) {
                        // connection close failed.
                        System.err.println(e.getMessage());
                    }
                }
            }
        }
     
    public boolean validateUserLogin(String user, String pass) throws InvalidKeySpecException, ClassNotFoundException {
            Boolean flag = false;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection mysqlConn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
            Statement mysqlStmt = mysqlConn.createStatement();
            mysqlStmt.setQueryTimeout(timeout);
            ResultSet rs = mysqlStmt.executeQuery("SELECT name, password FROM Users");
            String inPass = generateSecurePassword(pass);
            // Let's iterate through the java ResultSet
            //user.equals(rs.getString("name")) && rs.getString("password").equals(inPass)
            while (rs.next()) {
                if (user.equals(rs.getString("name")) && inPass.equals(rs.getString("password"))) {
                    flag = true;
                    break;
                }
            }
            
            
        } catch (SQLException ex) {
            Logger.getLogger(SQLiteDB.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        return flag;
    }
      
    public String generateSecurePassword(String password) throws InvalidKeySpecException {
        String finalval = null;

        byte[] securePassword = hash(password.toCharArray(), saltValue.getBytes());

        finalval = Base64.getEncoder().encodeToString(securePassword);

        return finalval;
    }
      
    private byte[] hash(char[] password, byte[] salt) throws InvalidKeySpecException {
        PBEKeySpec spec = new PBEKeySpec(password, salt, iterations, keylength);
        Arrays.fill(password, Character.MIN_VALUE);
        try {
            SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            return skf.generateSecret(spec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new AssertionError("Error while hashing a password: " + e.getMessage(), e);
        } finally {
            spec.clearPassword();
        }
    }

    private String getSaltvalue(int length) {
        StringBuilder finalval = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            finalval.append(characters.charAt(random.nextInt(characters.length())));
        }

        return new String(finalval);
    }
   
    public ArrayList<String> getTable(String table) throws ClassNotFoundException{
       ArrayList<String> result = new ArrayList<String>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection mysqlConn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
            Statement mysqlStmt = mysqlConn.createStatement();
            mysqlStmt.setQueryTimeout(timeout);
            ResultSet rs = mysqlStmt.executeQuery("select name from " + table);
            while (rs.next()) {
                // read the result set
                result.add(rs.getString("name"));
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(SQLiteDB.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
        return result;
    }
   
   public void delAccount(String user) throws ClassNotFoundException{
       try {
            // create a database connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection mysqlConn = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
            String query = "DELETE FROM users WHERE name = ?";
            PreparedStatement Stmt = mysqlConn.prepareStatement(query);
    
            Stmt.setString(1, user);
            Stmt.executeUpdate();
    
       } catch (SQLException ex) {
            Logger.getLogger(SQLiteDB.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
   }
}
