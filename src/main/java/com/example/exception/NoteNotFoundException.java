package com.example.exception;

/**
 * Custom checked exception for handling specific errors within the Notes Application,
 * primarily related to file input/output operations.
 */
public class NoteNotFoundException extends RuntimeException {

    /**
     * Constructs a new NoteNotFoundException with the specified detail message.
     * @param message The detail message (which is saved for later retrieval by the getMessage() method).
     */
    public NoteNotFoundException(String message) {
        super(message);
    }
}
