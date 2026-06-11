package com.doremon.springDataRestDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringDataRestDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDataRestDemoApplication.class, args);
	}


	// so basically in this SprinDataTESTDemo project we dont use the controller or the service classes for calling the data from the
	// Database we can directly call the Data from the database by same links which we used for getting data by using the
	// controller and service but we should have the data in the database beforehand
	// just by running the main SpringBootApllication calss we can get the data in the postman
}
