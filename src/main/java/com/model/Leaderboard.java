package com.model;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Represents a leaderbaord that tracks and rans students based on their streaks 
 * 
 * this class manages a collection fo Student objects and maintains 
 * a mapping of each student to thier streak value. It provides functionality 
 * for adding, removing, and sorting students based on their performance
 * 
 * leaderboad can be used to display rankings, compare student progress
 * and encourage engagement through streak tracking
 * 
 * @author Jackdev934
 */
public class Leaderboard {

    // list of students included in the leaderboard 
    private ArrayList<Student> students;
    //mapping of each student to thier streak value (used for ranking)
    private HashMap<Student, Integer> streakRank;
    private static Leaderboard leaderboard;
    /**
     * Contructs new leaderboard with empty student and ranking data 
     * 
     * initliazes both the student list and the streak ranking map
     */
    private Leaderboard() {
        this.students = new ArrayList<>();
        this.streakRank = new HashMap<>();
    }
    public static Leaderboard getInstance() {
        if (leaderboard == null) {
            leaderboard = new Leaderboard();
        }
        return leaderboard;
    }
    public int getRank(Student student) {
        ArrayList<Student> sortedStudents = sort(students);
        for (int i = 0; i < sortedStudents.size(); ++i) {
            if (sortedStudents.get(i).equals(student)) {
                return i + 1; // Rank is index + 1
            }
        }
        return 0; // Return 0 if student is not found
    }
    /**
     * returns lsit of students on the leaderboard 
     * 
     * @return the list of students
     */
    public ArrayList<Student> getStudents() {
        return students;
    }

    /**
     * sets the list of students on leaderboard 
     * 
     * if null is provided, this method replaces it with an empty list 
     * to prevent null references errors
     * 
     * @param students the new list of students
     */
    public void setStudents(ArrayList<Student> students) {
        this.students = (students == null) ? new ArrayList<>() : students;
    }

    /**
     * Returns the streak ranking map.
     * 
     * @return the streak ranking map
     */
    public HashMap<Student, Integer> getStreakRank() {
        return streakRank;
    }

    /**
     * Sets the streak ranking map.
     * 
     * if null is provided, this method replaces it with an empty map 
     * to prevent null references errors
     * 
     * @param streakRank the new streak ranking map
     */
    public void setStreakRank(HashMap<Student, Integer> streakRank) {
        this.streakRank = (streakRank == null) ? new HashMap<>() : streakRank;
    }

    /**
     * Sorts a list of students by their streak values in decending order
     * 
     * students with higher streak values appear earlier in the list 
     * if input list is null, an empty list returns
     * 
     * @param students the list of students to sort
     * @return the sorted list of students (sorted by streak in decending order)
     */
    public ArrayList<Student> sort(ArrayList<Student> students) {
        
        if (students == null) return new ArrayList<>();

        // Sort descending by streak (highest first)
        students.sort((s1, s2) -> Integer.compare(s2.getStreak(), s1.getStreak()));
        
        return students;
    }

    /**
     * Aadds a student to leaderboard 
     * 
     * if student is null, no action is taken. If student 
     * is not already in the list, they are added 
     * the student's streak is also recorded in the ranking map 
     * 
     * @param student the student to add 
     */
    public void addStudent(Student student) {
        if (student == null) return;

        if (!students.contains(student)) {
            students.add(student);
        }

        streakRank.putIfAbsent(student, student.getStreak());
    }

    /**
     * RRemoves a student from the leaderboard 
     * 
     * if the student is null, no action is taken 
     * the student is removed from both the list and the ranking map 
     * 
     * @param student the student to remove
     */
    public void removeStudent(Student student) {
        if (student == null) return;

        students.remove(student);
        streakRank.remove(student);
    }
}