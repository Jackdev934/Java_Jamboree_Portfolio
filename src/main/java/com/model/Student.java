package com.model;

import java.time.LocalDate;
import java.util.UUID;
/**
 * Represents a student user account.
 * 
 * A student is specialized type of account that includes 
 * additional academic and activly-related information such as major
 * graduation year and streak. 
 * 
 * the strak represents consecutive days of activly and is updated whenever
 * the student logs in. 
 * 
 * @author Jackdev934
 */
public class Student extends Account {

    private String major;
    private int graduationYear;
    private int streak;
    /**
     * Contructs a new student account with default values
     * 
     * the major initlialzes to null, graduation 0, and 
     * streak to 0 
     * 
     * @param username the student's username
     * @param password the student's password
     * @param dob the student's date of birth
     * @param email the student's email address
     * @param USCid the student's USC ID number
     */

    public Student(String username, String password, LocalDate dob, String email, String USCid) {
        super(username, password, dob, email, USCid);
        this.major = null;
        this.graduationYear = 0;
        this.streak = 0;
    }

    /**
     * constuctor is used when loading data from peristent stoarge 
     * It restores the student's unique ID, last login date, permission level, 
     * and additional student-specific fields
     * 
     * @param username the student's username
     * @param password the student's password
     * @param dob the student's date of birth
     * @param email the student's email address
     * @param USCid the student's USC ID number
     * @param id the student's unique ID
     * @param lastLoggedIn the student's last login date
     * @param accountTag the student's permission level (should be STUDENT)
     * @param major the student's major field of study
     * @param graduationYear the student's expected graduation year
     * @param streak the student's current activity streak
     */
    public Student(String username, String password, LocalDate dob, String email, String USCid,
                   UUID id, LocalDate lastLoggedIn, Permission accountTag, String major, int graduationYear, int streak) {

        super(username, password, dob, email, USCid, id, lastLoggedIn, accountTag);

        this.major = major;
        this.graduationYear = graduationYear;
        this.streak = streak;
    }

    /**
     * Returns the student's major.
     * 
     * @return the student's major
     */
    public String getMajor() {
        return major;
    }

    /**
     * Returns the student's graduation year.
     * 
     * @return the student's graduation year
     */
    public int getGraduationYear() {
        return graduationYear;
    }

    /**
     * Returns the student's current streak.
     * 
     * @return the student's streak
     */
    public int getStreak() {
        return streak;
    }

    /**
     * Sets the student's major.
     * 
     * @param major the new major for the student
     */
    public void setMajor(String major) {
        this.major = major;
    }

    /**
     * Sets the student's graduation year.
     * 
     * @param graduationYear the new graduation year for the student
     */
    public void setGraduationYear(int graduationYear) {
        this.graduationYear = graduationYear;
    }

    /**
     * Sets the student's streak.
     * 
     * @param streak the new streak value for the student
     */
    public void setStreak(int streak) {
        this.streak = streak;
    }

    /**
     * Requests promotion to Editor,
     * 
     * @return true if the request is successful, false otherwise
     */
    public boolean requestEditor() {
        return true;
    }
    /**
     * updates the student's activly streak based on login date 
     * 
     * If teh student logged in on the previous day, the streak is incremented 
     * if the student already logged in today, no change occurs. 
     * Otherwise, streak is reset 
     * 
     * @param currentDate the date of the current login
     */
    @Override
    public void updateStreak(LocalDate currentDate) {
        // Checks if previous day is the same as lastLoggedIn
        if (lastLoggedIn == null) streak = 1;
        else if (lastLoggedIn.equals(currentDate)) return;
        else if (currentDate.minusDays(1).equals(lastLoggedIn)) ++streak;
        else streak = 1;
        lastLoggedIn = currentDate;
    }
}