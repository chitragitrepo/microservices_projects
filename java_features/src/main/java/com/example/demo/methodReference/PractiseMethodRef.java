package com.example.demo.methodReference;


import java.lang.reflect.Array;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Function;

interface Writable{
     void write(String msg);
}
public class PractiseMethodRef {

    public static String s(String s){
        return ("Just a sample static methods!!" + s);
    }

    public static void main(String[] args) {

        Function<Integer, Double> sqrt = (i) -> Math.sqrt(i);
        System.out.println(sqrt.apply(10));

        Function<Integer, Double> sqrtMethod = Math::sqrt;
        System.out.println(sqrtMethod.apply(23));

        Function<String, String> a = (input) -> PractiseMethodRef.s(input);
        System.out.println(a.apply("Doremon"));

        Function<String, String> b = PractiseMethodRef::s;
        System.out.println(b.apply("dore"));

        PractiseMethodRef practiseMethodRef = new PractiseMethodRef();

        Writable c = (m) -> practiseMethodRef.print(m);
        c.write("Nobitha");

       Writable d = practiseMethodRef::print;
       c.write("nobitha");

    }

    public void print(String msg){
        msg = msg.toUpperCase();
        System.out.println(msg);

        Function<String, String> e = (String mg) -> mg.toLowerCase();
        System.out.println(e.apply("DOREMON"));

        Function<String, String> f = String::toLowerCase;
        System.out.println(f.apply("DOREMON"));

        List<Integer> array = Arrays.asList(45, 89, 67, 87 , 90, 85, 45, 34, 54);
        array.sort((o1, o2) -> o1.compareTo(o2));
        System.out.println(array);
        array.sort( Integer::compare);
        System.out.println(array);

        array.sort(Comparator.reverseOrder());
        System.out.println(array);

        System.out.println(array.get(1));

        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("apple");
        arrayList.add("mango");
        arrayList.add("custard apple");
        arrayList.add("banana");
        arrayList.add("orange");

        Function<List<String>, Set<String>> listToSet = (arrayList1) -> new HashSet<>(arrayList);
        System.out.println(listToSet.apply(arrayList));

        Function<List<String>, Set<String>> listToSetMet = HashSet::new;
        System.out.println(listToSet.apply(arrayList));

    }
}
