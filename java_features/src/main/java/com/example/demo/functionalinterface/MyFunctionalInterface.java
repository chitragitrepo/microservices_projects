package com.example.demo.functionalinterface;

import java.awt.print.Printable;
import java.io.PrintWriter;

@FunctionalInterface
public interface MyFunctionalInterface {
    void printMsg(String msg);

    default void message(String text){
        System.out.println(text);
    }

    static void textMsg(String text, PrintWriter writer){
        writer.write(text);
    }
}
