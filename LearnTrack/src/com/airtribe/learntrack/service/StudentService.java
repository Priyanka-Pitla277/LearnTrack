package com.airtribe.learntrack.service;

import java.util.List;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;

public class StudentService {

	private StudentRepository repo = new StudentRepository();

	public void addStudent(Student student) {
		student.setActive(true);
		repo.addStudent(student);
	}

	public void removeStudent(int id) {
		try {
			repo.removeStudent(id);
			System.out.print("student deactivated successfully: " + id);
		} catch (EntityNotFoundException e) {
			System.out.println(e.getMessage());
		}
	}

	public List<Student> listStudents() {
		return repo.listStudents();
	}

	public Student searchStudentById(int id) {
		Student student = null;
		try {
			student = repo.searchStudentById(id);
			System.out.println(student);

		} catch (EntityNotFoundException e) {
			System.out.println(e.getMessage());
		}
		return student;

	}
}
