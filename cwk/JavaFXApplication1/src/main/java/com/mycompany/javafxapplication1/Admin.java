/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;


/**
 *
 * @author ntu-user
 */
public class Admin extends User {
    private DB dataB;
    
    public Admin(String user, String pass){
        super(user, pass);
        this.dataB = new DB();
    }
    
   
    
    public boolean deleteAccount(String user){
         boolean accountDeleted = false;
        
        try{
            dataB.delUserAccount(user);
            return accountDeleted = true;
        }catch(Exception e){
            e.printStackTrace();
        }
        return accountDeleted = false;
    }
    
    public boolean updateAccount(String user, String pass){
        return false;
    }
    
    public boolean upgradeAccount(String user){
        //find user record 
        //check that isAdmin is false
        //Change isAdmin to TRUE;
        boolean upgradedAcc = false;
        try{
            if(dataB.getDataFromTable(user)=="FALSE"){
                dataB.addDataToDB(user,"TRUE");
                return upgradedAcc = true;
            }
         }catch(Exception e){
            e.printStackTrace();
        }
        return upgradedAcc = false;   
    }
}
