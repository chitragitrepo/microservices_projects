package com.example.demo.streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortingByUsingStreams {
    public static void main(String[] args) {

        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Kiwi");
        fruits.add("Pomegranate");
        fruits.add("Papaya");


        System.out.println("Sorted List using stream sort method");
        fruits.stream()
                .sorted(Comparator.naturalOrder())
                .collect(Collectors.toList())
                .forEach(System.out::println);

        System.out.println("Sorted List using Lambda");
        List<String> sortedListWithLambda = fruits.stream()
                                            .sorted((o1,o2)->o1.compareTo(o2))
                                            .collect(Collectors.toList());
        sortedListWithLambda.forEach(System.out::println);
        System.out.println("----------------random--------------------");
        fruits.stream().distinct().sorted().collect(Collectors.toList()).forEach(System.out::println);

        List<String> sortedListWithLambda1 = fruits.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Sorted list : -->  " +sortedListWithLambda1);

        // sorting the list in descending order

        List<String> descendingOrderList = fruits.stream().sorted((o1,o2)->o2.compareTo(o1))
                .collect(Collectors.toList());
        System.out.println("Descending order of list using lambda !!!");
        descendingOrderList.forEach(System.out::println);


        System.out.println("Descending order of list using the stream and sort Comparator method");
        fruits.stream().sorted(Comparator.reverseOrder())
                .collect(Collectors.toList()).forEach(System.out::println);



// here if we use the System.out.println then it will print the output as
        //Sorted list : -->  [Apple, Banana, Kiwi, Orange, Papaya, Pomegranate]

        //if we use the forEach then it will print it as the
//        Descending order of list using the stream and sort Comparator method
//        Pomegranate
//        Papaya
//        Orange
//        Kiwi
//        Banana
//        Apple

    }
}
