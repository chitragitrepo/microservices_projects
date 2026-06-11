package com.example.demo.lambda;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

interface Addable{
    int addition(int a, int b);
}
interface Subtraction{
    int subtraction(int a, int b);
}

class AddableImpl implements Addable{

    @Override
    public int addition(int a, int b) {
        return (a+b) ;
    }
}

class SubImpl implements Subtraction{

    @Override
    public int subtraction(int a, int b) {
        return (a-b);
    }
}
public class LambdaParameters {

    public static void main(String[] args) {
        //Addable addTwoNumbers = (int a, int b) -> (a+b);
        Addable addTwoNumbers = (a, b) -> (a+b);
        System.out.println(addTwoNumbers.addition(1,3));

        Subtraction subTwoNumbers = (a, b) -> (a-b);
        System.out.println(subTwoNumbers.subtraction(3,7));

        BiConsumer<Integer, Integer> biConsumer = (a, b) -> System.out.println(a+b);
        biConsumer.accept(4,99);

        List<Integer> list = new ArrayList<>();
        list.add(87);
        list.add(56);
        list.add(45);
        list.add(90);


        Stream<Integer> stream = list.stream().filter(i-> i>=47).sorted((i1, i2) -> i2.compareTo(i1));
        System.out.println("Sorted List is ~~~~~~~~~~");
        stream.forEach(x -> System.out.println(x));



    }
}

class Helper{
    public static void greet(){
        System.out.println("Heloo from Helper class just calling this static method");
    }
}

class MainHelper{
    public static void main(String[] args){
        Helper.greet();
    }
}

class SortingByString{
    public static void main(String[] args) {

        List<String> listString = Arrays.asList("Ramesh", "Lahari", "Chitra", "Sowmya", "Vishu");

        listString.stream().sorted().collect(Collectors.toList()).forEach(x-> System.out.println(x));
        listString.stream().sorted((i1,i2)->i2.compareTo(i1)).collect(Collectors.toList()).forEach(i-> System.out.println(i));
        System.out.println(listString.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList()));

        System.out.println("max value in the list : "+ listString.stream().max((i1,i2) ->(i1.compareTo(i2))).get());
        System.out.println("min value in the list : "+ listString.stream().min((i1,i2) -> i1.compareTo(i2)).get());

        List<Integer> list = new ArrayList<>();
        list.add(51);
        list.add(88);
        list.add(43);
        list.add(12);
        list.add(67);
        list.add(68);

        Object[] inList = list.stream().filter(i->i%2==0).toArray();
       Set<Integer> inSet = list.stream().filter(i->i%2!=0).collect(Collectors.toSet());
        System.out.println(inSet);
        for (Object o : inList){
            System.out.println("elements are : "+ o);
        }

        String[] name = {"code", "decode", "hello world"};

        Stream.of(name).filter(x->x.length()>4).forEach(x-> System.out.println(x));




        List<Integer> l = Arrays.asList(1, 8, 9, 4, 7);
        System.out.println(l.stream().filter(x -> x%2==0).map(a -> a+a).filter(x -> x>5).count());
        System.out.println("printing !!!!! ");
        l.stream().filter(x -> x%2==0).peek(System.out::println).map(a -> a+a).filter(x -> x>5).forEach(System.out::println);

        System.out.println(l.stream().reduce((a,b) -> (a+b)).get());
        System.out.println(l.stream().reduce((a,b) -> (a*b)).get());



        //to find the duplicate elements from the list
        List<Integer> listInt = Arrays.asList(10,28,87,10,20,76,28,80,80,10);
        // from the above list 10,28,80 are duplicate numbers
        // we need to create a Set becoz it does not store duplicate number so for that

        Set<Integer> set = new HashSet<>();

        // now we will filter the list from duplicate numbers
//        System.out.println("Printing the numbers with out duplicates ----");
//        listInt.stream().filter(x-> set.add(x)).forEach(x-> System.out.println(x));

        // now we print the duplicate elements from the list
        System.out.println("Printing the duplicate elements from the list --");
        listInt.stream().filter(x ->!set.add(x)).collect(Collectors.toSet()).forEach(x-> System.out.println(x));


        FunctionalInterfaceForMultiplyingTwoNumbers multiplicationOfTwoNumbers = (a, b) -> a*b;

        System.out.println("multiplication of two numbers is : "+multiplicationOfTwoNumbers.multiply(3,6));


        //limit()

        listInt.stream().limit(5).forEach(x-> System.out.println(x));
        System.out.println("-------------------");

        //skip()
        listInt.stream().skip(4).forEach(x-> System.out.println(x));

        // counting the number of occurence of all words in given sentence

        String s = "welcome to code decode and code decode welcome you";

        List<String> strlist = Arrays.asList(s.split(" "));

        // here groupingBy collects all the words together and Collectors.counting gives the count
        // as we have the output as map-> key value pair we are using map to print the output

        Map<String, Long> map = strlist.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(map);


        System.out.println(isPrime(7));

        List<Double> sqrtOf10Primes = Stream.iterate(1, i->i+1)
                .filter(SortingByString :: isPrime ).peek(x-> System.out.println(x))
                .map(Math::sqrt)
                .limit(10)
                .collect(Collectors.toList());
        System.out.println("square root of first 10 prime numbers : " +sqrtOf10Primes);


        List<List<Integer>> listToMapTOFlatmap = [[1,2,3,4], [4,5,6,7],[8,9]];

    }
    // find if the number is prime or not
    public static boolean isPrime(int n){

        //boolean isDivisible = false;
        return n > 1&&IntStream.range(2, n).noneMatch(x->n%x==0);

    }



}


