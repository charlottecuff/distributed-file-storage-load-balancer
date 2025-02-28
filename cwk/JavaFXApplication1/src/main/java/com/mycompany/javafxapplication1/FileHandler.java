/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 *
 * @author ntu-user
 */
public class FileHandler {
    
    public static void uploadFileToDocker(String filePath, String containerName, String containerPath) {
        try {
            String command = "docker cp " + filePath + " " + containerName + ":" + containerPath;
            System.out.println("Executing: " + command);

            ProcessBuilder processBuilder = new ProcessBuilder("powershell.exe", "/c", command);
            processBuilder.redirectErrorStream(true);
            Process process = processBuilder.start();

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            int exitCode = process.waitFor();
            if (exitCode == 0) {
                System.out.println("✅ File uploaded successfully!");
            } else {
                System.err.println("❌ File upload failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
