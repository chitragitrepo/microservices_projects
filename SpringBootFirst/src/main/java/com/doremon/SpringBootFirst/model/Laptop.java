package com.doremon.SpringBootFirst.model;

import com.doremon.SpringBootFirst.model.Computer;
import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer {

    public void compile(){
        System.out.println("Laptop.compile() method is called..");
    }

}
