package com.example.demo.functionalinterface;

class ThreadDemo implements Runnable{

    @Override
    public void run() {
        System.out.println("Running the thread!!");
    }
}
public class RunnableLambdaExample {
    public static void main(String[] args) {

        Thread thread =new Thread(new ThreadDemo());
        thread.start();

        Runnable runnable = () -> System.out.println("Thread is running using lambda expression!!");

        Thread threadLambda = new Thread(runnable);
        threadLambda.start();

        Runnable run = () -> System.out.println("just calling the method again!! ");
        Thread t1 = new Thread(run);
        t1.run();

    }
}
