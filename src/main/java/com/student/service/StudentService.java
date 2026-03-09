package com.student.service;

import java.util.List;

import com.student.entity.Student;

public interface StudentService {
	
	List<Student> getAllStudents();
	
	Student saveStudent(Student student);

	Student getStudentById(Long id);

	void updateStudent(Student existingStudent);

	void deleteStudentById(Long id);
	
	

}
