package com.model;


import org.junit.Test;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.UUID;


/*
+--------------------------------------------------+----------------------------------------------------------------+
| Test                                             | Reasoning                                                      |
+--------------------------------------------------+----------------------------------------------------------------+
| Get Accounts with empty files return empty list  | Empty files should not crash program, should return empty      |                                     |
| Get Questions with empty files return empty      | empty files should safely load qeistions                       |
| Get Accounts loads a student correctly           | Tests that normal student data is loaded correctly             |
| Get Accounts skips duplicate IDs                 | Duplicate IDs should be ignored to prevent data corruption     |
| Get Questions loads a question correctly         | Tests that normal question data is loaded correctly            |
| Get Questions resolves author into Editor        | Question authors should be linked to real Editor objects       |
| Get Questions parses media correctly             | Tests that media data in questions is parsed into Media objects|
+--------------------------------------------------+----------------------------------------------------------------+
*/

/**
 * Testing for DataLoader Class
 * @author Jackdev934
*/ 
public class DataLoaderTest extends DataConstants {

    // Tests that empty JSON files return an empty account list.
    @Test
    public void getAccountsWithEmptyFilesReturnsEmptyList() throws Exception {
        Files.writeString(Path.of(ACCOUNT_FILE_NAME), "[]", StandardCharsets.UTF_8);
        Files.writeString(Path.of(QUESTION_FILE_NAME), "[]", StandardCharsets.UTF_8);

        ArrayList<Account> accounts = DataLoader.getAccounts();

        assertNotNull(accounts);
        assertEquals(0, accounts.size());
    }

    // Tests that empty JSON files return an empty question list.
    @Test
    public void getQuestionsWithEmptyFilesReturnsEmptyList() throws Exception {
        Files.writeString(Path.of(ACCOUNT_FILE_NAME), "[]", StandardCharsets.UTF_8);
        Files.writeString(Path.of(QUESTION_FILE_NAME), "[]", StandardCharsets.UTF_8);

        ArrayList<Question> questions = DataLoader.getQuestions();

        assertNotNull(questions);
        assertEquals(0, questions.size());
    }

    // Tests that a student is loaded correctly with basic fields.
    @Test
    public void getAccountsLoadsSingleStudent() throws Exception {
        String studentId = UUID.randomUUID().toString();

        String accountsJson = """
        [
          {
            "username":"jack",
            "password":"pass",
            "dob":"2000-01-01",
            "email":"jack@email.com",
            "USCid":"123",
            "id":"%s",
            "bookmarked":[],
            "completed_questions":[],
            "in_progress_questions":[],
            "last_login":"2026-03-27",
            "daily_question":null,
            "account_tag":"student",
            "major":"CIS",
            "graduation_year":2027,
            "streak":5
          }
        ]
        """.formatted(studentId);

        Files.writeString(Path.of(ACCOUNT_FILE_NAME), accountsJson);
        Files.writeString(Path.of(QUESTION_FILE_NAME), "[]");

        ArrayList<Account> accounts = DataLoader.getAccounts();

        assertEquals(1, accounts.size());
        assertTrue(accounts.get(0) instanceof Student);

        Student student = (Student) accounts.get(0);
        assertEquals("jack", student.getUsername());
        assertEquals("CIS", student.getMajor());
    }

    // Tests that duplicate account IDs are ignored.
    @Test
    public void getAccountsSkipsDuplicateIDs() throws Exception {
        String id = UUID.randomUUID().toString();

        String accountsJson = """
        [
          {
            "username":"a",
            "password":"p",
            "dob":"2000-01-01",
            "email":"a@email.com",
            "USCid":"1",
            "id":"%s",
            "bookmarked":[],
            "completed_questions":[],
            "in_progress_questions":[],
            "last_login":"2026-03-27",
            "daily_question":null,
            "account_tag":"student",
            "major":"CIS",
            "graduation_year":2027,
            "streak":1
          },
          {
            "username":"b",
            "password":"p",
            "dob":"2000-01-01",
            "email":"b@email.com",
            "USCid":"2",
            "id":"%s",
            "bookmarked":[],
            "completed_questions":[],
            "in_progress_questions":[],
            "last_login":"2026-03-27",
            "daily_question":null,
            "account_tag":"student",
            "major":"CS",
            "graduation_year":2028,
            "streak":2
          }
        ]
        """.formatted(id, id);

        Files.writeString(Path.of(ACCOUNT_FILE_NAME), accountsJson);
        Files.writeString(Path.of(QUESTION_FILE_NAME), "[]");

        ArrayList<Account> accounts = DataLoader.getAccounts();

        assertEquals(1, accounts.size());
    }

    // Tests that a question is loaded correctly with its fields.
    @Test
    public void getQuestionsLoadsSingleQuestion() throws Exception {
        String editorId = UUID.randomUUID().toString();
        String questionId = UUID.randomUUID().toString();

        String accountsJson = """
        [
          {
            "username":"editor",
            "password":"pass",
            "dob":"1999-01-01",
            "email":"editor@email.com",
            "USCid":"999",
            "id":"%s",
            "bookmarked":[],
            "completed_questions":[],
            "in_progress_questions":[],
            "published_questions":["%s"],
            "unpublished_questions":[],
            "last_login":"2026-03-27",
            "account_tag":"editor"
          }
        ]
        """.formatted(editorId, questionId);

        String questionsJson = """
        [
          {
            "title":"Binary Search",
            "prompt":"Find target",
            "similar_questions":[],
            "time_completion":"15 minutes",
            "hints":[],
            "main_solutions":[],
            "solutions":[],
            "id":"%s",
            "course":"CSCE",
            "author":"%s",
            "comments":[],
            "sections":[],
            "date":"2026-03-28",
            "difficulty":"easy",
            "types":[],
            "status":"published"
          }
        ]
        """.formatted(questionId, editorId);

        Files.writeString(Path.of(ACCOUNT_FILE_NAME), accountsJson);
        Files.writeString(Path.of(QUESTION_FILE_NAME), questionsJson);

        ArrayList<Question> questions = DataLoader.getQuestions();

        assertEquals(1, questions.size());
        assertEquals("Binary Search", questions.get(0).getTitle());
    }

    // Tests that question author is resolved into an Editor object.
    @Test
    public void getQuestionsResolvesAuthor() throws Exception {
        String editorId = UUID.randomUUID().toString();
        String questionId = UUID.randomUUID().toString();

        String accountsJson = """
        [
          {
            "username":"editor",
            "password":"pass",
            "dob":"1999-01-01",
            "email":"editor@email.com",
            "USCid":"999",
            "id":"%s",
            "bookmarked":[],
            "completed_questions":[],
            "in_progress_questions":[],
            "published_questions":["%s"],
            "unpublished_questions":[],
            "last_login":"2026-03-27",
            "account_tag":"editor"
          }
        ]
        """.formatted(editorId, questionId);

        String questionsJson = """
        [
          {
            "title":"Test",
            "prompt":"Prompt",
            "similar_questions":[],
            "time_completion":"10",
            "hints":[],
            "main_solutions":[],
            "solutions":[],
            "id":"%s",
            "course":"CSCE",
            "author":"%s",
            "comments":[],
            "sections":[],
            "date":"2026-03-28"
          }
        ]
        """.formatted(questionId, editorId);

        Files.writeString(Path.of(ACCOUNT_FILE_NAME), accountsJson);
        Files.writeString(Path.of(QUESTION_FILE_NAME), questionsJson);

        Question question = DataLoader.getQuestions().get(0);

        assertNotNull(question.getAuthor());
        assertEquals("editor", question.getAuthor().getUsername());
    }

    // Tests that media is correctly parsed from JSON into a Media object.
    @Test
    public void getQuestionsParsesMediaCorrectly() throws Exception {
        String editorId = UUID.randomUUID().toString();
        String questionId = UUID.randomUUID().toString();

        String accountsJson = """
        [
          {
            "username":"editor",
            "password":"pass",
            "dob":"1999-01-01",
            "email":"editor@email.com",
            "USCid":"999",
            "id":"%s",
            "bookmarked":[],
            "completed_questions":[],
            "in_progress_questions":[],
            "published_questions":["%s"],
            "unpublished_questions":[],
            "last_login":"2026-03-27",
            "account_tag":"editor"
          }
        ]
        """.formatted(editorId, questionId);

        String questionsJson = """
        [
          {
            "title":"Media Test",
            "prompt":"Prompt",
            "similar_questions":[],
            "time_completion":"10",
            "hints":[],
            "main_solutions":[],
            "solutions":[],
            "id":"%s",
            "course":"CSCE",
            "author":"%s",
            "comments":[],
            "sections":[
              {
                "title":"Section",
                "content":"Content",
                "media":{
                  "url":"site.com",
                  "image_extention":"jpg"
                }
              }
            ],
            "date":"2026-03-28"
          }
        ]
        """.formatted(questionId, editorId);

        Files.writeString(Path.of(ACCOUNT_FILE_NAME), accountsJson);
        Files.writeString(Path.of(QUESTION_FILE_NAME), questionsJson);

        Section section = DataLoader.getQuestions().get(0).getSections().get(0);

        assertNotNull(section.getMedia());
        assertEquals("site.com", section.getMedia().getUrl());
        assertEquals("jpg", section.getMedia().getPictureExtention());
    }
}