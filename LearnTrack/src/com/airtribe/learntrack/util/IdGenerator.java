package com.airtribe.learntrack.util;

/**
 * @author Priyanka Pitla
 */
public class IdGenerator {
    private static int studentIdCounter = 1;
    private static int courseIdCounter = 100;
    private static int enrollmentIdCounter = 1000;


    public static int getNextStudentId() {
        return studentIdCounter++;
    }

    public static int getNextCourseId() {
        return courseIdCounter++;
    }

    public static int getNextEnrollmentId() {
        return enrollmentIdCounter++;
    }


}
