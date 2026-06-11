package com.doremon.SpringBootFirst;

import com.doremon.SpringBootFirst.model.Alien;
import com.doremon.SpringBootFirst.model.Laptop;
import com.doremon.SpringBootFirst.service.LaptopService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootFirstApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringBootFirstApplication.class, args);

		Alien obj = context.getBean(Alien.class);
		System.out.println(obj.getAge());
		obj.code();


		// here I'm creating a Laptop obj

		LaptopService serviceLaptop = context.getBean(LaptopService.class);
		Laptop lap = context.getBean(Laptop.class);
		// using the service class object to perform some operations

		serviceLaptop.addLaptop(lap);
	}

}
