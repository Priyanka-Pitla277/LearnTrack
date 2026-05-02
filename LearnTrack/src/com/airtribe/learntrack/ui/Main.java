package com.airtribe.learntrack.ui;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

/**
 * @author Priyanka
 *
 */
public class Main {
	

	/**
	 *main method entry point
	 */
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		StudentService studentService = new StudentService();
		CourseService courseService = new CourseService();
		EnrollmentService enrollmentService = new EnrollmentService();
		boolean keepRunning = true;

		while (keepRunning) {
			try {
				System.out.println(
						"Select the operation you want to perform :"+MenuOptions.MENU);
				System.out.print("Selection: ");
				int choice = scanner.nextInt();
				// Logic branching based on previous input
				if (choice == 1) {
					manageStudent(scanner, studentService);
				} else if (choice == 2) {
					manageCourse(scanner, courseService);
				} else if (choice == 3) {
					manageEnrollment(scanner, enrollmentService);

				} else if (choice == 4) {
					keepRunning = false;
					System.out.println("exiting the window!!");
					scanner.close();

				} else {
					InputValidator.invalidInput();
				}
			}

			catch (InputMismatchException e) {
				keepRunning = false;
				InputValidator.invalidInput();
			}

		}
		scanner.close();
	}

	
	/**
	 *manage enrollment
	 */
	private static void manageEnrollment(Scanner scanner, EnrollmentService enrollmentService) {
		System.out.println(
				"Select which operation want to perform on enrollments : "+MenuOptions.ENROLLMENT_MENU);
		System.out.print("Selection: ");
		int enrollmentChoice = scanner.nextInt();
		if (enrollmentChoice == 1) {
			System.out.print("Enter course Id: ");
			int courseId = scanner.nextInt();
			System.out.print("Enter student Id: ");
			int studentId = scanner.nextInt();
			Enrollment enrollment = null;
			enrollment = new Enrollment(studentId, courseId);
			enrollmentService.enrollStudent(enrollment);
			System.out.println("enrollment added successfully with id: " + enrollment.getId());
		} else if (enrollmentChoice == 2) {
			List<Enrollment> enrollments = enrollmentService.listEnrollments();
			if (enrollments.isEmpty()) {
				InputValidator.emptyData();
			} else {
				System.out.print(enrollments);
			}
		} else if (enrollmentChoice == 3 || enrollmentChoice == 4) {
			System.out.print("Enter enrollment Id: ");
			int enrollmentId = scanner.nextInt();
			enrollmentService.markEnrollment(enrollmentId, enrollmentChoice == 3 ? EnrollmentStatus.valueOf("COMPLETED")
					: EnrollmentStatus.valueOf("CANCELLED"));
		} else {
			InputValidator.invalidInput();
		}
	}

	/**
	 *manage courses
	 */
	private static void manageCourse(Scanner scanner, CourseService courseService) {
		System.out.println(
				"Select which operation want to perform on courses : "+MenuOptions.COURSE_MENU);
		System.out.print("Selection: ");
		int courseChoice = scanner.nextInt();
		if (courseChoice == 1) {
			System.out.print("Enter course Name: ");
			String courseName = scanner.next();
			System.out.print("Enter description: ");
			String description = scanner.next();
			System.out.print("Enter duration in weeks: ");
			int durationInWeeks = scanner.nextInt();
			Course course = null;
			course = new Course(courseName, description, durationInWeeks);
			courseService.addCourse(course);
			System.out.println("course added successfully with id: " + course.getId());
		} else if (courseChoice == 2) {
			List<Course> courses = courseService.listCourses();
			if (!courses.isEmpty()) {
				System.out.println(courses);
			} else
				InputValidator.emptyData();

		} else if (courseChoice == 3 || courseChoice == 4) {
			System.out.println("Enter courseId: ");
			int courseId = scanner.nextInt();
			courseService.activateOrDeactivateCourse(courseId, courseChoice == 3 ? true : false);
		}
	}

	/**
	 *manage students
	 */
	private static void manageStudent(Scanner scanner, StudentService studentService) {
		// student management
		System.out.println("Select which operation want to perform on student : " + MenuOptions.STUDENT_MENU);
		System.out.print("Selection: ");
		int studentChoice = scanner.nextInt();
		if (studentChoice == 1) {
			System.out.print("Enter first Name: ");
			String firstName = scanner.next();
			System.out.print("Enter Last Name: ");
			String lastName = scanner.next();
			System.out.print("Enter email Id: ");
			String email = scanner.next();
			System.out.print("Enter batch: ");
			int batch = scanner.nextInt();
			Student student = null;
			if (null != email && !email.isEmpty()) {
				student = new Student(email, firstName, lastName, batch);
			} else {
				student = new Student(firstName, lastName, batch);
			}

			studentService.addStudent(student);
			System.out.println("student added successfully with id: " + student.getId());

		}

		else if (studentChoice == 2) {
			System.out.print("Enter id: ");
			int id = scanner.nextInt();
			studentService.searchStudentById(id);
		} else if (studentChoice == 3) {
			System.out.print("Enter id: ");
			int id = scanner.nextInt();
			studentService.removeStudent(id);
		} else if (studentChoice == 4) {
			List<Student> students = studentService.listStudents();
			if (students.isEmpty()) {
				InputValidator.emptyData();
			} else
				System.out.println(students);
		} else {
			InputValidator.invalidInput();
		}
	}
}
