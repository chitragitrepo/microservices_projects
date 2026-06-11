package com.doremon.SpringBootFirst.service;


import com.doremon.SpringBootFirst.repo.LaptopRepository;
import com.doremon.SpringBootFirst.model.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.font.LayoutPath;

@Service
public class LaptopService {

    @Autowired
    private LaptopRepository repo;
    public void addLaptop(Laptop lap){
        System.out.println("LaptopService.addLaptop() method is called...");
        repo.save(lap);
    }
    public boolean isGoodForProgramming(Laptop lap){
        return true;

    }
}
