/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.javafxapplication1;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.LocalTime;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author ntu-user
 */
public class FileMangementController implements Initializable {
    
    @FXML
    private Button upLoadFileBtn;
    @FXML
    private TextField fileText;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        
    }    
    
    @FXML
    public void upLoadButtnHandler(ActionEvent event) throws IOException{
        Stage FileManagementStage = (Stage) upLoadFileBtn.getScene().getWindow();
        FileManagementStage.setTitle("Select a File");

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Resource File");
        File selectedFile = fileChooser.showOpenDialog(FileManagementStage);
       try{
           if(selectedFile!=null){
            //fileText.setText((String)selectedFile.getCanonicalPath());
            Task upload = new Task("fileUpload", 30);
            //LocalTime currentTime = new LocalTime();
            TrafficEmulator traffic = new TrafficEmulator(30);
            //traffic.addTask("upload",currentTime, 90);
            traffic.processTasks();
            FileHandler.uploadFileToDocker(selectedFile.getAbsolutePath(), "comp20081-files-server1", "/app/uploads/");
            dialogue("user login", "Successful!");        
                
       
        }
       }catch(Exception e){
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
}
