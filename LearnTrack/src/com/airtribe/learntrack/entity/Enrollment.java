package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.Date;

public class Enrollment {
  

	private int id;
    private int studentId;
    private int courseId;
    private String enrollmentDate;
    private EnrollmentStatus status;

//    public Enrollment(int courseId, String enrollmentDate, int id, EnrollmentStatus status, int studentId) {
//        this.courseId = courseId;
//        this.enrollmentDate = enrollmentDate;
//        this.id = IdGenerator.getNextEnrollmentId();
//        this.status = status;
//        this.studentId = studentId;
//    }
//    
//    

    public Enrollment(int studentId, int courseId, String enrollmentDate, EnrollmentStatus status) {
        this.id = IdGenerator.getNextEnrollmentId();
		this.studentId = studentId;
		this.courseId = courseId;
		this.enrollmentDate = enrollmentDate;
		this.status = status;
	}
    
    
    public Enrollment(int studentId, int courseId) {
        this.id = IdGenerator.getNextEnrollmentId();
  		this.studentId = studentId;
  		this.courseId = courseId;
  	}


	public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(String enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }


	@Override
	public String toString() {
		return "Enrollment [id=" + id + ", studentId=" + studentId + ", courseId=" + courseId + ", enrollmentDate="
				+ enrollmentDate + ", status=" + status + "]";
	}
    
    
}
