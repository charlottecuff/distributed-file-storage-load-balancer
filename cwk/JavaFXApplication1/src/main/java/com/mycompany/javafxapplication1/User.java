/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

import java.io.File;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

/**
 *
 * @author ntu-user
 */
public class User {
    private SimpleStringProperty user;
    private SimpleStringProperty pass;
    private SQLiteDB dataB;
    

    User(String user, String pass) {
        this.user = new SimpleStringProperty(user);
        this.pass = new SimpleStringProperty(pass);
        this.dataB = new SQLiteDB();
    }

    public String getUser() {
        return user.get();
    }
    public void setUser(String user) {
        this.user.set(user);
    }

    public String getPass() {
        return pass.get();
    }
    public void setPass(String pass) {
        this.pass.set(pass);
    }
    

    public boolean isAdmin(String name){
        try{
            MySQLContainer database = new MySQLContainer();
            if (database.isAdmin(name))
                return true;
            else
                return false;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }        
    public boolean login(String user, String pass){
        boolean loginValid = false;
         try {
            MySQLContainer database = new MySQLContainer();
            String[] credentials = {user, pass};
            if(database.validateUserLogin(user, pass)){
                String msg="Valid login";
                return loginValid = true;
            }
            else{
                String msg ="Invalid User Name / Password "+"Please try again!";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return loginValid = false;
          
    }
    public void logout(){
    }
    
     public boolean createAccount(String user, String pass){
        boolean accountCreated = false;
        
        try{
            MySQLContainer database = new MySQLContainer();
            database.registerUserDetails(user, pass);
             
            return accountCreated = true;
        }catch(Exception e){
            e.printStackTrace();
        }
        return accountCreated = false;
    
    }
     
    public boolean uploadFile(File file){
        //refere to lab 8 on how to upload a file
        // zip a file
       // FileToDocker fileUploader = new FileToDocker();
        //fileUploader
        return false;
    }

    
}
