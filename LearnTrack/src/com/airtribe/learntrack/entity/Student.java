package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.util.IdGenerator;

public class Student extends Person {

    private int batch;
    private boolean active;

    public Student(String email, String firstName, String lastName, int batch) {
        super(IdGenerator.getNextStudentId(), email, firstName, lastName);
        this.batch = batch;
    }

    public Student(String firstName, String lastName, int batch) {
        super(IdGenerator.getNextStudentId(), firstName, lastName);
        this.batch = batch;
    }


    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getBatch() {
        return batch;
    }

    public void setBatch(int batch) {
        this.batch = batch;
    }

    public int getId() {
        return super.getId();
    }

    @Override
    public void getDisplayName() {
        System.out.println("this is the display Name of Student:" + super.getFirstName() + super.getId());
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + super.getId() +
                ", firstName=" + super.getFirstName() +
                ", lastName=" + super.getLastName() +
                ", email=" + super.getEmail() +
                ", batch=" + batch +
                '}';
    }
}
