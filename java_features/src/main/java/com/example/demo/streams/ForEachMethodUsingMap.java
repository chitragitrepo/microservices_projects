package com.example.demo.streams;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ForEachMethodUsingMap {
    public static void main(String[] args) {

        Map<Integer, Person> personMap = new HashMap<Integer, Person>();

        personMap.put(1, new Person(21, "doremon"));
        personMap.put(2, new Person(22, "shinchan"));
        personMap.put(3, new Person(19, "nobitha"));
        personMap.put(4, new Person(20, "chutki"));

        for(Map.Entry<Integer, Person> personEntry : personMap.entrySet()){
            System.out.println(personEntry.getKey());
            System.out.println(personEntry.getValue());
        }

        personMap.forEach((K, V) -> {
            System.out.println(K +" : "+V.getName() + " : " + V.getAge());
            //System.out.println(V.getName() + " : " + V.getAge());
            //System.out.println(V.getAge());
        });

        Map<Integer, Integer> in = new HashMap<>();

        in.put(1, 101);
        in.put(2, 102);
        in.put(3, 103);
        in.put(4, 104);
        in.put(5, 105);

        for(Map.Entry<Integer, Integer> inP : in.entrySet()){
            System.out.println(inP.getKey() + " : " + inP.getValue());
            //System.out.println(inP.getValue());
        }
    }
}
