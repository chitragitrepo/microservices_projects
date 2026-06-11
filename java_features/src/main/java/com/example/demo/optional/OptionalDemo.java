package com.example.demo.optional;

import java.util.Objects;
import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {

        // the methods in Optional class are of(), empty(), ofNullable()

//        String name = null;
        String name = "Doremon";
        // Optional.of() method
        Optional<String> printName = Optional.of(name);
        System.out.println(printName);

        // Optional.empty() method
        Optional<Object> emptyOptional = Optional.empty();
        System.out.println(emptyOptional);

        Optional<String> stringOptional = Optional.ofNullable(name);
        System.out.println(stringOptional);

        //Optional.orElse method usage -> if the stringOptional value is not present then it gives the default value stored in it
        String defaultOptional = stringOptional.orElse("defaultName");
        System.out.println(defaultOptional);

        // this gives the value of the oprional class object
        // Optional.get() methods gives the vallue of optional object
//        System.out.println(stringOptional.get());
//
        // by using ifPresnt or isPresent

        //OPtional.isPresent method to check the null value

        if(stringOptional.isPresent()){
            System.out.println(stringOptional.get());
        }else {
            System.out.println("No value is present!!!");
        }

        //Optional.orElseGet() method this is similar to the orElse method
        // we use the Supplier interface here and lambda expression

        System.out.println(stringOptional.orElseGet(()->"defaultName"));

        //Optional.orElseThrow()
        // we will use this method and throw the exception explicitly
        String stringUsingOrElseThrow = stringOptional.orElseThrow(() -> new IllegalArgumentException("name is not found!!!"));
        System.out.println(stringUsingOrElseThrow);

        //Optional.ifPresent() method -> this will take the Consumer functional Interface value

        stringOptional.ifPresent((s)-> System.out.println("value is present by using ifPresent method"));


        //filter() method first we write the simple code then we write using filter() method

        String result = "   abc ";
        if(result != null && result.contains("abc")){
            System.out.println(result + "   --- without the filter() method");
        }

        Optional<String> optionalResult = Optional.of(result);
        optionalResult.filter((res)->res.contains("abc"))
                .map(String::trim)
                .ifPresent((res)-> System.out.println(res + "  -- with filter() method"));

    // map() is a optional method which provides a way to transform value in Optional from one type to
        // another

        //in the above example  result = "  abc " I'm adding the spaces to remove this spaces I can
        //use the map() and trim the spaces so

    }
}
