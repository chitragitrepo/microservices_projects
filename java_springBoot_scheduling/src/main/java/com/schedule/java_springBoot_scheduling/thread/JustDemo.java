package com.schedule.java_springBoot_scheduling.thread;

public class JustDemo {

    public static void main(String[] args) {

        //System.out.println(Thread.currentThread().getName());

        ThreadsClass threadsClass = new ThreadsClass();
        //threadsClass.setDaemon(true);
        threadsClass.setName("ThreadClass");
        threadsClass.start();
        //threadsClass.start();// restaring the thread again will give IllegalThreadException
        for(int i = 0;i<=10;i++){
            System.out.println("I'm executed by main Thread !!! "+i);
        }
    }
}
