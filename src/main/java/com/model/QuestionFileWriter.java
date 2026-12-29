package com.model;

import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 * Writes a Question object and its related data to a formatted text file.
 *
 * This class exports question details such as title, prompt, estimated time,
 * course, difficulty, status, date, author, hints, and solutions.
 *
 * All methods in this class are static utility methods.
 *
 * @author Alec Williams
 */
public class QuestionFileWriter {

     /**
     * Writes the given question to the specified file.
     *
     * @param question the question to export
     * @param fileName the name of the file to write to
     * @return true if the question was written successfully, false otherwise
     */
    public static boolean writeQuestionToFile(Question question, String fileName) {
       
        if (question == null || fileName == null || fileName.trim().isEmpty()) {
            return false;
        }

        try {
            FileWriter writer = new FileWriter(fileName);

            writer.write("========================================\n");
            writer.write("QUESTION EXPORT\n");
            writer.write("========================================\n\n");

            writer.write("Title: " + safeValue(question.getTitle()) + "\n");
            writer.write("Prompt: " + safeValue(question.getPrompt()) + "\n");
            writer.write("Estimated Time: " + safeValue(question.getTimeCompletion()) + "\n");
            writer.write("Course: " + safeValue(question.getCourse()) + "\n");
            writer.write("Difficulty: " + safeValue(question.getDifficulty()) + "\n");
            writer.write("Status: " + safeValue(question.getStatus()) + "\n");
            writer.write("Date: " + formatDate(question) + "\n");

            if (question.getAuthor() != null) {
                writer.write("Author: " + safeValue(question.getAuthor().getUsername()) + "\n");
            } else {
                writer.write("Author: None\n");
            }

            writer.write("\n----------------------------------------\n");
            writer.write("HINTS\n");
            writer.write("----------------------------------------\n");
            writeHints(writer, question.getHints());

            writer.write("\n----------------------------------------\n");
            writer.write("MAIN SOLUTIONS\n");
            writer.write("----------------------------------------\n");
            writeSolutions(writer, question.getMainSolutions());

            writer.write("\n----------------------------------------\n");
            writer.write("ADDITIONAL SOLUTIONS\n");
            writer.write("----------------------------------------\n");
            writeSolutions(writer, question.getSolutions());

            writer.write("\nQuestion ID: " + question.getId() + "\n");

            writer.close();
            return true;

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Writes the list of hints to the file.
     *
     * @param writer the FileWriter used to write output
     * @param hints the list of hints to write
     * @throws IOException if an error occurs while writing
     */
    private static void writeHints(FileWriter writer, ArrayList<String> hints) throws IOException {
        if (hints == null || hints.isEmpty()) {
            writer.write("No hints available.\n");
            return;
        }

        for (int i = 0; i < hints.size(); i++) {
            writer.write((i + 1) + ". " + safeValue(hints.get(i)) + "\n");
        }
    }


    /**
     * Writes the list of solutions to the file.
     *
     * @param writer the FileWriter used to write output
     * @param solutions the list of solutions to write
     * @throws IOException if an error occurs while writing
     */
    private static void writeSolutions(FileWriter writer, ArrayList<Solution> solutions) throws IOException {
        if (solutions == null || solutions.isEmpty()) {
            writer.write("No solutions available.\n");
            return;
        }

        for (int i = 0; i < solutions.size(); i++) {
            Solution solution = solutions.get(i);

            writer.write("Solution " + (i + 1) + ":\n");

            if (solution == null) {
                writer.write("No solution data.\n\n");
                continue;
            }

            writer.write("Title: " + safeValue(solution.getTitle()) + "\n");
            writer.write("Description: " + safeValue(solution.getDescription()) + "\n\n");
        }
    }

    /**
     * Converts a value to a safe display string.
     *
     * @param value the value to convert
     * @return the string form of the value, or "None" if the value is null
     */
    private static String safeValue(Object value) {
        return value == null ? "None" : value.toString();
    }

    /**
     * Formats the date of the given question.
     *
     * @param question the question whose date is being formatted
     * @return the formatted date as MM/dd/yyyy, or "None" if no date exists
     */
    private static String formatDate(Question question) {
        if (question.getDate() == null) {
            return "None";
        }
        return question.getDate().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
    }
}