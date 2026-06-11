package com.example.demo.functionalinterface;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class BiConsumerDemo implements BiConsumer<Integer, Integer> {

    @Override
    public void accept(Integer a, Integer b) {
        System.out.println("printing the sum of numbers : " +(a+b));
    }

    public static void main(String[] args) {
        BiConsumer<Integer, Integer> biConsumer = new BiConsumerDemo();
        biConsumer.accept(12, 18);

        BiConsumer<Integer, Integer> biConsumerLambda = (a, b) -> System.out.println(a+b);
        biConsumerLambda.accept(34, 36);
        BiConsumer<Integer, Integer> sub = (a, b) -> System.out.println(a-b);
        sub.accept(12,7);
        BiConsumer<Integer, Integer> mul = (a, b) -> System.out.println(a*b);
        mul.accept(12,90);
        BiConsumer<Float, Float> multiply = (a, b) -> System.out.println(a*b);
        multiply.accept(20.9f, 23.8f);

//        Consumer<Integer> consumer = (num) -> System.out.println(num * num);
//        biConsumer.andThen(consumer).accept(20,10);

        Map<Integer, String> map = new HashMap<>();
        map.put(1, "doremon");
        map.put(2, "nobitha");
        map.put(3, "shinchan");
        map.put(4, "chutki");
        map.put(5, "bheem");
        map.forEach((k, v) -> {
            System.out.println(k);
            System.out.println(v);
        });
            map.forEach((key, value)-> {
                System.out.println(key);
                System.out.println(value);
            });
    }
}
