package com.mycompany.javafxapplication1;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

public class PrimaryController implements Initializable {

    @FXML
    private Button registerBtn;
    @FXML
    private Button loginBtn;
    @FXML
    private TextField userTextField;
    @FXML
    private PasswordField passPasswordField;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        try {
                DatabaseSync dataSync = new DatabaseSync();
                dataSync.syncMySQLToSQLite();
  
             } catch (ClassNotFoundException e) {
            // Handle exception if MySQL container class is not found
            e.printStackTrace();  
        } catch (Exception e) {
           
            e.printStackTrace();
        }
    }
          
    
    @FXML 
    private void loginBtnHandler(ActionEvent event) throws ClassNotFoundException{
        //connects to the mySQL_container and validates user
        Stage FileMangementStage = new Stage();
        Stage AdminPermissionsStage = new Stage();
        Stage primaryStage = (Stage) registerBtn.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader();
        String user = userTextField.getText();
        String pass =passPasswordField.getText();
        User currentUser = new User(user, pass);
            
        try {
               
            if (currentUser.login(user, pass)) { 
                dialogue("user login", "Successful!");        
                String[] credentials = {userTextField.getText(), passPasswordField.getText()};
                if(currentUser.isAdmin(user)){
                    loader.setLocation(getClass().getResource("adminPermissions.fxml"));
                    Parent root = loader.load();
                    Scene scene = new Scene(root, 640, 480);
                    AdminPermissionsStage.setScene(scene);
                    AdminPermissionsController controller = loader.getController();
                    AdminPermissionsStage.setTitle("administrator");
                    AdminPermissionsStage.show();
                    primaryStage.close();
                    //controller.initialize();
              
                }else{
                    loader.setLocation(getClass().getResource("FileMangement.fxml"));
                    Parent root = loader.load();
                    Scene scene = new Scene(root, 640, 480);
                    FileMangementStage.setScene(scene);
                    FileMangementController controller = loader.getController();
                    FileMangementStage.setTitle("Show users");
                    //controller.initialise(credentials);
                    FileMangementStage.show();
                    primaryStage.close();
                    }
            } else {
                dialogue("user login", "Unsuccessful!");
                loader.setLocation(getClass().getResource("register.fxml"));
                Parent root = loader.load();
                Scene scene = new Scene(root, 640, 480);
                FileMangementStage.setScene(scene);
                FileMangementStage.setTitle("Register a new User");
            }



        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void registerBtnHandler(ActionEvent event) {
        Stage secondaryStage = new Stage();
        Stage primaryStage = (Stage) registerBtn.getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("register.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root, 640, 480);
            secondaryStage.setScene(scene);
            secondaryStage.setTitle("Register a new User");
            secondaryStage.show();
            primaryStage.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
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
    @FXML void loginButtonHandle(){
           Stage secondaryStage = new Stage();
        Stage primaryStage = (Stage) registerBtn.getScene().getWindow();
        try {
            SQLiteDB myObj = new SQLiteDB();
            String[] credentials = {userTextField.getText(), passPasswordField.getText()};
            if(myObj.validateUser(userTextField.getText(), passPasswordField.getText())){
                FXMLLoader loader = new FXMLLoader();
                loader.setLocation(getClass().getResource("secondary.fxml"));
                Parent root = loader.load();
                Scene scene = new Scene(root, 640, 480);
                secondaryStage.setScene(scene);
                SecondaryController controller = loader.getController();
                controller.initialise(credentials);
                secondaryStage.setTitle("Show Users");
                String msg="some data sent from Primary Controller";
                secondaryStage.setUserData(msg);
                secondaryStage.show();
                primaryStage.close();
            }
            else{
                dialogue("Invalid User Name / Password","Please try again!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    @FXML
    private void switchToSecondary() {
        Stage secondaryStage = new Stage();
        Stage primaryStage = (Stage) registerBtn.getScene().getWindow();
        try {
            SQLiteDB myObj = new SQLiteDB();
            String[] credentials = {userTextField.getText(), passPasswordField.getText()};
            if(myObj.validateUser(userTextField.getText(), passPasswordField.getText())){
                FXMLLoader loader = new FXMLLoader();
                loader.setLocation(getClass().getResource("secondary.fxml"));
                Parent root = loader.load();
                Scene scene = new Scene(root, 640, 480);
                secondaryStage.setScene(scene);
                SecondaryController controller = loader.getController();
                controller.initialise(credentials);
                secondaryStage.setTitle("Show Users");
                String msg="some data sent from Primary Controller";
                secondaryStage.setUserData(msg);
                secondaryStage.show();
                primaryStage.close();
            }
            else{
                dialogue("Invalid User Name / Password","Please try again!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
