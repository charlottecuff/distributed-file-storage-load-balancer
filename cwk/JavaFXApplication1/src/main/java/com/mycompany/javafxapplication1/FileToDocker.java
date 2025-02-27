/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

import java.io.File;
import java.io.IOException;

/**
 *
 * @author ntu-user
 */
public class FileToDocker {
    private static final String containerName = "comp20081-files-server4"; // Replace with your container name or ID
    private static final String DEST_PATH = "/app/uploads/"; // Destination inside container
    
    public FileToDocker(String containerName){
       // this.containerName = containerName;
        //this.DEST_PATH = 
    }
    
     private void copyFileToDocker(File file) {
        String sourcePath = file.getAbsolutePath();
        String destination = containerName + ":" + DEST_PATH + file.getName();

        ProcessBuilder processBuilder = new ProcessBuilder("docker", "cp", sourcePath, destination);
        processBuilder.redirectErrorStream(true);

        try {
            Process process = processBuilder.start();
            int exitCode = process.waitFor();
            
            if (exitCode == 0) {
                System.out.println("✅ File successfully copied to Docker container!");
            } else {
                System.out.println("❌ Error copying file. Exit code: " + exitCode);
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

   
    
}
