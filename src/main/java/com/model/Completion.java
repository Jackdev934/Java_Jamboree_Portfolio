package com.model;

/**
 * represents the completion status of a question or task 
 * 
 * enumeration is sued to track the status a user's progress
 * on a question
 * 
 * Not_Started - the question has not been started 
 * In_Progress - question is currently being worked on 
 * Complete - the question had been gully completed
 */
public enum Completion {
    IN_PROGRESS,
    NOT_STARTED,
    COMPLETE;
    public String toString() {
        switch (this) {
            case IN_PROGRESS:
                return "In Progress";
            case NOT_STARTED:
                return "Not Started";
            case COMPLETE:
                return "Completed";
            default:
                return "Unknown";
        }
    }
}
