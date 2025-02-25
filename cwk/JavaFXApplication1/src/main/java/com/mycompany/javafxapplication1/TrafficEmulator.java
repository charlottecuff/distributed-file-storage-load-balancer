/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;

/**
 *
 * @author ntu-user
 */
public class TrafficEmulator {
   
    private final Queue<Task> waitingQueue = new LinkedList<>();
    private final Queue<Task> processingQueue = new LinkedList<>();
    private final Queue<Task> readyQueue = new LinkedList<>();
    private final List<Long> resources;
    private final Random random = new Random();
    private final List<String> completedTasks = new ArrayList<>();

    public TrafficEmulator(int resourceCount) {
        resources = new ArrayList<>(Collections.nCopies(resourceCount, 0L)); // Initialize with zero time left
    }

    public void addTask(String taskName, int delayStart, int delayEnd) {
        int delay = delayStart + random.nextInt(delayEnd); // Random delay between delayStart and delayEnd
        Task task = new Task(taskName, delay);
        waitingQueue.offer(task);
    }

    public void processTasks() {
        // Move tasks from waiting to processing if a resource is free
        for (int i = 0; i < resources.size() && !waitingQueue.isEmpty(); i++) {
            if (resources.get(i) == 0L) {  // Resource is free
                Task task = waitingQueue.poll();
                processingQueue.offer(task);
                resources.set(i, task.getDelay() + System.currentTimeMillis());
                System.out.println("Processing task: " + task.getName() + " with delay: " + task.getDelay() / 1000 + " seconds.");
            }
        }

        // Move tasks from processing to readyQueue if their delay is over
        Iterator<Task> taskIterator = processingQueue.iterator();
        for (int i = 0; i < resources.size(); i++) {
            if (resources.get(i) > 0 && resources.get(i) <= System.currentTimeMillis()) {
                if (taskIterator.hasNext()) {
                    Task task = taskIterator.next();
                    taskIterator.remove();
                    readyQueue.offer(task); // Move to readyQueue
                    resources.set(i, 0L);  // Free the resource
                    System.out.println("Task moved to ready: " + task.getName());

                    // Add to completedTasks in the desired format
                    completedTasks.add(task.getName() + " - " + (task.getDelay() / 1000) + "s");
                }
            }
        }
    }

    public void showProgress() {
        System.out.println("Progress Report:");
        System.out.println("Waiting Queue: " + waitingQueue.size() + " tasks");
        System.out.println("Processing Queue: " + processingQueue.size() + " tasks");
        System.out.println("Ready Queue: " + readyQueue.size() + " tasks");
        System.out.println("Resources Status:");
        for (int i = 0; i < resources.size(); i++) {
            long timeLeft = resources.get(i) - System.currentTimeMillis();
            if (timeLeft > 0) {
                System.out.println("  Resource " + (i + 1) + ": " + (timeLeft / 1000) + " seconds remaining");
            } else {
                System.out.println("  Resource " + (i + 1) + ": Free");
            }
        }
        System.out.println();
    }

    public boolean allTasksReady() {
        return readyQueue.size() == 40;
    }

    // New method to display the tasks in the readyQueue with their delays
    public void showReadyQueue() {
        System.out.println("Tasks in Ready Queue:");
        for (Task task : readyQueue) {
            System.out.println(task.getName() + " - " + (task.getDelay() / 1000) + "s");
        }
    }

    public void showCompletedTasks() {
        System.out.println("Completed Tasks:");
        for (String task : completedTasks) {
            System.out.println(task);
        }
    }
    
}
