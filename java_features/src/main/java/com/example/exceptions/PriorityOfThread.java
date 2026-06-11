package com.example.exceptions;


class MyThreadPriority extends Thread{

    public void run(){
        System.out.println("current running thread : "+currentThread().getName() + "\n" +
                "getting the priority of the thread : "+currentThread().getPriority());

    }

}
public class PriorityOfThread {

    public static void main(String[] args) {

        MyThreadPriority t1 = new MyThreadPriority();
        t1.setName("default priority thread");
        t1.start();// gives the default priority

        // gives the priority which we have set to the thread i.e normal priority
        MyThreadPriority t2 = new MyThreadPriority();
        t2.setName("Normal priority thread");
        t2.setPriority(Thread.NORM_PRIORITY);
        t2.start();

        MyThreadPriority t3 = new MyThreadPriority();
        t3.setName("Minimum priority thread");
        t3.setPriority(Thread.MIN_PRIORITY);
        t3.setDaemon(true);
        t3.start();
        System.out.println("I have set the t3 as daemon thread");

        MyThreadPriority t4 = new MyThreadPriority();
        t4.setName("Maximum priority thread");
        t4.setPriority(Thread.MAX_PRIORITY);
        t4.start();

        //t3.setDaemon(true);
    }

}
