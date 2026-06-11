package com.example.demo.methodReference;

import java.lang.reflect.Array;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;

// creating a functional interface
@FunctionalInterface
interface Printable{
    void printable(String msg);
}


public class MethodReferenceDemo {

    // creating an instance method
    public void display(String msg){
        msg = msg.toUpperCase();
        System.out.println(msg);
    }

    // creating a static method
    public static int addition(int a, int b){
        return (a + b);
    }
    // one more static method
    public static String print(String input){
        return input + "   Hello!!";
    }
    public static void main(String[] args) {

        // normal lambda expression
        Function<Integer, Double> function = (input) -> Math.sqrt(input);
        System.out.println("The normal lambda expression to get the square root value : "+function.apply(16));

//1. Method reference to the static method  (here Math.sqrt() is a static method

        Function<Integer, Double> functionMethodRefStatic = Math::sqrt;
        System.out.println("The method ref to static method to get the square root value : "+functionMethodRefStatic.apply(64));

        // lambda expression
        BiFunction<Integer, Integer, Integer> biFunction = (a, b)->MethodReferenceDemo.addition(a, b);
        System.out.println("Addition with lambda expression : " + biFunction.apply(11,12));

        // method reference to static method
        BiFunction<Integer, Integer, Integer> biFunctionMethodRef = MethodReferenceDemo::addition;
        System.out.println("Addition with Method Reference : "+ biFunctionMethodRef.apply(12,11));

        // practise
        Function<String, String> funct = MethodReferenceDemo::print;
        System.out.println(funct.apply("Shinchan"));

// 2. Method reference to an instance method of object

        // creating and object for the class
        MethodReferenceDemo methodReferenceDemo = new MethodReferenceDemo();

        //lambda expression
        Printable print = (msg) -> methodReferenceDemo.display(msg);
        print.printable("Hello World!!!");

        //method reference
        Printable printMethodRef = methodReferenceDemo::display;
        printMethodRef.printable("Hello world with method reference!!");

// 3. Reference to instance method of an arbitrary object
        //Sometimes we call a method of argument in the lambda expression
        // In that case we can use a method reference to call an instance
        // method of an arbitrary objecct of a specific type

        //lambda function
        Function<String, String> stringFunction = (String input) -> input.toLowerCase();
        System.out.println(stringFunction.apply("HELLO WORLD !!"));

        // method reference
        Function<String, String> stringFunctionMethodRef = String::toLowerCase;
        System.out.println(stringFunctionMethodRef.apply("HELLO WORLD WITH METHOD REFERENCE!!!"));


        Integer intArry[] = {1, 45, 43,34,56, 53, 78, 06 , 07,37,90};

        Arrays.sort(intArry, (o1, o2) -> o1.compareTo(o2));
        Arrays.sort(intArry, Integer::compareTo);
        System.out.println("Sorted array is : "+Arrays.toString(intArry));
        int secondHighest = intArry[intArry.length-2];
        System.out.println(secondHighest+ " - secondHighest number");
        Arrays.sort(intArry, Comparator.reverseOrder());
        System.out.println("reverse of sorted array : "+Arrays.toString(intArry));


// 4. reference to a constructor

        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("mango");
        fruits.add("custard apple");
        fruits.add("banana");
        fruits.add("orange");

        //lambda expression
        // here I want to convert the list in to a set
        Function<List<String>, Set<String>> setFunction = (fruitsList)->new HashSet<>(fruitsList);
        System.out.println(setFunction.apply(fruits));

        //method reference

        Function<List<String>, Set<String>> setFunctionMethodRef = HashSet::new;
        System.out.println(setFunctionMethodRef.apply(fruits)+ " --- using constructor method ref");


    }

}
