package com.example.demo.functionalinterface;

import java.util.function.BiPredicate;

public class BiPredicateDemo implements BiPredicate<String, String> {

    @Override
    public boolean test(String s1, String s2) {
        return s1.equals(s2);
    }

    public static void main(String[] args) {

        BiPredicate<String, String> biPredicate = new BiPredicateDemo();
        System.out.println(biPredicate.test("doremon", "doremon"));
        System.out.println(biPredicate.test("nobitha", "NobItha"));

        // using lambda

        BiPredicate<String, String> biPredicateLambda = (s1, s2) -> s1.equals(s2);
        System.out.println(biPredicateLambda.test("doremon", "doremon"));

        BiPredicate<Integer, Integer> biPredicate1 = (x, y) -> (x>y);
        BiPredicate<Integer, Integer> biPredicate2 = (x, y) -> (x==y);

        boolean result = biPredicate1.and(biPredicate2).test(20, 10);
        boolean resultOfOr = biPredicate1.or(biPredicate2).test(20,10);

        System.out.println("and result : "+ result);
        System.out.println("or result : "+ resultOfOr);
    }
}
