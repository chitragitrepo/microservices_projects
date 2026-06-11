package com.student.springDataJPA;

import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;

import com.student.springDataJPA.model.Student;
import com.student.springDataJPA.repo.StudentRepo;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringDataJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringDataJpaApplication.class, args);
		
		Student s1 = context.getBean(Student.class);
		Student s2 = context.getBean(Student.class);
		Student s3 = context.getBean(Student.class);
		
		
		StudentRepo repo = context.getBean(StudentRepo.class);
		
		
//		s1.setRollNum(101);
//		s1.setName("Chitra");
//		s1.setMarks(96);
//		
//		s2.setRollNum(102);
//		s2.setName("Sowmya");
//		s2.setMarks(90);
//		
//		s3.setRollNum(103);
//		s3.setName("Ruchi");
//		s3.setMarks(99);
//		
//		
//		repo.save(s2);
//		repo.save(s3);
		
		//System.out.println(repo.findAll());
		
		//System.out.println(repo.findById(102));
		
		//Optional<Student> s = repo.findById(109);
		// findbById is a Optional class where it returns a Optional object
		// so if try to store the repo.findById value in Student class object it throws error
		// Student s = repo.findByID(101); -- uncomment and see
		
		
		// here s.orElse gives if the data is present in the database if not it will create new object with null values
		//System.out.println(s.orElse(new Student()));
		
//		System.out.println(repo.findByName("Chitra"));
//		System.out.println(repo.findByMarksGreaterThan(95));
//		
		
		// save() is also used for updating the database or the values directly
		
		// if we want to update marks of a person so we can give it as 
		// initially marks were 90 -- now I change to 93 so will check in Data base
		s2.setRollNum(102);
		s2.setName("Sowmya");
		s2.setMarks(93);
		repo.save(s2);
		//delete() will delete the entire row directly
		//repo.delete(s2);
		
		
		
	}

}
