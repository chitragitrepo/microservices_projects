package com.example.demo.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFirstAndFindAnyMethod {
    public static void main(String[] args) {

        List<Integer> array = Arrays.asList(0,3,4,6,7,8,9,2,1,5);


        //findFirst() methods

        Optional<Integer> firstElement = array.stream().findFirst();
        if(firstElement.isPresent()){
            System.out.println(firstElement.get());
        }else {
            System.out.println("Array is empty");
        }

        Optional<Integer> anyElement = array.stream().findAny();
        if(anyElement.isPresent()){
            System.out.println(anyElement.get());
        }else {
            System.out.println("Array is empty");
        }
    }
}
