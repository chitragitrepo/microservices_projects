package com.example.demo.lambda;

class ThreadDemo implements Runnable{

    @Override
    public void run() {
        System.out.println("Runnable method is called!!");
    }
}

public class RunnableLambdaImpl {

    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(new ThreadDemo());
        long startTimeOfThread = System.currentTimeMillis();
        thread.start();

//        Runnable runnable = () -> System.out.println("Runnable method called using the lambda!!");
//        Thread threadLambda = new Thread(runnable);
//        threadLambda.start();

        //simplified code

        Thread threadLambda = new Thread(() -> System.out.println("Runnable method called using the lambda!!"));
        threadLambda.start();

//        synchronized (thread) {
//            thread.wait(60);// here we use synchronized() for using the wait() method
//        }
        //or we can also use join() also
        thread.join(60);
        long endTimeOfThread = System.currentTimeMillis();
        System.out.println(endTimeOfThread - startTimeOfThread +" msecs");
        System.out.println("stopping thread without lambda!!");
        thread.stop();
    }

}
