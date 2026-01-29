package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.CustomerService;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final CustomerService customerService;
	@Autowired
	StudentService studentService;

    StudentController(CustomerService customerService) {
        this.customerService = customerService;
    }

	@GetMapping("/all")
	public List<Student> allStudent(){
		List<Student>allStu=studentService.getAllStudentdetails();
		return allStu;
	}
	
	@GetMapping("/count")
	public Long studentCount() {
	Long stuCount=	studentService.totalStudentCount();
	return stuCount;
	}
	
//	@PostMapping("/search")
//	public List<Student>search(@RequestParam String stuName,@RequestParam )
	
	
}
