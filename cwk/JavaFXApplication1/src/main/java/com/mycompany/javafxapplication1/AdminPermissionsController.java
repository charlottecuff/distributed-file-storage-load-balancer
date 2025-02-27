/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.javafxapplication1;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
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
import javafx.scene.control.TextField;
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
    private TextField findUserTB;
    @FXML
    private TextField createUserTB;
    @FXML
    private TextField userPasswordTB;
    @FXML
    private TextField rePasswordTB;
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }
    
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
    
}
