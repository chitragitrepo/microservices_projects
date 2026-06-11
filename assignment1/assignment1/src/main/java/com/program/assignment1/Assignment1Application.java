package com.program.assignment1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Assignment1Application {

	public static void main(String[] args) {
		SpringApplication.run(Assignment1Application.class, args);
        String s = "adi";

        String result = s.chars().mapToObj(c -> String.valueOf((char) (c+1))).reduce("", String::concat);
        System.out.println(result);
	}




}
