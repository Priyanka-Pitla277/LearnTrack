package com.airtribe.learntrack.service;

import java.util.List;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;

public class CourseService {

	private CourseRepository repo = new CourseRepository();

	public void addCourse(Course course) {
		course.setActive(true);
		repo.addCourse(course);
	}

	public List<Course> listCourses() {
		return repo.listCourses();
	}

	public void activateOrDeactivateCourse(int id, boolean isActive) {
		try {
			repo.activateOrDeactivateCourse(id, isActive);
			System.out.println("course activated/deactivated successfully");
		} catch (EntityNotFoundException e) {
			System.out.println(e.getMessage());
		}
	}
}
