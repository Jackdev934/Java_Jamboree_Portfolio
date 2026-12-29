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
 * Test class for QuestionList
 * @author Vinkee Li
 */
public class QuestionListTest {
    private QuestionList questionList = QuestionList.getInstance();
    @Test
    public void testGetQuestionsStringEmpty(){
        assertEquals(questionList.getQuestions("").size(),0);
    }
    @Test
    public void testGetQuestionsStringAllUpper() {
        assertEquals(questionList.getQuestions("VALIDATE").size(), 2);
    }
    @Test
    public void testGetQuestionsStringSpace() {
        assertEquals(questionList.getQuestions(" ").size(), 6);
    }
    @Test
    public void testGetQuestionsString() {
        assertEquals(questionList.getQuestions("pizza").size(), 0);
    }
    @Test
    public void testGetQuestionsStringOneUpper() {
        assertEquals(questionList.getQuestions("valiDate").size(), 2);
    }
    @Test
    public void testGetQuestionsTypeOneType() {
        assertEquals(questionList.getQuestions(QuestionType.ALGORITHM_DESIGN).size(), 6);
    }
    @Test
    public void testGetQuestionsTypeNoType() {
        assertEquals(questionList.getQuestions(QuestionType.ALGORITHM_DESIGN).size(), 0);
    }
    @Test
    public void testGetQuestions() {
        assertEquals(questionList.getQuestions().size(), 7);
    }
    @Test
    public void testGetQuestionsTypeNullType() {
        ArrayList<Question> questions = questionList.getQuestions((QuestionType)null);
        assertEquals(questions.size(), 0);
    }
    @Test
    public void testGetQuestionsStringNull() {
        ArrayList<Question> questions = questionList.getQuestions((String)null);
        assertEquals(questions.size(), 0);
    }
    @Test
    public void testGetQuestionsStringNonExistent() {
        ArrayList<Question> questions = questionList.getQuestions("nonexistent");
        assertEquals(questions.size(), 0);
    }
    @Test
    public void testAddQuestionDuplicateQuestion() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        questionList.addQuestion(new Question("Question","Prompt", "10 min", hints, mainSolutions, new Editor("","",dob,"","")));
        ArrayList<Question> questions = questionList.getQuestions();
        assertEquals(questions.size(), 7);
    }
    @Test
    public void testRemoveQuestionNotInList() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        questionList.removeQuestion(new Question("","Prompt", "10 min", hints, mainSolutions, new Editor("","",dob,"","")));
        ArrayList<Question> questions = questionList.getQuestions();
        assertEquals(questions.size(), 7);
    }
    @Test
    public void testRemoveQuestionNullQuestion() {
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        Solution solution1 = new Solution("Test Title","describ");
        mainSolutions.add(solution1);
        LocalDate dob = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        questionList.removeQuestion(null);
        ArrayList<Question> questions = questionList.getQuestions();
        assertEquals(questions.size(), 7);
    }
}