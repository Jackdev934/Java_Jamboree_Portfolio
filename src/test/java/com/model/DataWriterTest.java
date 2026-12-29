package com.model;

import org.junit.Test;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import java.time.LocalDate;
import java.util.ArrayList;
import org.json.simple.JSONObject;

/*
+-------------------------------------------------------------+-----------------------------------------------------------------------------+
| Test                                                        | Reasoning                                                                   |
+-------------------------------------------------------------+-----------------------------------------------------------------------------+
| Student account JSON stores basic data fields               | basic student data must save correcty                                       |
| student account JSON creates empty list when no quest       | Empty data should still save in a usable format                             | 
| student account JSON stores daily question id               | Daily question should be stored as the question id                          |
| student account JSON stores null when no daily              | Daily question should be null if there is no daily question                 |
| student account JSON stores question list ids               | Bookmarked, completed, and in-progress questions should save as question ids|
| Editor account JSON stores basic data fields                | basic editor data must save correcty                                        |
| Editor account JSON stores published and unpublished        | Published and unpublished questions should save as question ids             |
| Editor account JSON stores daily question id                | Daily question should be stored as the question id                          |
| Question JSON stores basic question fields                  | Basic question data must save correctly                                     |
| Question JSON stores hints                                  | Hints should be stored in the question JSON                                 |
| Question JSON stores main solutions                         | Main solutions should be stored in the question JSON                        |
| Question JSON stores sections and media                     | Sections and media should be stored in the question JSON                    |
| Question JSON stores comments                               | Comments should be stored in the question JSON                              |
| Question JSON stores nested replies                         | Replies should be stored in the question JSON                               |
| Question JSON stores empty media object when no media       | Sections with no media should still have a consistent save format           |
| Question JSON creates empty comments array when no comments | Questions with no comments should still have an empty comments array        |
---------------------------------------+----------------------------------------------------------------------------------------------------+
*/

/**
 * Testing for DataWriterClass
 * @author Jackdev934
*/ 
public class DataWriterTest extends DataConstants {

    // Helper method for making a student account with normal values.
    private Student makeStudent(String username) {
        Student student = new Student(
            username,
            "password123",
            LocalDate.of(2000, 1, 1),
            username + "@email.com",
            "USC" + username
        );
        student.setMajor("CIS");
        student.setGraduationYear(2027);
        student.setStreak(5);
        return student;
    }

    // Helper method for making an editor account with normal values.
    private Editor makeEditor(String username) {
        return new Editor(
            username,
            "password123",
            LocalDate.of(1999, 2, 2),
            username + "@email.com",
            "USC" + username
        );
    }

    // Helper method for making a question with hints and one main solution.
    private Question makeQuestion(String title, Editor author) {
        ArrayList<String> hints = new ArrayList<String>();
        hints.add("Hint 1");
        hints.add("Hint 2");

        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        mainSolutions.add(new Solution("Main Solution", "Main Description"));

        Question question = new Question(
            title,
            "Solve this problem",
            "15 minutes",
            hints,
            mainSolutions,
            author
        );

        question.setAuthor(author);
        return question;
    }

    // Tests that a student account is converted into JSON with the main basic fields.
    @Test
    public void getStudentAccountJSONStoresBasicStudentFields() {
        Student student = makeStudent("jack");

        JSONObject json = DataWriter.getStudentAccountJSON(student);

        assertEquals("jack", json.get(ACCOUNT_USERNAME));
        assertEquals("password123", json.get(ACCOUNT_PASSWORD));
        assertEquals("jack@email.com", json.get(ACCOUNT_EMAIL));
        assertEquals("2000-01-01", json.get(ACCOUNT_DATE_OF_BIRTH));
        assertEquals("USCjack", json.get(ACCOUNT_USCID));
        assertEquals(student.getId().toString(), json.get(ACCOUNT_UUID));
        assertEquals("STUDENT", json.get(ACCOUNT_TAG));
        assertEquals("CIS", json.get(ACCOUNT_MAJOR));
        assertEquals(2027, ((Number) json.get(ACCOUNT_GRADUATION_YEAR)).intValue());
        assertEquals(5, ((Number) json.get(ACCOUNT_STREAK)).intValue());
    }

    // Tests that a student with no linked question lists is still written with empty JSON arrays.
    @Test
    public void getStudentAccountJSONCreatesEmptyListsWhenStudentHasNoQuestions() {
        Student student = makeStudent("jack");

        JSONObject json = DataWriter.getStudentAccountJSON(student);

        ArrayList<?> bookmarked = (ArrayList<?>) json.get(ACCOUNT_BOOKMARKED);
        ArrayList<?> completed = (ArrayList<?>) json.get(ACCOUNT_COMPLETED_QUESTIONS);
        ArrayList<?> inProgress = (ArrayList<?>) json.get(ACCOUNT_IN_PROGRESS_QUESTIONS);

        assertNotNull(bookmarked);
        assertNotNull(completed);
        assertNotNull(inProgress);

        assertEquals(0, bookmarked.size());
        assertEquals(0, completed.size());
        assertEquals(0, inProgress.size());
    }

    // Tests that a student's daily question is written as that question's id.
    @Test
    public void getStudentAccountJSONStoresDailyQuestionIdWhenDailyQuestionExists() {
        Student student = makeStudent("jack");
        Editor editor = makeEditor("editor1");
        Question question = makeQuestion("Question A", editor);

        student.setDailyQuestion(question);

        JSONObject json = DataWriter.getStudentAccountJSON(student);

        assertEquals(question.getId().toString(), json.get(ACCOUNT_DAILY));
    }

    // Tests that a student with no daily question writes null for the daily question field.
    @Test
    public void getStudentAccountJSONStoresNullWhenDailyQuestionDoesNotExist() {
        Student student = makeStudent("jack");

        JSONObject json = DataWriter.getStudentAccountJSON(student);

        assertNull(json.get(ACCOUNT_DAILY));
    }

    // Tests that bookmarked, completed, and in-progress questions are written as question ids.
    @Test
    public void getStudentAccountJSONStoresQuestionListIds() {
        Student student = makeStudent("jack");
        Editor editor = makeEditor("editor1");

        Question q1 = makeQuestion("Q1", editor);
        Question q2 = makeQuestion("Q2", editor);
        Question q3 = makeQuestion("Q3", editor);

        ArrayList<Question> bookmarked = new ArrayList<Question>();
        ArrayList<Question> completed = new ArrayList<Question>();
        ArrayList<Question> inProgress = new ArrayList<Question>();

        bookmarked.add(q1);
        completed.add(q2);
        inProgress.add(q3);

        student.setBookmarked(bookmarked);
        student.setCompletedQuestion(completed);
        student.setInProgressQuestion(inProgress);

        JSONObject json = DataWriter.getStudentAccountJSON(student);

        ArrayList<?> bookmarkedJSON = (ArrayList<?>) json.get(ACCOUNT_BOOKMARKED);
        ArrayList<?> completedJSON = (ArrayList<?>) json.get(ACCOUNT_COMPLETED_QUESTIONS);
        ArrayList<?> inProgressJSON = (ArrayList<?>) json.get(ACCOUNT_IN_PROGRESS_QUESTIONS);

        assertEquals(1, bookmarkedJSON.size());
        assertEquals(1, completedJSON.size());
        assertEquals(1, inProgressJSON.size());

        assertEquals(q1.getId().toString(), bookmarkedJSON.get(0));
        assertEquals(q2.getId().toString(), completedJSON.get(0));
        assertEquals(q3.getId().toString(), inProgressJSON.get(0));
    }

    // Tests that an editor account is converted into JSON with the basic editor fields.
    @Test
    public void getEditorAccountJSONStoresBasicEditorFields() {
        Editor editor = makeEditor("sally");

        JSONObject json = DataWriter.getEditorAccountJSON(editor);

        assertEquals("sally", json.get(ACCOUNT_USERNAME));
        assertEquals("password123", json.get(ACCOUNT_PASSWORD));
        assertEquals("sally@email.com", json.get(ACCOUNT_EMAIL));
        assertEquals("1999-02-02", json.get(ACCOUNT_DATE_OF_BIRTH));
        assertEquals("USCsally", json.get(ACCOUNT_USCID));
        assertEquals(editor.getId().toString(), json.get(ACCOUNT_UUID));
        assertEquals("EDITOR", json.get(ACCOUNT_TAG));
    }

    // Tests that an editor's published and unpublished question lists are written as ids.
    @Test
    public void getEditorAccountJSONStoresPublishedAndUnpublishedQuestionIds() {
        Editor editor = makeEditor("sally");

        Question q1 = makeQuestion("Published Q", editor);
        Question q2 = makeQuestion("Unpublished Q", editor);

        ArrayList<Question> published = new ArrayList<Question>();
        ArrayList<Question> unpublished = new ArrayList<Question>();

        published.add(q1);
        unpublished.add(q2);

        editor.setPublishedQuestion(published);
        editor.setUnpublishedQuestion(unpublished);

        JSONObject json = DataWriter.getEditorAccountJSON(editor);

        ArrayList<?> publishedJSON = (ArrayList<?>) json.get(ACCOUNT_PUBLISHED_QUESTIONS);
        ArrayList<?> unpublishedJSON = (ArrayList<?>) json.get(ACCOUNT_UNPUBLISHED_QUESTIONS);

        assertEquals(1, publishedJSON.size());
        assertEquals(1, unpublishedJSON.size());

        assertEquals(q1.getId().toString(), publishedJSON.get(0));
        assertEquals(q2.getId().toString(), unpublishedJSON.get(0));
    }

    // Tests that an editor daily question is written as the daily question id.
    @Test
    public void getEditorAccountJSONStoresDailyQuestionIdWhenDailyQuestionExists() {
        Editor editor = makeEditor("sally");
        Question question = makeQuestion("Question A", editor);

        editor.setDailyQuestion(question);

        JSONObject json = DataWriter.getEditorAccountJSON(editor);

        assertEquals(question.getId().toString(), json.get(ACCOUNT_DAILY));
    }

    // Tests that a question is converted into JSON with the main identifying fields.
    @Test
    public void getQuestionJSONStoresBasicQuestionFields() {
        Editor editor = makeEditor("editor1");
        Question question = makeQuestion("Binary Search", editor);

        JSONObject json = DataWriter.getQuestionJSON(question);

        assertEquals("Binary Search", json.get(TITLE));
        assertEquals("Solve this problem", json.get(QUESTION_PROMPT));
        assertEquals("15 minutes", json.get(QUESTION_TIME_COMPLETION));
        assertEquals(question.getId().toString(), json.get(QUESTION_ID));
        assertEquals(question.getCourse(), json.get(QUESTION_COURSE));
        assertEquals(editor.getId().toString(), json.get(QUESTION_AUTHOR));
        assertEquals(question.getDate().toString(), json.get(QUESTION_DATE));
    }

    // Tests that question hints are written into the JSON output.
    @Test
    public void getQuestionJSONStoresHints() {
        Editor editor = makeEditor("editor1");
        Question question = makeQuestion("Question Hints", editor);

        JSONObject json = DataWriter.getQuestionJSON(question);
        ArrayList<?> hints = (ArrayList<?>) json.get(QUESTION_HINTS);

        assertEquals(2, hints.size());
        assertEquals("Hint 1", hints.get(0));
        assertEquals("Hint 2", hints.get(1));
    }

    // Tests that a question's main solutions are converted into JSON objects.
    @Test
    public void getQuestionJSONStoresMainSolutions() {
        Editor editor = makeEditor("editor1");
        Question question = makeQuestion("Question Solutions", editor);

        JSONObject json = DataWriter.getQuestionJSON(question);
        ArrayList<?> solutions = (ArrayList<?>) json.get(QUESTION_SOLUTION);

        assertEquals(1, solutions.size());

        JSONObject solutionJSON = (JSONObject) solutions.get(0);
        assertEquals("Main Solution", solutionJSON.get(TITLE));
        assertEquals("Main Description", solutionJSON.get(SOLUTION_DESCRIPTION));
    }

    // Tests that a question section with media is written with title, content, and media fields.
    @Test
    public void getQuestionJSONStoresSectionsAndMedia() {
        Editor editor = makeEditor("editor1");
        Question question = makeQuestion("Question Sections", editor);

        Media media = new Media("site.com", "mp4", null);
        question.addSection("Intro", "This is content", media);

        JSONObject json = DataWriter.getQuestionJSON(question);
        ArrayList<?> sections = (ArrayList<?>) json.get(SECTIONS);

        assertEquals(1, sections.size());

        JSONObject sectionJSON = (JSONObject) sections.get(0);
        JSONObject mediaJSON = (JSONObject) sectionJSON.get(SECTION_MEDIA);

        assertEquals("Intro", sectionJSON.get(TITLE));
        assertEquals("This is content", sectionJSON.get(CONTENT));
        assertEquals("site.com", mediaJSON.get(URL));
        assertEquals("mp4", mediaJSON.get(VE));
    }

    // Tests that a question comment is written with the comment author and comment content.
    @Test
    public void getQuestionJSONStoresComments() {
        Editor editor = makeEditor("editor1");
        Question question = makeQuestion("Question Comments", editor);

        Comment comment = new Comment(editor, "Nice question");
        question.addComment(editor.getId(), comment);

        JSONObject json = DataWriter.getQuestionJSON(question);
        ArrayList<?> comments = (ArrayList<?>) json.get(COMMENTS);

        assertEquals(1, comments.size());

        JSONObject commentJSON = (JSONObject) comments.get(0);
        assertEquals(editor.getId().toString(), commentJSON.get(COMMENT_AUTHOR));
        assertEquals("Nice question", commentJSON.get(CONTENT));
    }

    // Tests that nested replies are written into the replies array of the parent comment.
    @Test
    public void getQuestionJSONStoresNestedReplies() {
        Editor editor = makeEditor("editor1");
        Question question = makeQuestion("Question Replies", editor);

        Comment parent = new Comment(editor, "Parent");
        parent.addReply(editor, "Reply 1");
        question.addComment(editor.getId(), parent);

        JSONObject json = DataWriter.getQuestionJSON(question);
        ArrayList<?> comments = (ArrayList<?>) json.get(COMMENTS);

        JSONObject parentJSON = (JSONObject) comments.get(0);
        ArrayList<?> replies = (ArrayList<?>) parentJSON.get(REPLIES);

        assertEquals(1, replies.size());

        JSONObject replyJSON = (JSONObject) replies.get(0);
        assertEquals("Reply 1", replyJSON.get(CONTENT));
    }

    // Tests that a section with no media still writes a non-null media object section entry.
    @Test
    public void getQuestionJSONStoresEmptyMediaObjectWhenSectionHasNoMedia() {
        Editor editor = makeEditor("editor1");
        Question question = makeQuestion("Question No Media", editor);

        question.addSection("Intro", "Only text", null);

        JSONObject json = DataWriter.getQuestionJSON(question);
        ArrayList<?> sections = (ArrayList<?>) json.get(SECTIONS);

        JSONObject sectionJSON = (JSONObject) sections.get(0);
        JSONObject mediaJSON = (JSONObject) sectionJSON.get(SECTION_MEDIA);

        assertNotNull(mediaJSON);
        assertEquals(0, mediaJSON.size());
    }

    // Tests that a question with no comments writes an empty comments array.
    @Test
    public void getQuestionJSONCreatesEmptyCommentsArrayWhenThereAreNoComments() {
        Editor editor = makeEditor("editor1");
        Question question = makeQuestion("No Comments", editor);

        JSONObject json = DataWriter.getQuestionJSON(question);
        ArrayList<?> comments = (ArrayList<?>) json.get(COMMENTS);

        assertNotNull(comments);
        assertEquals(0, comments.size());
    }
}