package com.model;

import java.util.ArrayList;
import java.util.UUID;

/**
 * represents the singleton list of all questions in the system
 * 
 * class manages the storage, retrival, and persistance of
 * Question objects. It proves methods for accessing all questions, 
 * filetering by type, retriving by ID, and maintaining the collection 
 * 
 * follows the Singleton design pattern to ensure only one 
 * instance of the question list exists during runtime 
 * 
 * Question data is initaially loaded from persistent storage using 
 * DataLoader and sved using DataWriter 
 * 
 * @author Jackdev934
 */
public class QuestionList {
    private static QuestionList questionList;
    private ArrayList<Question> questions;

    /**
     * Constructs the QuestionList and loads question from storage 
     * 
     * If no questions are found, an empty list is created to prevent 
     * null reference issues 
     */
    private QuestionList() {

        questions = DataLoader.getQuestions();

        if (questions == null) {
            questions = new ArrayList<Question>();
        }
    }

    /**
     * Returns the Singleton instance of the QuestionList 
     * 
     * If the instance does not exist, it is created 
     * 
     * @return the singleton QuestionList 
     */
    public static QuestionList getInstance() {
        if (questionList == null) {
            questionList = new QuestionList();
        }
        return questionList;
    }
    
    /**
     * Returns all questions in the system 
     *
     * @return the list of all questions
     */
    public ArrayList<Question> getQuestions() {
        return questions;
    }

    public ArrayList<Question> getQuestions(String search) {
        ArrayList<Question> filteredQuestions = new ArrayList<Question>();
        if (search.isEmpty() || search == null) return filteredQuestions;
        for (Question question: questions) 
            if (question != null && question.getTitle().toLowerCase().contains(search.toLowerCase()))
                filteredQuestions.add(question);
        return filteredQuestions;
    }
    /**
     * Returns all questions that match a given type 
     * 
     * if provided type is null , an empty list is returned 
     * 
     * @param type the type of questions to filter by 
     * @return a list of questions that match the given type, or an empty list if type is null
     */
    public ArrayList<Question> getQuestions(QuestionType type) {
        ArrayList<Question> filteredQuestions = new ArrayList<Question>();

        /*
        if no type gave, return empty list instead of returning 
        all questions or crashing
        */
        if (type == null) {
            return filteredQuestions;
        }

        // Loop through questions and keeps ones that have given type
        for( Question question : questions) {
            if (question != null && question.hasQuestionType(type)) {
                filteredQuestions.add(question);
            }
        }

        return filteredQuestions;
    }

    /**
     * Retrives a question by its unique indentifier (UUID)
     * 
     * if ID is null, or no matching question is ofund, 
     * this method returns null 
     * 
     * @param id the UUID of the question 
     * @return the matching Question, or null if not found 
     */
    public Question getQuestion(UUID id) { 
        // Helper method to find question by UUID 
        // Usefule for facade, UI nav, and debugging
        if (id == null) {
            return null;
        }

        for (Question question : questions) {
            if (question != null && question.getId().equals(id)) {
                return question;
            }
        }

        return null;
    }

    /**
     * adds question to the list 
     * 
     * if question is null, no action is taken 
     * when added, the question is moved from the author's unpublished 
     * list to their published 
     * 
     * @param question the question to add
     */
    public void addQuestion(Question question) {
        //prevent null questions from being added
        if (question == null || questions.contains(question)) {
            return;
        }
        questions.add(question);
        question.getAuthor().removeFromUnpublished(question);
        question.getAuthor().addToPublished(question);
    }


    /**
     * Removes a question from the list 
     * 
     * If the question is null,, no action is taken 
     * 
     * @param question the question to remove
     */
    public void removeQuestion(Question question) {
        if (question == null) {
            return;
        }
        questions.remove(question);

    }

    /**
     * Saves all questions to persist storage
     * 
     * method delgates the saving process to DataWriter 
     * 
     * @return true id saving was successful, false if error occurred
     */
    public boolean save() {
        try {
            // let QuestionList delegate saving to DataWriter, but not editing
            DataWriter.saveQuestions();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Returns a random question from the list of questions.
     * 
     * @return a randomly selected Question, or null if the list is empty
     */
    public Question getRandomQuestion() {
        if (questions == null || questions.isEmpty()) return null;
        return questions.get((int)(Math.random() * questions.size()));
    }

}