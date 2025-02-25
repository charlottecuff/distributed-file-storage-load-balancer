/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

/**
 *
 * @author ntu-user
 */
public class Task {
    private final String name;
    private final long delay;
    private final long startTime;
    
    public Task(String name, long delay){
        this.name = name;
        this.delay = delay;
        this.startTime = System.currentTimeMillis();
    }
    
    public String getName(){
        return name;
    }
    public long getDelay(){
        return delay;
    }
    public long getStartTime(){
        return startTime;
    }
    
    public boolean isReady(){
        return System.currentTimeMillis() >= startTime + delay;
    }
}
