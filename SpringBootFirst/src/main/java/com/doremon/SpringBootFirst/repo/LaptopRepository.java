package com.doremon.SpringBootFirst.repo;

import com.doremon.SpringBootFirst.model.Laptop;
import org.springframework.stereotype.Repository;

@Repository
public class LaptopRepository {

    public void save(Laptop lap){
        System.out.println("LaptopRepository.save() method is called.."+"\n"+"Data is saved in Repository");

    }
}
