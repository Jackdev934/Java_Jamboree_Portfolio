package com.model;


import org.junit.Test;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertSame;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;


/*

+-----------------------------------------------+--------------------------------------------------------------+
| Test                                          | Reasoning                                                    |
+-----------------------------------------------+--------------------------------------------------------------+
| ContructCreates                               | new leaderboard should start empty                           |
| Add Student to list and map                   | Leaderboard tracks students and streak                       |
| Student w/ nulldoes nothing                   | Checking that null will not break the leaderboard            |
| add student doesn't add duplicate             | same student shoun't appear more than once                                     |
| add student stores correct streak             | leaderboard should store correct streak value                |
| add student again does't overwrite streak     | Check how duplicate adds are ahndled by tracker              |
| removes students deom liast and map           | Fully remove data of account from leaderboard                |
| remove student w/ null does nothing           | null element of student account shouldn't break code         | 
| remove student not present does nothing       | Student not on leaderboard attempt removal should do nothing |
| sort with null returns empty list             | null list should not break sorting                           |
| sort with empty list returns empty list       | empty list should not break sorting                          |
| sort with one student returns same student    | sorting one student should do nothing                        |
| sort orders students by descending streak     | sorting should order students correctly                      |
| sort with equal streaks keeps all students    | students with same streak should all be kept                 |
| sort reorders original list                   | sorting should change order of original list, not copy       |
| set students with null creates empty list     | setting null list should create empty list, not              |
| set students stores provided list             | setting valid list should store that exact list              |
| set streak rank with null creates empty map   | setting null map should create empty map                     |
| leaderboard supports add sort and remove flow | test normal flow of adding, sorting, and removing students   |
+-----------------------------------------------+--------------------------------------------------------------+
*/

/**
 * Testing for Leaderboard Class
 * @author Jackdev934
*/ 
public class LeaderboardTest {

    // Helper method for making students with a chosen streak.
    private Student makeStudent(String username, int streak) {
        Student student = new Student(
            username,
            "password123",
            LocalDate.of(2000, 1, 1),
            username + "@email.com",
            "USC" + username
        );
        student.setStreak(streak);
        return student;
    }

    // Tests that a new leaderboard starts with an empty student list and empty streak map.
    @Test
    public void defaultConstructorCreatesEmptyLeaderboard() {
        Leaderboard leaderboard = new Leaderboard();

        assertNotNull(leaderboard.getStudents());
        assertNotNull(leaderboard.getStreakRank());
        assertEquals(0, leaderboard.getStudents().size());
        assertEquals(0, leaderboard.getStreakRank().size());
    }

    // Tests that adding one student places that student in both the list and the streak map.
    @Test
    public void addStudentAddsStudentToListAndMap() {
        Leaderboard leaderboard = new Leaderboard();
        Student student = makeStudent("jack", 5);

        leaderboard.addStudent(student);

        assertEquals(1, leaderboard.getStudents().size());
        assertTrue(leaderboard.getStudents().contains(student));
        assertEquals(1, leaderboard.getStreakRank().size());
        assertEquals(5, (int) leaderboard.getStreakRank().get(student));
    }

    // Tests that adding null does nothing and does not crash the leaderboard.
    @Test
    public void addStudentWithNullDoesNothing() {
        Leaderboard leaderboard = new Leaderboard();

        leaderboard.addStudent(null);

        assertEquals(0, leaderboard.getStudents().size());
        assertEquals(0, leaderboard.getStreakRank().size());
    }

    // Tests that adding the same student twice does not create duplicates.
    @Test
    public void addStudentDoesNotAddDuplicateStudent() {
        Leaderboard leaderboard = new Leaderboard();
        Student student = makeStudent("jack", 5);

        leaderboard.addStudent(student);
        leaderboard.addStudent(student);

        assertEquals(1, leaderboard.getStudents().size());
        assertEquals(1, leaderboard.getStreakRank().size());
    }

    // Tests that the streak stored in the map matches the student's streak at the time they are added.
    @Test
    public void addStudentStoresCorrectStreakValue() {
        Leaderboard leaderboard = new Leaderboard();
        Student student = makeStudent("jack", 12);

        leaderboard.addStudent(student);

        assertEquals(12, (int) leaderboard.getStreakRank().get(student));
    }

    // Tests that changing a student's streak after they were already added
    // does not automatically update the stored streak map value.
    @Test
    public void addStudentAgainDoesNotOverwriteExistingStoredStreak() {
        Leaderboard leaderboard = new Leaderboard();
        Student student = makeStudent("jack", 4);

        leaderboard.addStudent(student);
        student.setStreak(10);
        leaderboard.addStudent(student);

        assertEquals(4, (int) leaderboard.getStreakRank().get(student));
    }

    // Tests that removing a student removes them from both the list and the streak map.
    @Test
    public void removeStudentRemovesStudentFromListAndMap() {
        Leaderboard leaderboard = new Leaderboard();
        Student student = makeStudent("jack", 5);

        leaderboard.addStudent(student);
        leaderboard.removeStudent(student);

        assertEquals(0, leaderboard.getStudents().size());
        assertEquals(0, leaderboard.getStreakRank().size());
        assertFalse(leaderboard.getStudents().contains(student));
        assertFalse(leaderboard.getStreakRank().containsKey(student));
    }

    // Tests that removing null does nothing and does not affect the leaderboard.
    @Test
    public void removeStudentWithNullDoesNothing() {
        Leaderboard leaderboard = new Leaderboard();
        Student student = makeStudent("jack", 5);

        leaderboard.addStudent(student);
        leaderboard.removeStudent(null);

        assertEquals(1, leaderboard.getStudents().size());
        assertEquals(1, leaderboard.getStreakRank().size());
        assertTrue(leaderboard.getStudents().contains(student));
        assertTrue(leaderboard.getStreakRank().containsKey(student));
    }

    // Tests that trying to remove a student who is not in the leaderboard does not remove anyone else.
    @Test
    public void removeStudentNotPresentDoesNothing() {
        Leaderboard leaderboard = new Leaderboard();
        Student student1 = makeStudent("jack", 5);
        Student student2 = makeStudent("sally", 8);

        leaderboard.addStudent(student1);
        leaderboard.removeStudent(student2);

        assertEquals(1, leaderboard.getStudents().size());
        assertTrue(leaderboard.getStudents().contains(student1));
        assertFalse(leaderboard.getStudents().contains(student2));
    }

    // Tests that sorting a null list returns an empty list instead of crashing.
    @Test
    public void sortWithNullReturnsEmptyList() {
        Leaderboard leaderboard = new Leaderboard();

        ArrayList<Student> sorted = leaderboard.sort(null);

        assertNotNull(sorted);
        assertEquals(0, sorted.size());
    }

    // Tests that sorting an empty list returns an empty list.
    @Test
    public void sortWithEmptyListReturnsEmptyList() {
        Leaderboard leaderboard = new Leaderboard();
        ArrayList<Student> students = new ArrayList<Student>();

        ArrayList<Student> sorted = leaderboard.sort(students);

        assertNotNull(sorted);
        assertEquals(0, sorted.size());
    }

    // Tests that sorting one student leaves that student in place.
    @Test
    public void sortWithOneStudentReturnsSameStudent() {
        Leaderboard leaderboard = new Leaderboard();
        ArrayList<Student> students = new ArrayList<Student>();
        Student student = makeStudent("jack", 7);
        students.add(student);

        ArrayList<Student> sorted = leaderboard.sort(students);

        assertEquals(1, sorted.size());
        assertEquals(student, sorted.get(0));
    }

    // Tests that sorting multiple students orders them from highest streak to lowest streak.
    @Test
    public void sortOrdersStudentsByDescendingStreak() {
        Leaderboard leaderboard = new Leaderboard();
        ArrayList<Student> students = new ArrayList<Student>();

        Student s1 = makeStudent("jack", 3);
        Student s2 = makeStudent("sally", 10);
        Student s3 = makeStudent("mike", 6);

        students.add(s1);
        students.add(s2);
        students.add(s3);

        ArrayList<Student> sorted = leaderboard.sort(students);

        assertEquals(s2, sorted.get(0));
        assertEquals(s3, sorted.get(1));
        assertEquals(s1, sorted.get(2));
    }

    // Tests that sorting students with equal streaks keeps all students in the list.
    @Test
    public void sortWithEqualStreaksKeepsAllStudents() {
        Leaderboard leaderboard = new Leaderboard();
        ArrayList<Student> students = new ArrayList<Student>();

        Student s1 = makeStudent("jack", 5);
        Student s2 = makeStudent("sally", 5);
        Student s3 = makeStudent("mike", 5);

        students.add(s1);
        students.add(s2);
        students.add(s3);

        ArrayList<Student> sorted = leaderboard.sort(students);

        assertEquals(3, sorted.size());
        assertTrue(sorted.contains(s1));
        assertTrue(sorted.contains(s2));
        assertTrue(sorted.contains(s3));
    }

    // Tests that sorting changes the original list rather than creating a separate reordered copy.
    @Test
    public void sortReordersOriginalList() {
        Leaderboard leaderboard = new Leaderboard();
        ArrayList<Student> students = new ArrayList<Student>();

        Student s1 = makeStudent("jack", 1);
        Student s2 = makeStudent("sally", 8);
        Student s3 = makeStudent("mike", 4);

        students.add(s1);
        students.add(s2);
        students.add(s3);

        leaderboard.sort(students);

        assertEquals(s2, students.get(0));
        assertEquals(s3, students.get(1));
        assertEquals(s1, students.get(2));
    }

    // Tests that setting a null student list changes it to an empty list instead of leaving it null.
    @Test
    public void setStudentsWithNullCreatesEmptyList() {
        Leaderboard leaderboard = new Leaderboard();

        leaderboard.setStudents(null);

        assertNotNull(leaderboard.getStudents());
        assertEquals(0, leaderboard.getStudents().size());
    }

    // Tests that setting a valid student list stores that exact list.
    @Test
    public void setStudentsStoresProvidedList() {
        Leaderboard leaderboard = new Leaderboard();
        ArrayList<Student> students = new ArrayList<Student>();

        Student s1 = makeStudent("jack", 5);
        Student s2 = makeStudent("sally", 10);

        students.add(s1);
        students.add(s2);

        leaderboard.setStudents(students);

        assertSame(students, leaderboard.getStudents());
        assertEquals(2, leaderboard.getStudents().size());
    }

    // Tests that setting a null streak map changes it to an empty map instead of leaving it null.
    @Test
    public void setStreakRankWithNullCreatesEmptyMap() {
        Leaderboard leaderboard = new Leaderboard();

        leaderboard.setStreakRank(null);

        assertNotNull(leaderboard.getStreakRank());
        assertEquals(0, leaderboard.getStreakRank().size());
    }

    // Tests that setting a valid streak map stores that exact map.
    @Test
    public void setStreakRankStoresProvidedMap() {
        Leaderboard leaderboard = new Leaderboard();
        HashMap<Student, Integer> map = new HashMap<Student, Integer>();

        Student s1 = makeStudent("jack", 5);
        Student s2 = makeStudent("sally", 10);

        map.put(s1, 5);
        map.put(s2, 10);

        leaderboard.setStreakRank(map);

        assertSame(map, leaderboard.getStreakRank());
        assertEquals(2, leaderboard.getStreakRank().size());
        assertEquals(5, (int) leaderboard.getStreakRank().get(s1));
        assertEquals(10, (int) leaderboard.getStreakRank().get(s2));
    }

    // Tests the normal full flow of adding students, sorting them, and removing one.
    @Test
    public void leaderboardSupportsAddSortAndRemoveFlow() {
        Leaderboard leaderboard = new Leaderboard();
        Student s1 = makeStudent("jack", 3);
        Student s2 = makeStudent("sally", 9);
        Student s3 = makeStudent("mike", 6);

        leaderboard.addStudent(s1);
        leaderboard.addStudent(s2);
        leaderboard.addStudent(s3);

        ArrayList<Student> sorted = leaderboard.sort(leaderboard.getStudents());

        assertEquals(s2, sorted.get(0));
        assertEquals(s3, sorted.get(1));
        assertEquals(s1, sorted.get(2));

        leaderboard.removeStudent(s3);

        assertEquals(2, leaderboard.getStudents().size());
        assertFalse(leaderboard.getStudents().contains(s3));
        assertFalse(leaderboard.getStreakRank().containsKey(s3));
    }
}