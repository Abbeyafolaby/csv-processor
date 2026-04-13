package com.csvprocessor.exception;

public class InvalidRecordException extends CsvParseException {
    private final int lineNumber;
    private final String originalMessage;

    public InvalidRecordException(String message) {
        this(message, 0);
    }

    public InvalidRecordException(String message, int lineNumber) {
        super(message);
        this.lineNumber = lineNumber;
        this.originalMessage = message;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    @Override
    public String getMessage() {
        if (lineNumber > 0) {
            return "[Line " + lineNumber + "] " + originalMessage;
        }
        return originalMessage;
    }
}