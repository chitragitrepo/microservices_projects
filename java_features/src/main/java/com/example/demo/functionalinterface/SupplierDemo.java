package com.example.demo.functionalinterface;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.function.Supplier;

class SupplierImpl implements Supplier<LocalDateTime>{

    @Override
    public LocalDateTime get() {
        return LocalDateTime.now();
    }// this supplier functional interface has get() method here we are using to get the LocalDateAndTime
}
public class SupplierDemo {
    public static void main(String[] args) {

        Supplier<LocalDateTime> supplier = new SupplierImpl();
        System.out.println(supplier.get());


        Supplier<LocalDateTime> supplierLambda =  () -> LocalDateTime.now();
        System.out.println(supplierLambda.get());

        Supplier<LocalTime> lam = () -> LocalTime.now();
        System.out.println(lam.get());
    }
}
