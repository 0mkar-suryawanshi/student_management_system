package com.student.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.student.entity.Student;
import com.student.repsitory.StudentRepository;
import com.student.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{
	
	private StudentRepository studentRepository;
	
	public StudentServiceImpl(StudentRepository studentRepository) {
		super();
		this.studentRepository = studentRepository;
	}
	@Override
	public List<Student> getAllStudents() {
		return studentRepository.findAll();
	}
	@Override
	public Student saveStudent(Student student) {
		
		return studentRepository.save(student);
	}
	
	public Student getStudentById(Long id) {
	    return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
	}

	public void updateStudent(Student student) {
	    studentRepository.save(student);
	}

	public void deleteStudentById(Long id) {
	    studentRepository.deleteById(id);
	}


}
