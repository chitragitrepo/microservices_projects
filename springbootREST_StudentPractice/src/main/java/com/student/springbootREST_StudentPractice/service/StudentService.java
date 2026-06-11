package com.student.springbootREST_StudentPractice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.springbootREST_StudentPractice.Student;
import com.student.springbootREST_StudentPractice.repo.StudentRepo;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepo studentRepo;

	public List<Student> getAllStudents() {
		return studentRepo.getAllStudents();
	}

	public void addStud(Student student) {
		studentRepo.addStud(student);
	}

	public Student getStudById(int studId) {
		return studentRepo.getStudById(studId);
	}

	public void updateStud(Student stud) {
		studentRepo.updateStud(stud);
	}

	public void deleteStud(int studId) {
		studentRepo.deleteStud(studId);
		
	}

}
