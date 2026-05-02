package com.airtribe.learntrack.exception;

public class EntityNotFoundException extends RuntimeException {

    // 2. Create a constructor that accepts a message
    public EntityNotFoundException(String message) {
        // 3. Pass the message to the parent (Throwable) class
        super(message);
    }
}
