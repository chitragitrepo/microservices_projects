package com.example.exceptions;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class ExceptionDemo {

    public static void show(){
//        sayHello(null);
        FileReader file =  null;

        try {
            file = new FileReader("file.txt");
            System.out.println("file is opened");
            int value = file.read();
            new SimpleDateFormat().parse("");
//        }catch (FileNotFoundException e){
//            //System.out.println("File is not found!!");
//            System.out.println(e.getMessage());
//            //e.printStackTrace();
        }catch (IOException | ParseException ex) {
            ex.printStackTrace();
            System.out.println("Could not read the data");
//        } catch (ParseException e) {
//            throw new RuntimeException(e);
        }
        finally {
            if(file != null) {
                try {
                    file.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

        }
    }

    public static void sayHello(String name){
        System.out.println("Helloo "+name.toUpperCase());
    }
}
