package com.student.springbootREST_StudentPractice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.student.springbootREST_StudentPractice.Student;
import com.student.springbootREST_StudentPractice.service.StudentService;

@RestController
public class StudentRESTController {
	
	@Autowired
	private StudentService studentService;
	
	// get all students
	@GetMapping("students")
	public List<Student> getAllStudents(){
		return studentService.getAllStudents();
		
	}
	
	// get student by StudId
	@GetMapping("student/{studId}")
	public Student getStudById(@PathVariable int studId) {
		return studentService.getStudById(studId);
	}
	
	@PostMapping("student")
	public Student addStud(@RequestBody Student student) {
		studentService.addStud(student);
		return student;
	}
	
	@PutMapping("student")
	public Student updateStud(@RequestBody Student stud) {
		studentService.updateStud(stud);
		return studentService.getStudById(stud.getStudId());
	}
	
	@DeleteMapping("student/{studId}")
	public String deleteStud(@PathVariable("studId") int studId) {
		studentService.deleteStud(studId);
		return "Deleted";
	}

}
