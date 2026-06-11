package com.schedule.java_springBoot_scheduling.runnable;

public class MainClassForRunnable {
    public static void main(String[] args) {

        RunnableDemo runnableDemo = new RunnableDemo();
        Thread thread = new Thread(runnableDemo);

        thread.start();

        for(int i =0;i<=100;i++){
            System.out.println("I'm executed by main Thread !!!");
        }
    }
}
