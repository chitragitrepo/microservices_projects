package com.student.springbootREST_StudentPractice.repo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.student.springbootREST_StudentPractice.Student;

@Repository
public class StudentRepo {

	
	List<Student> students = new ArrayList<>(Arrays.asList(
							new Student(101, "Chitra", "ECE", 2),
							new Student(102, "Sowmya", "CSE", 4),
							new Student(103, "Ruchi", "EEE", 3),
							new Student(104, "Ramesh", "MBA", 2),
							new Student(105, "Vishu", "EEE", 1)
							));
	
	// getting all the students
	public List<Student> getAllStudents() {
		return students;
	}

// adding new student
	public void addStud(Student student) {
		students.add(student);
		System.out.println(students);
	}

	// get student by ID
	public Student getStudById(int studId) {
		for(Student studById : students) {
			if(studById.getStudId() == studId) {
				return studById;
			}
		}
		return null;
	}

	public Student updateStud(Student stud) {
		for(Student updateStud : students) 
			if(updateStud.getStudId() == stud.getStudId()) {
				updateStud.setDept(stud.getDept());
				updateStud.setStudName(stud.getStudName());
				updateStud.setYear(stud.getYear());
		}
		return null;
	}

	public void deleteStud(int studId) {
		for(Student deleteStud : students) {
			if(deleteStud.getStudId() == studId) {
				students.remove(studId);
			}
		}
	}

}
