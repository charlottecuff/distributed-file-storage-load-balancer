/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.javafxapplication1;

import java.net.URL;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author ntu-user
 */
public class AdminPermissionsController implements Initializable {
    
    @FXML
    private Button createUserBtn;
    @FXML
    private Button findUserBtn;
    @FXML
    private TextField createUserTB;
    @FXML
    private TextField userPasswordTB;
    @FXML
    private TextField rePasswordTB;
    @FXML
    private Button deleteBtn;
    @FXML
    private Button upgradeBtn;
    @FXML
    private Button updateBtn;
    @FXML 
    private Button uploadFileBtn;
    @FXML
    private ChoiceBox<String> selectUserBox;
    
    private String[] test = {"hello", "world", ":)"};
    
    /**
     * Initializes the controller class.
     * @param url
     * @param rb
     * @throws java.lang.ClassNotFoundException
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        try {
            
            MySQLContainer data = new MySQLContainer();
            ArrayList<String> users;
            
            users = data.getTable("Users");
            
            
            selectUserBox.getItems().addAll(users); 
        } catch (ClassNotFoundException e) {
            // Handle exception if MySQL container class is not found
            e.printStackTrace();  
        } catch (Exception e) {
           
            e.printStackTrace();
        }}
    
    private void dialogue(String headerMsg, String contentMsg) {
        Stage secondaryStage = new Stage();
        Group root = new Group();
        Scene scene = new Scene(root, 300, 300, Color.DARKGRAY);

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Confirmation Dialog");
        alert.setHeaderText(headerMsg);
        alert.setContentText(contentMsg);

        Optional<ButtonType> result = alert.showAndWait();
    }
    
    @FXML
    private void FindUserBtnHandler(){
    }

    @FXML
    private void CreateUserBtnHandler(ActionEvent event) {
         try {
             
            if (userPasswordTB.getText().equals(rePasswordTB.getText())) {
                User currentUser = new User(createUserTB.getText(), userPasswordTB.getText());
                currentUser.createAccount(currentUser.getUser(), currentUser.getPass());
                dialogue("Created new user", "Successful!");
                String[] credentials = {createUserTB.getText(), userPasswordTB.getText()};
            }
            
        } catch (Exception e) {
             dialogue("unable to add create new user", "Error");
            e.printStackTrace();
        }
    }
    
    @FXML
    private void deleteBtnHandler(ActionEvent event){
        
    }
     public void getUsersTable() {
        MySQLContainer datab = new MySQLContainer();
        ObservableList<User> data;
        //try {
            //data = datab.getTable("Users");
            TableColumn user = new TableColumn("User");
        user.setCellValueFactory(
        new PropertyValueFactory<>("user"));

        selectUserBox.setOnAction(e -> {
            //selectUserBox.setItems(data);
            System.out.println("Selected: ");
        });
        //} catch (ClassNotFoundException ex) {
            //Logger.getLogger(SecondaryController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
     
//     @FXML
//     public void showActiveUsersBox(ActionEvent event){
//        MySQLContainer datab = new MySQLContainer();
//        ObservableList<User> data;
//        try {
//            data = datab.getTable("Users");
//            TableColumn user = new TableColumn("User");
//        user.setCellValueFactory(
//        new PropertyValueFactory<>("user"));
//
//        selectUserBox.setOnAction(e -> {
//            //selectUserBox.getItems().addAll(data);
//            System.out.println("Selected: ");
//        });
//        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SecondaryController.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
     
    




