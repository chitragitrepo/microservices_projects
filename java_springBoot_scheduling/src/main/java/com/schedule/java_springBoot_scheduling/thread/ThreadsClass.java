package com.schedule.java_springBoot_scheduling.thread;

public class ThreadsClass extends Thread{

    @Override
    public void run() {
        //Thread.currentThread().start();// this also gives illegalThreadException
        //// here we r startin the thread by using super.start() method
        for (int i=0;i<=100;i++){
            System.out.println("I'm executed by a child thread "+ i);
            //System.out.println("I am daemon thread or not " + Thread.currentThread().isDaemon());
            System.out.println("thread name - "+Thread.currentThread().getName());
        }
    }
}
