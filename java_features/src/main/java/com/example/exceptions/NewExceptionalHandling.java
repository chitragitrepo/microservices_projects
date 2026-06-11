package com.example.exceptions;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class NewExceptionalHandling {

    static volatile boolean var = false;

    public static void main(String[] args) {

//        ExceptionDemo.show();
//
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//        try {
//            int j = Integer.parseInt(br.readLine());
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }

//        int i = 5;
//        try {
//            if (i < 10) {
//                throw new MyException("given value is less than 10 !!!");
//            }
//        } catch (Exception e) {
//            System.out.println(e);
//        }



        int age = 15;
        try {
            if(age < 18){
                throw new MyAgeIsNegativeException("age is less than 18 yrs !!");
            }
        }catch (MyAgeIsNegativeException e){
            System.out.println(e.getMessage());
        }

    }


}

class MyAgeIsNegativeException extends  Exception{
//    public MyException(String msg) {
//        super(msg);
//    }

    String errorMsg;
    public MyAgeIsNegativeException(String errorMsg){
        this.errorMsg = errorMsg;
    }

    @Override
    public String toString() {
        return errorMsg;
    }
}






