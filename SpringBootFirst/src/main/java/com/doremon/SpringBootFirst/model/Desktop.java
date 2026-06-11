package com.doremon.SpringBootFirst.model;

import com.doremon.SpringBootFirst.model.Computer;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Desktop implements Computer {

    public void compile(){
        System.out.println("Desktop.compile() method is called..");
    }



}
