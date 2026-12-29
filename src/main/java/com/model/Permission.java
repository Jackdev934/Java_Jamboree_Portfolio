package com.model;

/** 
 * represents the permission levels availble for user accounts 
 * 
 * enumeration defines the different roles that an Account 
 * can have within the system. These toles determine what accounts a user
 * is allowed to preform, such as creating and approving questions 
 * 
 * Studetn - basic user role with permissions to view and attempt questions,
 * Editor - User with permission to create and amange content
 * Admin - highest role with full system access and administrative control
 */
public enum Permission {
    STUDENT,
    EDITOR,
    ADMIN;
    public String toString() {
        switch (this) {
            case STUDENT:
                return "Student";
            case EDITOR:
                return "Editor";
            case ADMIN:
                return "Admin";
            default:
                return "Unknown";
        }
    }   
}
