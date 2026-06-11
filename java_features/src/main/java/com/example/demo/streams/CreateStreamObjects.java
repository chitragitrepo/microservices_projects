package com.example.demo.streams;

import java.util.*;
import java.util.stream.Stream;

public class CreateStreamObjects {
    public static void main(String[] args) {

        //create a stream
        Stream<String> streamOfArray = Stream.of("a","b","c");
        streamOfArray.forEach(System.out::println);

        Stream<Integer> s = Stream.of(1,2,3,4,5,6,7,8);
        s.forEach(System.out::println);

        //create a stream fom sources
        //from Collection -- here it is collection of strings
        Collection<String> streamOfCollections = Arrays.asList("JAVA", "PYTHON", "SPRING", "LINUX");
        Stream<String> streamCollection = streamOfCollections.stream();
        streamCollection.forEach(System.out::println);

        //from List -- here it is list of string objects
        List<String> streamOfList = Arrays.asList("Orange", "Apple", "Banana", "Lemon", "Potato");
        Stream<String> streamList = streamOfList.stream();
        streamList.forEach(System.out::println);

        // from Set
        // we can assign values to a set like this also
        Set<String> streamOfSet = new HashSet<>(Set.of("pink", "blue", "black","yellow", "white"));
        Stream<String> streamSet = streamOfSet.stream();
        streamSet.forEach(System.out::println);

        // from Arrays
        String[] streamOfArrays = {"1", "2", "3"};
        Stream<String> streamArray = Arrays.stream(streamOfArrays);
        streamArray.forEach(System.out::println);


    }
}
