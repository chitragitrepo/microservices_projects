package com.example.demo.streams;

import java.util.HashSet;
import java.util.Set;

public class ForEachMethodUsingSet {
    public static void main(String[] args) {

        Set<Person> personSet = new HashSet<>();

        personSet.add(new Person(21, "doremon"));
        personSet.add(new Person(22, "shinchan"));
        personSet.add(new Person(19, "nobitha"));
        personSet.add(new Person(20, "chutki"));

        personSet.stream().forEach((person) -> {
            System.out.println("Person name using SET : "+person.getName());
            System.out.println("Person age using SET : "+person.getAge());
        });

        // befor foreach method normal implementation
        for (Person person: personSet){
            System.out.println("Person name : "+person.getName());
            System.out.println("Person age : "+person.getAge());
        }

        personSet.forEach((person) -> {
            System.out.println(person.getName());
            System.out.println(person.getAge());
        });

        for(Person person : personSet){
            System.out.println(person.getName() + " : "+ person.getAge());
        }

    }
}
