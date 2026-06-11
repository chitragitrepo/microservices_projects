package com.docker.StudentDockerApp.controller;

import com.docker.StudentDockerApp.model.Students;
import com.docker.StudentDockerApp.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentRepo studentRepo;

    @GetMapping("/getStudents")
    public List<Students> getAllStudents(){
        return studentRepo.findAll();
    }

    @RequestMapping("/addStudent")
    public void addStudent(){
        Students s = new Students();
        s.setName("F");
        s.setAge(15);
        studentRepo.save(s);
    }
}
