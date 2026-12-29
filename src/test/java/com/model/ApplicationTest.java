package com.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * The Application testing class
 * @author Alec Williams
 */
public class ApplicationTest {

    /**
     * Test for creating an account
     */
    @Test
    public void testCreateAccount() {
        Application app = new Application();
        String username = "user" + System.nanoTime();

        boolean created = app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345678");

        assertTrue(created);
        assertNotNull(app.getCurrentUser());
        assertTrue(app.isLoggedIn());
    }

    /**
     * Test for login with invalid credentials
     */
    @Test
    public void testLoginInvalid() {
        Application app = new Application();
        boolean loggedIn = app.login("notARealUser", "wrongPassword");
        assertFalse(loggedIn);
        assertFalse(app.isLoggedIn());
    }

    /**
     * Test for creating a question while logged out
     */
    @Test
    public void testCreateQuestionNotLoggedIn() {
        Application app = new Application();

        boolean created = app.createQuestion(
            "Division",
            "What is 10/2?",
            "15 seconds",
            new ArrayList<String>(Arrays.asList("hint 1")),
            new ArrayList<Solution>(Arrays.asList(new Solution("5", "10/2")))
        );

        assertFalse(created);
    }

    /**
     * Test for creating a question while logged in as a non-editor
     */
    @Test
    public void testCreateQuestionLoggedInNonEditor() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345679");

        boolean created = app.createQuestion(
            "Division",
            "What is 10/2?",
            "15 seconds",
            new ArrayList<String>(Arrays.asList("hint 1")),
            new ArrayList<Solution>(Arrays.asList(new Solution("5", "10/2")))
        );

        assertFalse(created);
        assertNull(app.getCurrentQuestion());
    }
    /**
     * Test for opening a question
     */
    @Test
    public void testOpenQuestion() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345680");

        Editor editor = new Editor("editor1", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334321");
        Question question = new Question(
            "Addition",
            "What is 2+2?",
            "15 seconds",
            new ArrayList<String>(Arrays.asList("hint 1")),
            new ArrayList<Solution>(Arrays.asList(new Solution("4", "2+2"))),
            editor
        );

        app.openQuestion(question);
        assertEquals(question, app.getCurrentQuestion());
    }

    /**
     * Test for closing a question
     */
    @Test
    public void testCloseQuestion() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345681");

        Editor editor = new Editor("editor2", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334322");
        Question question = new Question(
            "Subtraction",
            "What is 5-3?",
            "15 seconds",
            new ArrayList<String>(Arrays.asList("hint 1")),
            new ArrayList<Solution>(Arrays.asList(new Solution("2", "5-3"))),
            editor
        );

        app.openQuestion(question);
        app.closeQuestion();

        assertNull(app.getCurrentQuestion());
    }

    /**
     * Test for adding a question to bookmarked
     */
    @Test
    public void testAddToBookmarked() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345682");

        Editor editor = new Editor("editor3", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334323");
        Question question = new Question(
            "Multiplication",
            "What is 3x3?",
            "15 seconds",
            new ArrayList<String>(Arrays.asList("hint 1")),
            new ArrayList<Solution>(Arrays.asList(new Solution("9", "3x3"))),
            editor
        );

        app.addToBookmarked(question);
        assertTrue(app.getCurrentUser().getBookmarked().contains(question));
    }

    /**
     * Test for adding a comment to a solution
     */
    @Test
    public void testAddCommentToSolution() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345683");

        Solution solution = new Solution("Answer", "It is 4.");
        app.addComment(solution, "Helpful solution.");

        assertEquals(1, solution.getComments().size());
        assertEquals("Helpful solution.", solution.getComments().get(0).getContent());
    }

    /**
     * Test for logout with no user logged in
     */
    @Test
    public void testLogoutNoUser() {
        Application app = new Application();
        assertFalse(app.logout());
    }

    /**
     * Test for logout after login
     */
    @Test
    public void testLogoutLoggedIn() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345684");

        boolean loggedOut = app.logout();

        assertTrue(loggedOut);
        assertFalse(app.isLoggedIn());
        assertNull(app.getCurrentUser());
    }

    /**
     * Test for finding questions with null type
     */
    @Test
    public void testFindQuestionNullType() {
        Application app = new Application();
        assertTrue(app.findQuestion((QuestionType) null).isEmpty());
    }

    /**
     * Test for finding questions with blank string
     */
    @Test
    public void testFindQuestionBlankString() {
        Application app = new Application();
        assertTrue(app.findQuestion("").isEmpty());
    }

    /**
     * Test for adding a bookmarked question while logged out
     */
    @Test
    public void testAddToBookmarkedLoggedOut() {
        Application app = new Application();
        Editor editor = new Editor("editor4", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334324");
        Question question = new Question(
            "Graphs",
            "What is DFS?",
            "15 seconds",
            new ArrayList<String>(Arrays.asList("hint 1")),
            new ArrayList<Solution>(Arrays.asList(new Solution("DFS", "Depth first search"))),
            editor
        );

        app.addToBookmarked(question);
        assertFalse(app.isLoggedIn());
    }

    /**
     * Test for removing a bookmarked question
     */
    @Test
    public void testRemoveFromBookmarked() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345685");

        Editor editor = new Editor("editor5", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334325");
        Question question = new Question(
            "Stacks",
            "What is LIFO?",
            "15 seconds",
            new ArrayList<String>(Arrays.asList("hint 1")),
            new ArrayList<Solution>(Arrays.asList(new Solution("Stack", "Last in first out"))),
            editor
        );

        app.addToBookmarked(question);
        app.removeFromBookmarked(question);

        assertFalse(app.getCurrentUser().getBookmarked().contains(question));
    }

    /**
     * Test for finding questions with a null string
     */
    @Test
    public void testFindQuestionNullString() {
        Application app = new Application();
        assertTrue(app.findQuestion((String) null).isEmpty());
    }

    /**
     * Test for submitting a null question
     */
    @Test
    public void testSubmitNullQuestion() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345686");

        app.submitQuestion(null);
        assertTrue(app.isLoggedIn());
    }

    /**
     * Test for removing a comment while logged out
     */
    @Test
    public void testRemoveCommentLoggedOut() {
        Application app = new Application();
        Editor editor = new Editor("editor6", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334326");
        Question question = new Question(
            "Queues",
            "What is FIFO?",
            "15 seconds",
            new ArrayList<String>(Arrays.asList("hint 1")),
            new ArrayList<Solution>(Arrays.asList(new Solution("Queue", "First in first out"))),
            editor
        );

        Comment comment = new Comment(editor, "Comment");
        app.removeComment(question, comment);
        assertFalse(app.isLoggedIn());
    }

    /**
     * Test for opening a question while logged out
     */
    @Test
    public void testOpenQuestionLoggedOut() {
        Application app = new Application();
        Editor editor = new Editor("editor7", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334327");

        Question question = new Question(
            "Stacks",
            "Explain LIFO",
            "15 seconds",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("Stack", "Last in first out"))),
            editor
        );

        app.openQuestion(question);
    }

    /**
     * Test for closing a question when none is open
     */
    @Test
    public void testCloseQuestionWhenNoneOpen() {
        Application app = new Application();
        app.closeQuestion();
    }

    /**
     * Test for adding a comment to a question with null content
     */
    @Test
    public void testAddCommentToQuestionNullContent() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345690");

        Editor editor = new Editor("editor8", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334328");
        Question question = new Question(
            "Lists",
            "Explain linked list",
            "15 seconds",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("List", "Nodes connected by pointers"))),
            editor
        );

        app.addComment(question, null);
    }

    /**
     * Test for adding a comment to a solution with null content
     */
    @Test
    public void testAddCommentToSolutionNullContent() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345691");

        Solution solution = new Solution("Answer", "Description");
        app.addComment(solution, null);
    }

        /**
     * Test for removing a bookmarked question while logged out
     */
    @Test
    public void testRemoveFromBookmarkedLoggedOut() {
        Application app = new Application();
        Editor editor = new Editor("editor9", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334330");
        Question question = new Question(
            "Arrays",
            "What is an array?",
            "15 seconds",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("Array", "Indexed collection"))),
            editor
        );

        app.removeFromBookmarked(question);
        assertFalse(app.isLoggedIn());
    }

    /**
     * Test for adding a question to completed
     */
    @Test
    public void testAddToCompleted() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345692");

        Editor editor = new Editor("editor10", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334331");
        Question question = new Question(
            "Recursion",
            "What is recursion?",
            "15 seconds",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("Recursion", "A function calling itself"))),
            editor
        );

        app.addToCompleted(question);
        assertTrue(app.getCurrentUser().getCompletedQuestion().contains(question));
    }

    /**
     * Test for removing a question from completed
     */
    @Test
    public void testRemoveFromCompleted() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345693");

        Editor editor = new Editor("editor11", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334332");
        Question question = new Question(
            "Sorting",
            "What is merge sort?",
            "15 seconds",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("Merge Sort", "Divide and conquer"))),
            editor
        );

        app.addToCompleted(question);
        app.removeFromCompleted(question);
        assertFalse(app.getCurrentUser().getCompletedQuestion().contains(question));
    }

    /**
     * Test for adding a question to in progress
     */
    @Test
    public void testAddToInProgress() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345694");

        Editor editor = new Editor("editor12", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334333");
        Question question = new Question(
            "Trees",
            "What is a BST?",
            "15 seconds",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("BST", "Binary search tree"))),
            editor
        );

        app.addToInProgress(question);
        assertTrue(app.getCurrentUser().getInProgressQuestion().contains(question));
    }

    /**
     * Test for removing a question from in progress
     */
    @Test
    public void testRemoveFromInProgress() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345695");

        Editor editor = new Editor("editor13", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334334");
        Question question = new Question(
            "Graphs",
            "What is a graph?",
            "15 seconds",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("Graph", "Vertices and edges"))),
            editor
        );

        app.addToInProgress(question);
        app.removeFromInProgress(question);
        assertFalse(app.getCurrentUser().getInProgressQuestion().contains(question));
    }

    /**
     * Test for replying to a null comment
     */
    @Test
    public void testReplyToNullComment() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345696");

        app.replyToComment(null, "Reply");
        assertTrue(app.isLoggedIn());
    }

    /**
     * Test for submitting a question while logged out
     */
    @Test
    public void testSubmitQuestionLoggedOut() {
        Application app = new Application();
        Editor editor = new Editor("editor14", "editor123", java.time.LocalDate.now(), "editor@gmail.com", "V43334335");
        Question question = new Question(
            "Pointers",
            "What is a pointer?",
            "15 seconds",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("Pointer", "Stores an address"))),
            editor
        );

        app.submitQuestion(question);
        assertFalse(app.isLoggedIn());
    }

    /**
     * Test for approving a null question
     */
    @Test
    public void testApproveQuestionNull() {
        Application app = new Application();
        String username = "user" + System.nanoTime();
        app.createAccount(username, "password123", "test@gmail.com", "22-03-2006", "V12345697");

        assertFalse(app.approveQuestion(null));
    }

    /**
     * Test for requesting editor privileges
     */
    @Test
    public void testRequestEditor() {
        Application app = new Application();
        assertTrue(app.requestEditor());
    }

}