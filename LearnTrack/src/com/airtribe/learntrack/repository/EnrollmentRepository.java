package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;

public class EnrollmentRepository {
    private static List<Enrollment> enrollmentList = new ArrayList<>();

	public void enrollStudent(Enrollment enrollment) {
		enrollmentList.add(enrollment);
	}

    public List<Enrollment> listEnrollments() {
        return enrollmentList;
    }

    public void markEnrollment(int enrollmentId, EnrollmentStatus status) {
        for (Enrollment item : enrollmentList) {
            if (item.getId() == enrollmentId) {
                item.setStatus(status);
                return;
            }
        }
		throw new EntityNotFoundException("Enrollment not found");

    }
}
