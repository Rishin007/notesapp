package com.example.exception;

public class NoteFileEmptyException extends RuntimeException {
    public NoteFileEmptyException(String message) {
        super(message);
    }
}
