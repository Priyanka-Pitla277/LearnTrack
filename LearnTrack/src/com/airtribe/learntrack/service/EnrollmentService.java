package com.airtribe.learntrack.service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.EnrollmentRepository;



public class EnrollmentService {
	
	private EnrollmentRepository repo = new EnrollmentRepository();



	public void enrollStudent(Enrollment enrollment) {
		Date today = new Date(); 
		// 2. Define your desired format
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		// 3. Convert Date to String
		String formattedDate = formatter.format(today);
		enrollment.setStatus(EnrollmentStatus.ACTIVE);
		enrollment.setEnrollmentDate(formattedDate);
		repo.enrollStudent(enrollment);
	}

    public List<Enrollment> listEnrollments() {
        return repo.listEnrollments();
    }

	public void markEnrollment(int enrollmentId, EnrollmentStatus status) {
		try {
			repo.markEnrollment(enrollmentId, status);
			System.out.println("enrollment updated successfully");
		} catch (EntityNotFoundException e) {
			System.out.println(e.getMessage());
		}
	}

}
