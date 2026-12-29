package com.model;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import java.util.UUID;
import org.junit.BeforeClass;
import org.junit.Test;
/**
 * Test class for Student
 * @author Vinkee
 */
public class StudentTest {
    private static Student student;
    @Test
    public void updateStreakTestNullDate() {
        student = new Student("John Doe", "", LocalDate.of(2024, 1, 1), "","");
        student.updateStreak((LocalDate)null);
        assertEquals(0, student.getStreak());
    }
    @Test
    public void updateStreakTestConsecutiveDay() {
        student = new Student("John Doe", "", LocalDate.of(2024, 1, 1), "","");
        student.setLastLoggedIn(LocalDate.of(2026, 3,28));
        student.updateStreak(LocalDate.now());
        assertEquals(1, student.getStreak());
    }
    @Test
    public void updateStreakTestSameDay() {
        student = new Student("John Doe", "", LocalDate.of(2024, 1, 1), "","");
        student.setLastLoggedIn(LocalDate.of(2026, 3,29));
        student.updateStreak(LocalDate.now());
        assertEquals(0, student.getStreak());
    }
    @Test
    public void updateStreakTestLateDay() {
        student = new Student("John Doe", "", LocalDate.of(2024, 1, 1), "","");
        student.setLastLoggedIn(LocalDate.of(2026, 3,27));
        student.updateStreak(LocalDate.now());
        assertEquals(0, student.getStreak());
    }
}