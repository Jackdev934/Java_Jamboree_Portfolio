package com.model;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * The Account testing class
 * @author Selvin333
 */
public class AccountTest {
    private Account account = new Account("bWhite", "bobbyB123!", java.time.LocalDate.now(), "bobbyWhite@gmail.com", "V12341234");
    private Editor editor = new Editor("eWhite", "editorE123!", java.time.LocalDate.now(), "editorWhite@gmail.com", "V43334321");
    private Question question1 = new Question("Addition", "What is 2+2?", "15 seconds", new ArrayList<String>(Arrays.asList("hint 1", "hint 2", "hint 3")), new ArrayList<Solution>(Arrays.asList(new Solution("4", "2+2"))), editor);
    private Question question2 = new Question("Subtraction", "What is 5-3?", "15 seconds", new ArrayList<String>(Arrays.asList("hint 1", "hint 2", "hint 3")), new ArrayList<Solution>(Arrays.asList(new Solution("2", "5-3"))), editor);
    private Question question3 = new Question("Multiplication", "What is 2*2?", "15 seconds", new ArrayList<String>(Arrays.asList("hint 1", "hint 2", "hint 3")), new ArrayList<Solution>(Arrays.asList(new Solution("4", "2*2"))), editor);

    /**
     * Test for adding a question to the bookmarked list
     */
    @Test
    public void testAddToBookmarked() {
        account.addBookmarked(question1);
        assertTrue(account.getBookmarked().contains(question1));
    }

    /**
    * Test for adding a duplicate question to the bookmarked list
    */
    @Test
    public void testAddToBookmarkedDuplicate() {
        account.addBookmarked(question1);
        account.addBookmarked(question1);
        int count = 0;
        for (Question q : account.getBookmarked()) {
            if (q.equals(question1)) {
                count++;
            }
        }
        assertTrue(count == 1);
    }

    /**
     * Test for removing a question from the bookmarked list
     */
    @Test
    public void testRemoveFromBookmarked() {
        account.addBookmarked(question2);
        account.removeBookmarked(question2);
        assertFalse(account.getBookmarked().contains(question2));
    }

    /**
     * Test for adding a question to the completed list
     */
    @Test
    public void testAddToCompleted() {
        account.addCompleted(question2);
        assertTrue(account.getCompletedQuestion().contains(question2));
    }

    /**
     * Test for adding a duplicate question to the completed list
     */
    @Test
    public void testAddToCompletedDuplicate() {
        account.addCompleted(question3);
        account.addCompleted(question3);
        int count = 0;
        for (Question q : account.getCompletedQuestion()) {
            if (q.equals(question3)) {
                count++;
            }
        }
        assertTrue(count == 1);
    }

    /**
     * Test for removing a question from the completed list
     */
    @Test
    public void testRemoveFromCompleted() {
        account.addCompleted(question3);
        account.removeCompleted(question3);
        assertFalse(account.getCompletedQuestion().contains(question3));
    }

    /**
     * Test for adding a question to the in progress list
     */ 
    @Test
    public void testAddToInProgress() {
        account.addInProgress(question1);
        assertTrue(account.getInProgressQuestion().contains(question1));
    }

    /**
     * Test for adding a duplicate question to the in progress list
     */
    @Test
    public void testAddToInProgressDuplicate() {
        account.addInProgress(question2);
        account.addInProgress(question2);
        int count = 0;
        for (Question q : account.getInProgressQuestion()) {
            if (q.equals(question2)) {
                count++;
            }
        }
        assertTrue(count == 1);
    }

    /**
     * Test for removing a question from the in progress list
     */
    @Test
    public void testRemoveFromInProgress() {
        account.addInProgress(question2);
        account.removeInProgress(question2);
        assertFalse(account.getInProgressQuestion().contains(question2));
    }

    /**
     * Test for adding a comment to a question
     */
    @Test
    public void testAddCommentToQuestion() {
        account.addComment(question1, "This is a comment.");
        assertTrue(question1.getComments().get(0).getContent().equals("This is a comment."));
    }

    /**
     * Test for removing a comment from a question
     */
    @Test
    public void testDeleteCommentFromQuestion() {
        account.addComment(question2, "This is a comment.");
        Comment comment = question2.getComments().get(0);
        account.deleteComment(question2, comment);
        assertFalse(question2.getComments().contains(comment));
    }

    /**
     * Test for adding an empty comment to a question
     */
    @Test
    public void testAddEmptyComment() {
        account.addComment(question2, "");
        assertTrue(question2.getComments().isEmpty());
    }

    /**
     * Test for adding a null comment to a question
     */
    @Test
    public void testAddNullComment() {
        account.addComment(question2, null);
        assertTrue(question2.getComments().isEmpty());
    }

    /**
     * Test for editing a comment in a question
     */
    @Test
    public void testEditCommentInQuestion() {
        account.addComment(question3, "This is a comment.");
        Comment comment = question3.getComments().get(0);
        account.editComment(question3, comment);
        assertTrue(question3.getComments().get(0).getContent().equals("This is an edited comment."));
    }

    /**
     * Test for adding a comment to a solution
     */
    @Test
    public void testAddCommentToSolution() {
        Solution solution = question2.getMainSolutions().get(0);
        account.addComment(solution, "This is a comment.");
        assertTrue(solution.getComments().get(0).getContent().equals("This is a comment."));
    }

    /**
     * Test for removing a comment from a solution
     */
    @Test
    public void testDeleteCommentFromSolution() {
        Solution solution = question2.getMainSolutions().get(0);
        account.addComment(solution, "This is a comment.");
        Comment comment = solution.getComments().get(0);
        //account.deleteComment(solution, comment);
        assertFalse(solution.getComments().contains(comment));
    }

    /**
     * Test for adding an editing a comment in a solution
     */
    @Test
    public void testEditCommentInSolution() {
        Solution solution = question3.getMainSolutions().get(0);
        account.addComment(solution, "This is a comment.");
        Comment comment = solution.getComments().get(0);
        //account.editComment(solution, comment);
        assertTrue(solution.getComments().get(0).getContent().equals("This is an edited comment."));
    }

    /**
     * Test for submitting a solution to a question
     */
    @Test
    public void testSubmitSolution() {
        Solution sol = new Solution("Solution1", "This is a solution.");
        account.submitSolution(question1, sol);
        assertTrue(question1.getSolutions().get(0) == sol);
    }

    /**
     * Test for submitting a null solution to a question
     */
    @Test
    public void testSubmitNullSolution() {
        Solution sol = null;
        account.submitSolution(question1, sol);
        assertTrue(question1.getSolutions().size() < 2);
    }

    /**
     * Test for creating a question with a valid account
     */
    @Test
    public void testCreateQuestionValidAccount() {
        Question question = editor.createQuestion("Division", "What is 10/2?", "15 seconds", new ArrayList<String>(Arrays.asList("hint 1", "hint 2", "hint 3")), new ArrayList<Solution>(Arrays.asList(new Solution("5", "10/2"))));
        assertTrue(question!=null);
    }


    /**
     * Test for creating a question with an invalid account
     */
    @Test
    public void testCreateQuestionInvalidAccount() {
        Question question = account.createQuestion("Division", "What is 10/2?", "15 seconds", new ArrayList<String>(Arrays.asList("hint 1", "hint 2", "hint 3")), new ArrayList<Solution>(Arrays.asList(new Solution("5", "10/2"))));
        assertTrue(question==null);
    }

    /**
     * Test for creating a question with a blank title
     */
    @Test
    public void testCreateQuestionBlankTitle() {
        Question question = editor.createQuestion("", "What is 10/2?", "15 seconds", new ArrayList<String>(Arrays.asList("hint 1", "hint 2", "hint 3")), new ArrayList<Solution>(Arrays.asList(new Solution("5", "10/2"))));
        assertTrue(question==null);
    }

    /**
     * Test for creating a question with blank content
     */
    @Test
    public void testCreateQuestionBlankContent() {
        Question question = editor.createQuestion("Division", "", "15 seconds", new ArrayList<String>(Arrays.asList("hint 1", "hint 2", "hint 3")), new ArrayList<Solution>(Arrays.asList(new Solution("5", "10/2"))));
        assertTrue(question==null);
    }

    /**
    * Test for creating a question with blank time completion
    */
    @Test
    public void testCreateQuestionBlankTimeCompletion() {
        Question question = editor.createQuestion("Division", "What is 10/2?", "", new ArrayList<String>(Arrays.asList("hint 1", "hint 2", "hint 3")), new ArrayList<Solution>(Arrays.asList(new Solution("5", "10/2"))));
        assertTrue(question!=null);
    }

    /**
     * Test for creating a question with null hints
     */
    @Test
    public void testCreateQuestionNullHints() {
        Question question = editor.createQuestion("Division", "What is 10/2?", "15 seconds", null, new ArrayList<Solution>(Arrays.asList(new Solution("5", "10/2"))));
        assertTrue(question!=null);
    }

    /**
     * Test for creating a question with null solutions
     */
    @Test
    public void testCreateQuestionNullSolutions() {
        Question question = editor.createQuestion("Division", "What is 10/2?", "15 seconds", new ArrayList<String>(Arrays.asList("hint 1", "hint 2", "hint 3")), null);
        assertTrue(question==null);
    }

    /**
     * Test for updating the daily question
     */
    @Test
    public void testUpdateDailyQuestionValidDate() {
        account.setDailyQuestion(question2);
        account.updateDailyQuestion(java.time.LocalDate.of(2026, 3, 30), QuestionList.getInstance().getQuestions());
        assertFalse(account.getDailyQuestion()==null || account.getDailyQuestion().equals(question2));
    }

    /**
     * Test for updating the daily question with an invalid date
     */
    @Test
    public void testUpdateDailyQuestionInvalidDate() {
        account.setDailyQuestion(question2);
        account.updateDailyQuestion(java.time.LocalDate.now(), QuestionList.getInstance().getQuestions());
        assertTrue(account.getDailyQuestion().equals(question2));
    }
}
