package com.airtribe.learntrack.enums;

public enum EnrollmentStatus {
    ACTIVE, COMPLETED, CANCELLED;

    @Override
    public String toString() {
        return name().toLowerCase().replace("_", " ");
    }
}
