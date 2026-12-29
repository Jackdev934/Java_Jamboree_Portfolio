package com.model;

/**
 * represents the publication status of a question 
 * 
 * this enumeration defines whether a Question is visible to users 
 * or still in a draft or unpublished state. It is used to control access and workflow
 * for questions within the system 
 * 
 * Published - the question is publicaly visible and accessible 
 * Unpublished - the question is not yet visible (draft or pending approval) 
 * 
 * @author jackdev934
 */
public enum Status {
    PUBLISHED,
    UNPUBLISHED
}