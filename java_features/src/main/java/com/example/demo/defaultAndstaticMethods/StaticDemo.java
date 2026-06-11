package com.example.demo.defaultAndstaticMethods;


interface Company{

    static String companyName(){
        return "IBM";
    }
}
public class StaticDemo {

    public static void main(String[] args) {

        // we call the static method by using the Interface name directly
        System.out.println(Company.companyName());
    }
}
