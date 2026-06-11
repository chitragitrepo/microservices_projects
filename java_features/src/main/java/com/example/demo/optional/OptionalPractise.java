package com.example.demo.optional;

import java.util.Optional;

public class OptionalPractise {

    public static void main(String[] args) {

        String name = "Doremon";

        Optional<String> o1 = Optional.of(name);
        System.out.println(o1);

        Optional<String> o2 = Optional.empty();
        System.out.println(o2);

        Optional<String> o3 = Optional.ofNullable(name);
        System.out.println(o3);
        //System.out.println(o3.get());


        String o4 = o3.orElse("deafultName");
        System.out.println(o4);

        if(o3.isPresent()){
            System.out.println(o3.get());
        }else
            System.out.println("not found or not present");

        System.out.println(o3.orElseGet(()->"defaultName"));

        System.out.println(o3.orElseThrow(()-> new IllegalArgumentException("name not found")));

        o3.ifPresent((s)-> System.out.println("value is present"));

        String s1 = "  abc  ";
        if(s1!=null && s1.contains("abc")){
            System.out.println(s1 + "  the value without the filter method");
        }

        Optional<String> op = Optional.of(s1);
        op.filter((s) -> s.contains("abc")).map((String::trim)).ifPresent((res) -> System.out.println(res + "  -- with filter"));
    }

}
