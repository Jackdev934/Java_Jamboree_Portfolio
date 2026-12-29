package com.model;

import java.util.ArrayList;

public class TestFileWriter {
    public static void main(String[] args) {

        ArrayList<Question> questions = DataLoader.getQuestions();

        if (questions == null || questions.isEmpty()) {
            System.out.println("No questions found.");
            return;
        }

        //every question in JSON
        for (Question question : questions) {
            if (question != null && question.getId() != null) {
                String fileName = "question_" + question.getId() + ".txt";
                boolean success = QuestionFileWriter.writeQuestionToFile(question, fileName);
                System.out.println("Created " + fileName + ": " + success);
            }
        }

        // for single question
        // Question question = questions.get(0);
        // boolean success = QuestionFileWriter.writeQuestionToFile(question, "test_output.txt");

        // System.out.println("File created: " + success);
    }
}