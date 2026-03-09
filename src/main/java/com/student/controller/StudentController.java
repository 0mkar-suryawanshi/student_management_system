package com.student.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.student.entity.Student;
import com.student.service.StudentService;


@Controller
public class StudentController {
	
	
	private StudentService studentService;

	public StudentController(StudentService studentService) {
		super();
		this.studentService = studentService;	
	}
	//handler method to handle list students and return mode and view
	
	@GetMapping("/students")
	public String listStudents(Model model) {
		model.addAttribute("students",studentService.getAllStudents());
		return "students";
		
	}
	
	@GetMapping("/students/new")
	public String createStudentForm(Model model) {
		//create student object to hold student form data
		Student student  = new Student();
		model.addAttribute("student",student);
		return "create_student";
		
		
	}
	
	@PostMapping("/students")
	public String saveStudent(@ModelAttribute("student") Student student) {
		studentService.saveStudent(student);
		return "redirect:/students";
		
		
	}
	
	// Show edit form
	@GetMapping("/students/update/{id}")
	public String editStudentForm(@PathVariable Long id, Model model) {
	    Student student = studentService.getStudentById(id);
	    model.addAttribute("student", student);
	    return "edit_student"; // Thymeleaf template for editing // ye update student form e le jayega
	}

	// Handle update form submission
	@PostMapping("/students/{id}")
	public String updateStudent(@PathVariable Long id,
	                            @ModelAttribute("student") Student student) {
	    // existing student from DB
	    Student existingStudent = studentService.getStudentById(id);
	    existingStudent.setFirstName(student.getFirstName());
	    existingStudent.setLastName(student.getLastName());
	    existingStudent.setEmail(student.getEmail());

	    studentService.updateStudent(existingStudent);
	    return "redirect:/students";
	}

	// Delete student
	@GetMapping("/students/delete/{id}")
	public String deleteStudent(@PathVariable Long id) {
	    studentService.deleteStudentById(id);
	    return "redirect:/students";
	}


}
