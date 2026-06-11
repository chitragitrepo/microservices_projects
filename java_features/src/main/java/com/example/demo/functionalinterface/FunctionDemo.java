package com.example.demo.functionalinterface;

import java.util.function.Function;

class FunctionImpl implements Function<String, Integer>{

    @Override
    public Integer apply(String s) {
        return s.length();
    }
}

public class FunctionDemo {
    public static void main(String[] args) {

        Function<String, Integer> function = new FunctionImpl();
        System.out.println(function.apply("Doremon_Nobitha"));

        // using lambda
        Function<String, Integer> functLambda = (s) -> s.length();
        System.out.println(functLambda.apply("Doremon_Nobitha"));

        Function<String, String> lamb = (s) ->s.toUpperCase();
        System.out.println(lamb.apply("doremon"));

        // the above two lines of code has done the work of above line 5 to 17 work just in two lines
        }
    //Function is a functional Interface class in java.util.function package
    }

