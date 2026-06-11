package com.example.demo.functionalinterface;

import java.util.function.Consumer;

//class ConsumerImpl implements Consumer<String>{
//
//    @Override
//    public void accept(String input) {
//        System.out.println(input);
//    }// this method will just accept the input value and I am printing that input value
//}
public class ConsumerDemo {
    public static void main(String[] args) {

//        Consumer<String> consumer = new ConsumerImpl();
//        consumer.accept("Hello World!!!");

        Consumer<String> consumerLambda = (input) -> System.out.println(input);
        consumerLambda.accept("Hello World!!");

        Consumer<String> lam = (i) -> System.out.println(i);
        lam.accept("Hiii");
    }
}
// Consumer is a functional Interface class in java.util.function package