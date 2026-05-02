# Project Overview: LearnTrack

**LearnTrack** is a centralized Learning Management System (LMS) designed to streamline the academic journey by
connecting students with educational content while providing administrators with robust oversight capabilities.


---

## 1. Core Objectives

The primary goal of LearnTrack is to digitize and automate the course enrollment lifecycle. It ensures that students can
easily discover and register for learning paths while allowing admins to manage the academic catalog efficiently.

---

## 2. Key User Roles & Functionalities

### **A. Student Module**

Students are the primary consumers of the platform. Their workflow includes:

* **Course Discovery:** Browsing a categorized list of available courses.
* **Self-Enrollment:** Registering for specific modules based on interest or prerequisites.

### **B. Admin Module**

Administrators serve as the system moderators and content managers. Their responsibilities include:

* **Course Management:** Creating, updating, or deactivating course listings (titles, descriptions, and
  durationInWeeks).
* **Enrollment Oversight:** Manually enrolling students with courses.

---

## 3. High-Level System Workflow

1. **Authentication:** Users log in to their respective dashboards.
2. **Course Definition:** Admins populate the system with course data.
3. **Enrollment:**
    * *Student Path:* Student selects a course and select "Enroll."
    * *Admin Path:* Admin assigns a student to a specific training program.
4. **Confirmation:** The system validates the request and confirms the enrollment.

---

## 4. Technical Architecture

To support these features, the project utilizes the following structure:

| Component             | Responsibility                                                 |
|:----------------------|:---------------------------------------------------------------|
| **Student Entity**    | Base class for profile management.                             |
| **Course Entity**     | Stores course details like duration, instructor, and syllabus. |
| **Enrollment Entity** | The "bridge" service that links a Student ID to a Course ID.   |

---

# LearnTrack: Command-Line Interface (CLI) Guide

LearnTrack is a modular console application designed to manage the educational lifecycle. The system is navigated via a
hierarchical menu system, ensuring that administrative tasks are organized and intuitive.

---

## 1. Application Entry Point

When you run `Main.java`, the system initializes and presents the **Main Menu**. This serves as the primary navigation
hub for the software.

**Main Menu Options:**

1. **Student Management:** Manage learner records and profiles.
2. **Course Management:** Control the academic catalog and availability.
3. **Enrollment Management:** Handle the registration of students into courses.
4. **Exit:** Securely close the application.

---

## 2. Module Details & Sub-Menus

### A. Student Management (Option 1)

This module is dedicated to the lifecycle of the learner. Selecting this option opens a sub-menu with the following
actions:

* **Addition:** Register a new student with a unique ID and contact details.
* **Deactivate:** Set a student's status to inactive (restricts new enrollments).
* **SearchByID:** Instantly retrieve details for a specific student record.
* **Fetch All Students:** Display a complete list of all students currently in the system.

### B. Course Management (Option 2)

This module allows administrators to maintain the curriculum.

* **Addition:** Add a new course to the catalog.
* **Fetch:** View all existing courses and their current status.
* **Activate:** Re-open a course for enrollment.
* **Deactivate:** Close a course to prevent further registrations.

### C. Enrollment Management (Option 3)

The Enrollment module is the functional "bridge" that connects Students to Courses.

* **Enroll:** Assign an active student to an open course.
* **View:** Display all current enrollment records.
* **Complete:** Mark an enrollment as finished (student successfully completed the course).
* **Cancel:** Remove or drop a student from a course enrollment.

---

## 3. Workflow Logic Summary

| Menu Option | Domain         | Key Responsibilities                                                     |
|:------------|:---------------|:-------------------------------------------------------------------------|
| **1**       | **Student**    | CRUD operations for student profiles and status management.              |
| **2**       | **Course**     | Managing the catalog, availability, and course metadata.                 |
| **3**       | **Enrollment** | Managing the relationships and transitions between students and courses. |
| **4**       | **Exit**       | Cleaning up resources (Scanner) and terminating the JVM.                 |

---

## 4. Operational Example

To enroll a student, an administrator would follow this path:

1. Select **Option 1** to confirm the student is active and fetch their ID.
2. Select **Option 2** to ensure the desired course is active and fetch the Course ID.
3. Select **Option 3**, then choose **Enroll**, and input both the Student and Course IDs.

## 5. Technical Implementation Notes

* **State Control:** The system uses boolean flags (e.g., `isActive`) to ensure that enrollments only occur between
  active entities.
* **Resource Management:** Choosing the **Exit** option ensures that `scanner.close()` is called, preventing memory
  leaks and ensuring a graceful shutdown.
