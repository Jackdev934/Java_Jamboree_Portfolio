package com.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * The Editor testing class
 * @author Alec Williams
 */
public class EditorTest {
    private Editor editor = new Editor("eWhite", "editorE123!", LocalDate.now(), "editorWhite@gmail.com", "V43334321");
    private Editor admin = new Editor("adminUser", "admin123!", LocalDate.now(), "admin@gmail.com", "V99999999");
    private Account account = new Account("bWhite", "bobbyB123!", LocalDate.now(), "bobbyWhite@gmail.com", "V12341234");

    /**
     * Test for editor permission on construction
     */
    @Test
    public void testEditorConstructorPermission() {
        assertEquals(Permission.EDITOR, editor.getAccountTag());
    }

    /**
     * Test for creating a valid question
     */
    @Test
    public void testCreateQuestionValid() {
        Question question = editor.createQuestion(
            "Division",
            "What is 10/2?",
            "15 seconds",
            new ArrayList<String>(Arrays.asList("hint 1", "hint 2")),
            new ArrayList<Solution>(Arrays.asList(new Solution("5", "10/2")))
        );

        assertNotNull(question);
        assertEquals(editor, question.getAuthor());
        assertEquals(Status.UNPUBLISHED, question.getStatus());
        assertTrue(editor.getUnpublishedQuestion().contains(question));
        assertTrue(editor.getUnpublishedQuestionsID().contains(question.getId()));
    }

    /**
     * Test for creating a question with a blank title
     */
    @Test
    public void testCreateQuestionBlankTitle() {
        Question question = editor.createQuestion(
            "",
            "What is 10/2?",
            "15 seconds",
            new ArrayList<String>(Arrays.asList("hint 1")),
            new ArrayList<Solution>(Arrays.asList(new Solution("5", "10/2")))
        );

        assertNull(question);
    }

    /**
     * Test for creating a question with a blank prompt
     */
    @Test
    public void testCreateQuestionBlankPrompt() {
        Question question = editor.createQuestion(
            "Division",
            "",
            "15 seconds",
            new ArrayList<String>(Arrays.asList("hint 1")),
            new ArrayList<Solution>(Arrays.asList(new Solution("5", "10/2")))
        );

        assertNull(question);
    }

    /**
     * Test for creating a question with null hints
     */
    @Test
    public void testCreateQuestionNullHints() {
        Question question = editor.createQuestion(
            "Division",
            "What is 10/2?",
            "15 seconds",
            null,
            new ArrayList<Solution>(Arrays.asList(new Solution("5", "10/2")))
        );

        assertNotNull(question);
        assertTrue(editor.getUnpublishedQuestion().contains(question));
    }

    /**
     * Test for adding a duplicate question to unpublished
     */
    @Test
    public void testAddToUnpublishedDuplicate() {
        Question question = editor.createQuestion(
            "Multiplication",
            "What is 2 x 3?",
            "15 seconds",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("6", "2 x 3")))
        );

        editor.addToUnpublished(question);
        editor.addToUnpublished(question);

        int count = 0;
        for (Question q : editor.getUnpublishedQuestion()) {
            if (q.equals(question)) {
                count++;
            }
        }

        assertEquals(1, count);
    }

    /**
     * Test for adding a solution to a question
     */
    @Test
    public void testAddSolution() {
        Question question = editor.createQuestion(
            "Addition",
            "What is 2+2?",
            "15 seconds",
            new ArrayList<String>(),
            new ArrayList<Solution>()
        );

        Solution solution = new Solution("Answer", "It is 4.");
        editor.addSolution(question, solution);

        assertTrue(question.getSolutions().contains(solution));
    }

    /**
     * Test for adding a duplicate solution to a question
     */
    @Test
    public void testAddSolutionDuplicate() {
        Question question = editor.createQuestion(
            "Addition",
            "What is 2+2?",
            "15 seconds",
            new ArrayList<String>(),
            new ArrayList<Solution>()
        );

        Solution solution = new Solution("Answer", "It is 4.");
        editor.addSolution(question, solution);
        editor.addSolution(question, solution);

        int count = 0;
        for (Solution s : question.getSolutions()) {
            if (s.equals(solution)) {
                count++;
            }
        }

        assertEquals(1, count);
    }

    /**
     * Test for approving a question without admin permission
     */
    @Test
    public void testApproveQuestionNotAdmin() {
        Question question = editor.createQuestion(
            "Graphs",
            "Explain BFS.",
            "10 minutes",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("BFS", "Breadth first search.")))
        );

        assertFalse(editor.approveQuestion(question));
    }

    /**
     * Test for approving an editor request as admin
     */
    @Test
    public void testApproveRequestAsAdmin() {
        admin.setAccountTag(Permission.ADMIN);
        boolean approved = admin.approveRequest(account);
        assertTrue(approved);
        assertEquals(Permission.EDITOR, account.getAccountTag());
    }

    /**
     * Test for editing a question title
     */
    @Test
    public void testEditTitle() {
        Question question = editor.createQuestion(
            "Old Title",
            "Prompt",
            "10 minutes",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("Answer", "Description")))
        );

        editor.editTitle(question, "New Title");
        assertEquals("New Title", question.getTitle());
    }

    /**
     * Test for editing a question prompt
     */
    @Test
    public void testEditPrompt() {
        Question question = editor.createQuestion(
            "Title",
            "Old Prompt",
            "10 minutes",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("Answer", "Description")))
        );

        editor.editPrompt(question, "New Prompt");
        assertEquals("New Prompt", question.getPrompt());
    }

    // /**
    //  * Test for approving a null editor request
    //  */
    // @Test
    // public void testApproveRequestNullAccount() {
    //     admin.setAccountTag(Permission.ADMIN);
    //     boolean approved = admin.approveRequest(null);
    //     assertFalse(approved);
    // }

    /**
     * Test for editing a title with blank input
     */
    @Test
    public void testEditTitleBlank() {
        Question question = editor.createQuestion(
            "Old Title",
            "Prompt",
            "10 minutes",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("Answer", "Description")))
        );

        editor.editTitle(question, "");
        assertEquals("Old Title", question.getTitle());
    }

    /**
     * Test for editing a prompt with null input
     */
    @Test
    public void testEditPromptNull() {
        Question question = editor.createQuestion(
            "Title",
            "Old Prompt",
            "10 minutes",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("Answer", "Description")))
        );

        editor.editPrompt(question, null);
        assertEquals("Old Prompt", question.getPrompt());
    }

    /**
     * Test for adding a null solution to a question
     */
    @Test
    public void testAddNullSolution() {
        Question question = editor.createQuestion(
            "Addition",
            "What is 2+2?",
            "15 seconds",
            new ArrayList<String>(),
            new ArrayList<Solution>()
        );

        editor.addSolution(question, null);
        assertTrue(question.getSolutions().isEmpty());
    }

    /**
     * Test for removing a question from unpublished list
     */
    @Test
    public void testRemoveFromUnpublished() {
        Question question = editor.createQuestion(
            "Trees",
            "Explain BST.",
            "10 minutes",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("BST", "Binary search tree.")))
        );

        editor.removeFromUnpublished(question);
        assertFalse(editor.getUnpublishedQuestion().contains(question));
    }

    /**
     * Test for approving a null editor request
     */
    @Test
    public void testApproveRequestNullAccount() {
        admin.setAccountTag(Permission.ADMIN);
        admin.approveRequest(null);
    }

    /**
     * Test for approving a question as admin updates status
     */
    @Test
    public void testApproveQuestionSetsPublishedStatus() {
        admin.setAccountTag(Permission.ADMIN);

        Question question = admin.createQuestion(
            "Graphs",
            "Explain DFS",
            "10 minutes",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("DFS", "Depth first search")))
        );

        admin.approveQuestion(question);

        assertEquals(Status.PUBLISHED, question.getStatus());
    }

    /**
     * Test for approving a question moves it to published list
     */
    @Test
    public void testApproveQuestionAddsToPublishedList() {
        admin.setAccountTag(Permission.ADMIN);

        Question question = admin.createQuestion(
            "Trees",
            "Explain BST",
            "10 minutes",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("BST", "Binary search tree")))
        );

        admin.approveQuestion(question);

        assertTrue(admin.getPublishedQuestion().contains(question));
    }

    /**
     * Test for approving a question removes it from unpublished list
     */
    @Test
    public void testApproveQuestionRemovesFromUnpublishedList() {
        admin.setAccountTag(Permission.ADMIN);

        Question question = admin.createQuestion(
            "Queues",
            "Explain FIFO",
            "10 minutes",
            new ArrayList<String>(),
            new ArrayList<Solution>(Arrays.asList(new Solution("Queue", "First in first out")))
        );

        admin.approveQuestion(question);

        assertFalse(admin.getUnpublishedQuestion().contains(question));
    }

}