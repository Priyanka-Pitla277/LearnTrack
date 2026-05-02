package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;

public class CourseRepository {
	private static List<Course> courseList = new ArrayList<>();

    public void addCourse(Course course) {
        courseList.add(course);
    }

    public List<Course> listCourses() {
        return courseList;
    }

	public void activateOrDeactivateCourse(int id, boolean isActive) {
		for (Course course : courseList) {
			if (course.getId() == id) {
				course.setActive(isActive);
				return;
			}

		}
		throw new EntityNotFoundException(AppConstants.COURSE_NOT_FOUND);

	}
}
