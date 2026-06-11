package com.example.demo.streams;

import java.util.ArrayList;
import java.util.List;

public class ForEachMethodExample {
    public static void main(String[] args) {

        List<Person> personList = new ArrayList<>();

        personList.add(new Person(21, "doremon"));
        personList.add(new Person(22, "shinchan"));
        personList.add(new Person(19, "nobitha"));
        personList.add(new Person(20, "chutki"));

        // normal way to iterate loop

        for(Person person : personList){
            System.out.println("Person name : " + person.getName());
            System.out.println("Person age : " + person.getAge());
        }

        // by using the forEach methods
        System.out.println("!!!!!!!!!!!!  BY suing the for Each method and lambda expression !!!!!!!!!!");
        personList.forEach((person) -> {
            System.out.println(person.getName());
            System.out.println(person.getAge());
        });

        personList.forEach((person) -> {
            System.out.println(person.getAge());
            System.out.println(person.getName());
        });

        // using stream for each

        System.out.println("!!!! by using the stream !!!!!!!");
        personList.stream().forEach((person) ->{
            System.out.println(person.getName());
            System.out.println(person.getAge());
        });




    }
}

class Person{

    private int age;
    private String name;

    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public Person() {
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}
