package com.example.demo.functionalinterface;

import java.util.function.BiFunction;
import java.util.function.Function;

public class BiFunctionalInterfaceExample implements BiFunction<Integer, Integer, Integer> {

    @Override
    public Integer apply(Integer a, Integer b) {
        return (a+b);
    }

    public static void main(String[] args) {

        BiFunction<Integer,Integer, Integer> biFunction = new BiFunctionalInterfaceExample();
        System.out.println(biFunction.apply(20, 80));

        // using the lambda expression

        BiFunction<Integer,Integer, Integer> biFunctionUsingLambda = (a, b) -> (a+b);

        BiFunction<Integer,Integer, Integer> subtraction = (a, b) -> (a-b);

        BiFunction<Integer,Integer, Integer> multiplication = (a, b) -> (a*b);
        System.out.println(biFunction.apply(2, 9));
        System.out.println(subtraction.apply(2, 9));
        System.out.println(multiplication.apply(2, 9));

        Function<Integer, Integer> function = (num) -> num * num;
        // here first it will add the both numbers using biFunction object then it will multiply the
        // the result using the function object
        System.out.println(biFunction.andThen(function).apply(10,10));

        BiFunction<Integer, Integer, Integer> lam = (a, b) -> (a*b);
        System.out.println(lam.apply(30, 34));

        Function<Integer, Integer> lam1 = (a) -> a * a;
        System.out.println(biFunction.andThen(lam1).apply(2, 3));

    }




}
