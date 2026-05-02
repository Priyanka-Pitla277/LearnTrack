package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;

public class StudentRepository {
	private static List<Student> studentList = new ArrayList<>();

	public void addStudent(Student student) {
		studentList.add(student);
	}

	public void removeStudent(int id) {
		for (Student item : studentList) {
			if (item.getId() == id) {
				item.setActive(false);// Return immediately when found
				return;
			}
		}
		throw new EntityNotFoundException("student not found");
	}

	public List<Student> listStudents() {
		return studentList;
	}
	
	public Student searchStudentById(int id) {
		for (Student item : studentList) {
			if (item.getId() == id) {
				return item; // Return immediately when found
			}

		}
		throw new EntityNotFoundException("student not found");
	}
	
	public void updateStudent(Student student) {
		for (Student item : studentList) {
			if (item.getId() == student.getId()) {
				studentList.remove(item);
				studentList.add(student);// Return immediately when found
				return;
			}

		}
		throw new EntityNotFoundException("student not found");

	}

}


