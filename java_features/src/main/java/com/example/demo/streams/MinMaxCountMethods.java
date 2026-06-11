package com.example.demo.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MinMaxCountMethods {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(12, 45, 87, 908, 7654, 345, 765, 890);


        long noOfElements = list.stream().count();
        System.out.println(noOfElements);


        Stream<Integer> stream = Stream.of(12, 45, 87, 908, 7654, 345, 765, 890);
        System.out.println("No of elements in the stream : " +stream.count());


        Stream<Integer> stream1 = Stream.of(12, 45, 87, 908, 7654, 345, 765, 890);
        Optional<Integer> maxNumber = stream1.max(Integer::compare);
        maxNumber.ifPresent(System.out::println);

        Stream<Integer> stream2 = Stream.of(12, 45, 87, 908, 7654, 345, 765, 890);
        Integer minNumber = stream2.min(Integer::compare).get();
        System.out.println(minNumber);

        System.out.println(list.stream().max(Integer::compare).get());
        System.out.println(list.stream().min(Integer::compare).get());

        List<Integer> i = Arrays.asList(6,8,4,5,9,2,0,1);
        i.stream().min(Integer :: compare).stream().collect(Collectors.toList()).forEach(System.out::println);

        i.stream().max(Integer::compare).stream().collect(Collectors.toList()).forEach(System.out::println);
        // if we use stream then we need to create a new stream for finding the min or max values
        // so using list we can find the mix and max values easily
        System.out.println(i.stream().max(Integer::compare).get());
    }
}
