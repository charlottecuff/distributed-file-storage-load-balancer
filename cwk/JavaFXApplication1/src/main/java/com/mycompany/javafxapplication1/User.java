/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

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
    private DB dataB;
    

    User(String user, String pass) {
        this.user = new SimpleStringProperty(user);
        this.pass = new SimpleStringProperty(pass);
        this.dataB = new DB();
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
    

            
    public boolean login(String user, String pass){
        boolean loginValid = false;
         try {
            DB myObj = new DB();
            String[] credentials = {user, pass};
            if(myObj.validateUser(user, pass)){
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
            dataB.addDataToDB(user, pass, "FALSE");
            DockerMySQLtoSQLite mySQLDockerSync = new DockerMySQLtoSQLite();
            mySQLDockerSync.syncSQLiteToMySQL();
             
            return accountCreated = true;
        }catch(Exception e){
            e.printStackTrace();
        }
        return accountCreated = false;
    
    }
     
    public boolean uploadFile(){
        //refere to lab 8 on how to upload a file
        // zip a file
        return false;
    }

    
}
