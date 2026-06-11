package com.schedule.java_springBoot_scheduling.runnable;

public class RunnableDemo implements Runnable{
    @Override
    public void run() {
        for (int i=0;i<=100;i++){
            System.out.println("I'm executed by a child thread");
        }
    }
}
