package com.model;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import java.util.UUID;
import org.junit.BeforeClass;
import org.junit.Test;
/**
 * Test class for the Question class.
 * @author Vinkee
 */
public class QuestionTest {
    @Test
    public void testQuestionAddComment() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob1 = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account writer = new Account("","",dob1,"","");
        Editor writer2 = new Editor("","",dob1,"","");
        Question question = new Question("Question","Prompt", "10 min", hints, mainSolutions, writer2);
        Comment comment = new Comment(writer,"My comment.");
        question.addComment(writer.getId(), comment);
        int size = question.getComments().size();
        assertEquals(1, size);
    }
    @Test
    public void testQuestionAddCommentLike() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob1 = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account writer = new Account("","",dob1,"","");
        Editor writer2 = new Editor("","",dob1,"","");
        Question question = new Question("Question","Prompt", "10 min", hints, mainSolutions, writer2);
        Comment comment = new Comment(writer,"My comment.");
        question.addComment(writer.getId(), comment);
        assertEquals(0, comment.getLikeCount());
    }
    @Test
    public void testQuestionAddCommentDate() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob1 = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account writer = new Account("","",dob1,"","");
        Editor writer2 = new Editor("","",dob1,"","");
        Question question = new Question("Question","Prompt", "10 min", hints, mainSolutions, writer2);
        Comment comment = new Comment(writer,"My comment.");
        question.addComment(writer.getId(), comment);
        int size = question.getComments().size();
        assertNotNull(comment.getDate());
    }
    @Test
    public void testQuestionAddCommentNullID() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob1 = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account writer = new Account("","",dob1,"","");
        Editor writer2 = new Editor("","",dob1,"","");
        Question question = new Question("Question","Prompt", "10 min", hints, mainSolutions, writer2);
        Comment comment = new Comment(writer,"My comment.");
        question.addComment(null, comment);
        int size = question.getComments().size();
        assertEquals(0, size);
    }
    @Test
    public void testQuestionEditCommentNullID() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob1 = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account writer = new Account("","",dob1,"","");
        Editor writer2 = new Editor("","",dob1,"","");
        Question question = new Question("Question","Prompt", "10 min", hints, mainSolutions, writer2);
        Comment comment = new Comment(writer,"My comment.");
        question.addComment(null, comment);
        question.editComment(null,"Edited comment.",comment);
        int size = question.getComments().size();
        assertFalse(question.getComments().get(0).getContent().equals("Edited comment."));
    }
    @Test
    public void testQuestionDeleteCommentNullID() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob1 = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account writer = new Account("","",dob1,"","");
        Editor writer2 = new Editor("","",dob1,"","");
        Question question = new Question("Question","Prompt", "10 min", hints, mainSolutions, writer2);
        Comment comment = new Comment(writer,"My comment.");
        question.addComment(null, comment);
        question.deleteComment(null, comment);
        int size = question.getComments().size();
        assertFalse(size == 0);
    }
    @Test
    public void testQuestionAddQuestionTypeDuplicate() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob1 = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account writer = new Account("","",dob1,"","");
        Editor writer2 = new Editor("","",dob1,"","");
        Question question = new Question("Question","Prompt", "10 min", hints, mainSolutions, writer2);
        question.addQuestionType(QuestionType.ALGORITHM_DESIGN);
        question.addQuestionType(QuestionType.ALGORITHM_DESIGN);
        int size = question.getTypes().size();
        assertFalse(size == 2);
    }
    @Test
    public void testQuestionAddSectionNullTitle() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob1 = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account writer = new Account("","",dob1,"","");
        Editor writer2 = new Editor("","",dob1,"","");
        Question question = new Question("Question","Prompt", "10 min", hints, mainSolutions, writer2);
        question.addSection(null, "Section content.");
        int size = question.getSections().size();
        assertFalse(size == 1);
    }
    @Test
    public void testQuestionAddSectionNullContent() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob1 = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account writer = new Account("","",dob1,"","");
        Editor writer2 = new Editor("","",dob1,"","");
        Question question = new Question("Question","Prompt", "10 min", hints, mainSolutions, writer2);
        question.addSection("Title", (String) null);
        int size = question.getSections().size();
        assertFalse(size == 1);
    }
    @Test
    public void testQuestionAddSectionNullMedia() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob1 = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account writer = new Account("","",dob1,"","");
        Editor writer2 = new Editor("","",dob1,"","");
        Question question = new Question("Question","Prompt", "10 min", hints, mainSolutions, writer2);
        question.addSection( null);
        int size = question.getSections().size();
        assertFalse(size == 1);
    }
    @Test
    public void testQuestionAddSolutionNullTitle() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob1 = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account writer = new Account("","",dob1,"","");
        Editor writer2 = new Editor("","",dob1,"","");
        Question question = new Question("Question","Prompt", "10 min", hints, mainSolutions, writer2);
        question.addSolution(null, "Solution description.");
        int size = question.getSolutions().size();
        assertEquals(size, 0);
    }
    @Test
    public void testQuestionAddSolutionDuplicate() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob1 = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account writer = new Account("","",dob1,"","");
        Editor writer2 = new Editor("","",dob1,"","");
        Question question = new Question("Question","Prompt", "10 min", hints, mainSolutions, writer2);
        question.addSolution("Test Title","describ");
        question.addSolution("Test Title","describ");
        int size = question.getSolutions().size();
        assertEquals(size, 1);
    }
    @Test
    public void testQuestionAddSolutionNullDescription() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob1 = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account writer = new Account("","",dob1,"","");
        Editor writer2 = new Editor("","",dob1,"","");
        Question question = new Question("Question","Prompt", "10 min", hints, mainSolutions, writer2);
        question.addSolution("Title", null);
        int size = question.getSolutions().size();
        assertEquals(size, 0);
    }
}
