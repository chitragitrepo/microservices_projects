package com.student.springDataJPA.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.student.springDataJPA.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {
	
	// so if we want a method which is not there is StudentRepo or in JPARepo
	//then we can create that method by using @Query and by writing query for getting that value from the DATABase
	
	
	// here we writing the query to get the name or list of given name from the database like we can to 
	//get the data of a student by name similar that we did by using ID
	// ?1--> this ? mark takes the name as input and '1' is like first value which is passed in the method 
	// if we have multiple values passed in the method then we can use ?1,?2 etc..
	
	// we can also remove this query and run the code it will work but not in all cases
	// we have language called DSL (Domain specific language--> this will create some methods in the background like by using our properties
	//@Query("select s from Student s where s.name=?1")
	//@query("select s from Student s where s.Id=?1, s.name=?2) example
	List<Student> findByName(String name);
	
	List<Student> findByMarksGreaterThan(int marks);
	

}
