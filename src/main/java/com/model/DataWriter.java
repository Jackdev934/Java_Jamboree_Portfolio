package com.model;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

/**
 * The DataWriter class
 */
public class DataWriter extends DataConstants{

    /**
     * Writes Accounts to the JSON file
     */
    public static void saveAccounts(){
        AccountList accountList = AccountList.getInstance();
        ArrayList<Account> accounts = accountList.getAccounts();
        JSONArray jsonAccount = new JSONArray();

        for (int i=0; i < accounts.size(); i++) { 
            if(accounts.get(i).getAccountTag() == Permission.STUDENT) {
                jsonAccount.add(getStudentAccountJSON((Student) accounts.get(i)));
            }
            else {
                jsonAccount.add(getEditorAccountJSON((Editor) accounts.get(i)));
            }
        }

        try( FileWriter file = new FileWriter(ACCOUNT_FILE_NAME)) {
            file.write(jsonAccount.toJSONString());
            file.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Parses Student accounts
     * @param account
     * @return JSONObject
     */
    public static JSONObject getStudentAccountJSON(Student account) {
        JSONObject accountDetails = new JSONObject();
        accountDetails.put(ACCOUNT_USERNAME, account.getUsername());
        accountDetails.put(ACCOUNT_PASSWORD, account.getPassword());
        accountDetails.put(ACCOUNT_EMAIL, account.getEmail());
        accountDetails.put(ACCOUNT_DATE_OF_BIRTH, account.getDob().toString());
        accountDetails.put(ACCOUNT_USCID, account.getUSCid());
        accountDetails.put(ACCOUNT_UUID, account.getId().toString());
        accountDetails.put(ACCOUNT_BOOKMARKED, new ArrayList<String>());
        accountDetails.put(ACCOUNT_COMPLETED_QUESTIONS, new ArrayList<String>());
        accountDetails.put(ACCOUNT_IN_PROGRESS_QUESTIONS, new ArrayList<String>());
        accountDetails.put(ACCOUNT_LAST_LOGIN, account.getLastLoggedIn().toString());
        accountDetails.put(ACCOUNT_DAILY, null);
        if(account.getDailyQuestion()!=null)
            accountDetails.put(ACCOUNT_DAILY, account.getDailyQuestion().getId().toString());
        for (int i=0; i < account.getBookmarked().size(); i++)
            ((ArrayList<String>) accountDetails.get(ACCOUNT_BOOKMARKED)).add(account.getBookmarked().get(i).getId().toString());
        for (int i=0; i < account.getCompletedQuestion().size(); i++)
            ((ArrayList<String>) accountDetails.get(ACCOUNT_COMPLETED_QUESTIONS)).add(account.getCompletedQuestion().get(i).getId().toString());
        for (int i=0; i < account.getInProgressQuestion().size(); i++)
            ((ArrayList<String>) accountDetails.get(ACCOUNT_IN_PROGRESS_QUESTIONS)).add(account.getInProgressQuestion().get(i).getId().toString());
        accountDetails.put(ACCOUNT_TAG, account.getAccountTag().toString());
        accountDetails.put(ACCOUNT_MAJOR, account.getMajor());
        accountDetails.put(ACCOUNT_GRADUATION_YEAR, account.getGraduationYear());
        accountDetails.put(ACCOUNT_STREAK, account.getStreak());
        return accountDetails;
    }

    /**
     * Parses Editor accounts
     * @param account
     * @return JSONObject
     */
    public static JSONObject getEditorAccountJSON(Editor account) {
        JSONObject accountDetails = new JSONObject();
        accountDetails.put(ACCOUNT_USERNAME, account.getUsername());
        accountDetails.put(ACCOUNT_PASSWORD, account.getPassword());
        accountDetails.put(ACCOUNT_EMAIL, account.getEmail());
        accountDetails.put(ACCOUNT_DATE_OF_BIRTH, account.getDob().toString());
        accountDetails.put(ACCOUNT_USCID, account.getUSCid());
        accountDetails.put(ACCOUNT_UUID, account.getId().toString());
        accountDetails.put(ACCOUNT_BOOKMARKED, new ArrayList<String>());
        accountDetails.put(ACCOUNT_COMPLETED_QUESTIONS, new ArrayList<String>());
        accountDetails.put(ACCOUNT_IN_PROGRESS_QUESTIONS, new ArrayList<String>());
        accountDetails.put(ACCOUNT_UNPUBLISHED_QUESTIONS, new ArrayList<String>());
        accountDetails.put(ACCOUNT_PUBLISHED_QUESTIONS, new ArrayList<String>());
        accountDetails.put(ACCOUNT_LAST_LOGIN, account.getLastLoggedIn().toString());
        if(account.getDailyQuestion()!=null)
            accountDetails.put(ACCOUNT_DAILY, account.getDailyQuestion().getId().toString());
        for (int i=0; i < account.getBookmarked().size(); i++)
            ((ArrayList<String>) accountDetails.get(ACCOUNT_BOOKMARKED)).add(account.getBookmarked().get(i).getId().toString());
        for (int i=0; i < account.getCompletedQuestion().size(); i++)
            ((ArrayList<String>) accountDetails.get(ACCOUNT_COMPLETED_QUESTIONS)).add(account.getCompletedQuestion().get(i).getId().toString());
        for (int i=0; i < account.getInProgressQuestion().size(); i++)
            ((ArrayList<String>) accountDetails.get(ACCOUNT_IN_PROGRESS_QUESTIONS)).add(account.getInProgressQuestion().get(i).getId().toString());
        accountDetails.put(ACCOUNT_TAG, account.getAccountTag().toString());
        for (int i=0; i < account.getUnpublishedQuestion().size(); i++)
            ((ArrayList<String>) accountDetails.get(ACCOUNT_UNPUBLISHED_QUESTIONS)).add(account.getUnpublishedQuestion().get(i).getId().toString());
        for (int i=0; i < account.getPublishedQuestion().size(); i++)
            ((ArrayList<String>) accountDetails.get(ACCOUNT_PUBLISHED_QUESTIONS)).add(account.getPublishedQuestion().get(i).getId().toString());
        return accountDetails;
    }

    /**
     * Writes the questions to the JSON file
     */
    public static void saveQuestions() {
        QuestionList questionList = QuestionList.getInstance();
        ArrayList<Question> questions = questionList.getQuestions();
        JSONArray jsonQuestions = new JSONArray();

        for (int i=0; i < questions.size(); i++) { 
            jsonQuestions.add(getQuestionJSON(questions.get(i)));
        }

        try( FileWriter file = new FileWriter(QUESTION_FILE_NAME)) {
            file.write(jsonQuestions.toJSONString());
            file.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Parses questions
     * @param question
     * @return JSONObject
     */
    public static JSONObject getQuestionJSON(Question question) {
        JSONObject questionDetails = new JSONObject();
        questionDetails.put(TITLE, question.getTitle());
        questionDetails.put(QUESTION_PROMPT, question.getPrompt());
        questionDetails.put(QUESTION_SIMILAR_QUESTIONS, new ArrayList<String>());
        for (int i = 0; i < question.getSimilarQuestions().size(); i++)
            ((ArrayList<String>) questionDetails.get(QUESTION_SIMILAR_QUESTIONS)).add(question.getSimilarQuestions().get(i).getId().toString());
        questionDetails.put(QUESTION_TIME_COMPLETION, question.getTimeCompletion());
        questionDetails.put(QUESTION_HINTS, new ArrayList<JSONObject>());
        for (int i = 0; i < question.getHints().size(); i++)
            ((ArrayList<String>) questionDetails.get(QUESTION_HINTS)).add(question.getHints().get(i));
        questionDetails.put(QUESTION_SOLUTION, new ArrayList<JSONObject>());
        for (int i = 0; i < question.getMainSolutions().size(); i++)
            ((ArrayList<JSONObject>) questionDetails.get(QUESTION_SOLUTION)).add(getJSONSolutions(question.getMainSolutions().get(i)));
        questionDetails.put(QUESTION_SOLUTIONS, new ArrayList<JSONObject>());
        for (int i = 0; i < question.getSolutions().size(); i++)
            ((ArrayList<JSONObject>) questionDetails.get(QUESTION_SOLUTIONS)).add(getJSONSolutions(question.getSolutions().get(i)));
        questionDetails.put(QUESTION_ID, question.getId().toString());
        questionDetails.put(QUESTION_COURSE, question.getCourse());
        if (question.getDifficulty() != null)
            questionDetails.put(QUESTION_DIFFICULTY, question.getDifficulty().toString());
        else
            questionDetails.put(QUESTION_DIFFICULTY, null);
        questionDetails.put(QUESTION_STATUS, question.getStatus().toString());
        questionDetails.put(QUESTION_AUTHOR, question.getAuthor().getId().toString());
        questionDetails.put(QUESTION_TYPES, new ArrayList<String>());
        for (int i=0; i < question.getTypes().size(); i++)
            ((ArrayList<String>) questionDetails.get(QUESTION_TYPES)).add(question.getTypes().get(i).toString());
        questionDetails.put(COMMENTS, new ArrayList<JSONObject>()); 
        for (int i=0; i < question.getComments().size(); i++)
            ((ArrayList<JSONObject>) questionDetails.get(COMMENTS)).add(getJSONComments(question.getComments().get(i)));
        questionDetails.put(SECTIONS, new ArrayList<JSONObject>());
        for (int i=0; i < question.getSections().size(); i++)
            ((ArrayList<JSONObject>) questionDetails.get(SECTIONS)).add(getJSONSections(question.getSections().get(i)));
        questionDetails.put(QUESTION_DATE, question.getDate().toString());
        return questionDetails;
    }

    /**
     * Parses sections
     * @param section
     * @return JSONObject
     */
    private static JSONObject getJSONSections(Section section) {
        JSONObject sectionDetails = new JSONObject();
        JSONObject sectionMediaDetails = new JSONObject();
        sectionDetails.put(TITLE, section.getTitle());
        sectionDetails.put(CONTENT, section.getContent());
        if(section.getMedia() != null) {
            sectionMediaDetails.put(URL, section.getMedia().getUrl());
            sectionMediaDetails.put(IE, section.getMedia().getPictureExtention());
            sectionMediaDetails.put(VE, section.getMedia().getVideoExtention());
        }
        sectionDetails.put(SECTION_MEDIA, sectionMediaDetails);
        return sectionDetails;
    }

    /**
     * Parses comments
     * @param comment
     * @return JSONObject
     */
    private static JSONObject getJSONComments(Comment comment) {
        JSONObject commentDetails = new JSONObject();
        commentDetails.put(COMMENT_AUTHOR, comment.getWriter().getId().toString());
        commentDetails.put(CONTENT, comment.getContent());
        commentDetails.put(COMMENT_LIKE_COUNT, comment.getLikeCount());
        commentDetails.put(COMMENT_DISLIKE_COUNT, comment.getDislikeCount());
        commentDetails.put(COMMENT_DATE, comment.getDate().toString());
        commentDetails.put(REPLIES, new ArrayList<JSONObject>());
        if (comment.getReplies().size() > 0) {
            for (int i=0; i < comment.getReplies().size(); i++) {
                ((ArrayList<JSONObject>) commentDetails.get(REPLIES)).add(getJSONReplies(comment.getReplies().get(i)));
            }
        }
        return commentDetails;
    }

    /**
     * Parses replies
     * @param reply
     * @return JSONObject
     */
    private static JSONObject getJSONReplies(Comment reply) {
        JSONObject replyDetails = new JSONObject();
        replyDetails.put(COMMENT_AUTHOR, reply.getWriter().getId().toString());
        replyDetails.put(CONTENT, reply.getContent());
        replyDetails.put(COMMENT_LIKE_COUNT, reply.getLikeCount());
        replyDetails.put(COMMENT_DISLIKE_COUNT, reply.getDislikeCount());
        replyDetails.put(COMMENT_DATE, reply.getDate().toString());
        replyDetails.put(REPLIES, new ArrayList<JSONObject>());
        if (reply.getReplies().size() > 0) {
            for (int i=0; i < reply.getReplies().size(); i++) {
                ((ArrayList<JSONObject>) replyDetails.get(REPLIES)).add(getJSONReplies(reply.getReplies().get(i)));
            }
        }
        return replyDetails;
    }

    /**
     * Parses solutions
     * @param solution
     * @return JSONObject
     */
    private static JSONObject getJSONSolutions(Solution solution) {
        JSONObject solutionDetails = new JSONObject();
        solutionDetails.put(TITLE, solution.getTitle());
        solutionDetails.put(SOLUTION_DESCRIPTION, solution.getDescription());
        solutionDetails.put(COMMENTS, new ArrayList<JSONObject>());
        for (int i=0; i < solution.getComments().size(); i++)
            ((ArrayList<JSONObject>) solutionDetails.get(COMMENTS)).add(getJSONComments(solution.getComments().get(i)));
        solutionDetails.put(SECTIONS, new ArrayList<JSONObject>());
        for (int i=0; i < solution.getSections().size(); i++)
            ((ArrayList<JSONObject>) solutionDetails.get(SECTIONS)).add(getJSONSections(solution.getSections().get(i)));
        return solutionDetails;
    }
}