package com.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

/**
 * represents a question in the system 
 * a Question contains metadata such as title, prompt, difficulty,
 * and course, as well as structured content included sections, hints, 
 * comments, and solutions. Questions can also be linked to similar questions 
 * and catagorized by QuestionType.
 * 
 * Each question is assigned a unique identifier (UUID) and may 
 * be associated with an Editor as its author 
 * 
 * @author JackDev934 
 */
public class Question {
    private String title;
    private String prompt;
    private ArrayList<Question> similarQuestions;
    private String timeCompletion;
    private ArrayList<String> hints;
    private ArrayList<Comment> comments;
    private ArrayList<Solution> mainSolutions;
    private ArrayList<Solution> solutions;
    private UUID id;
    private String course;
    private Editor author;
    private LocalDate date;
    private ArrayList<Section> sections;
    private Difficulty difficulty;
    private ArrayList<QuestionType> types;
    private Status status;

    private ArrayList<UUID> similarQuestionsID;
    private UUID authorID;
    
    /**
     * Contructs a new Question with required firelds 
     * 
     * initalizes collections and assigns a new UUID 
     * Questions are created with UNPUBLISHED by defaut 
     *
     * @param title the question title 
     * @param prompt the question prompt
     * @param timeCompletion the estimated time to complete the question
     * @param hints list of hints for the question
     * @param mainSolutions list of main solutions for the question
     * @param author the editor who created the question
     */
    public Question(String title, String prompt, String timeCompletion, ArrayList<String> hints, ArrayList<Solution> mainSolutions, Editor author) {
        this.title = title;
        this.prompt = prompt;
        this.timeCompletion = timeCompletion;
        this.hints = hints;
        this.mainSolutions = mainSolutions;
        this.author = author;
        this.similarQuestions = new ArrayList<>();
        this.comments = new ArrayList<>();
        this.solutions = new ArrayList<>();
        this.id = UUID.randomUUID();
        this.sections = new ArrayList<>();
        this.types = new ArrayList<>();
        this.date = LocalDate.now();
        this.status = Status.UNPUBLISHED; // questions start out as unpublished
    }

    /**
     * contructor is used when loading data from persistence 
     * 
     * @param title the question title 
     * @param prompt the question prompt
     * @param timeCompletion the estimated time to complete the question
     * @param hints list of hints for the question
     * @param similarQuestions list of similar questions
     * @param comments list of comments for the question
     * @param mainSolutions list of main solutions for the question
     * @param solutions list of all solutions for the question
     * @param id the unique identifier for the question
     * @param difficulty the difficulty level of the question
     * @param course the course associated with the question
     * @param status the publication status of the question
     */
    public Question(String title, String prompt, String timeCompletion, ArrayList<String> hints, ArrayList<Question> similarQuestions, ArrayList<Comment> comments, ArrayList<Solution> mainSolutions, ArrayList<Solution> solutions, UUID id, Difficulty difficulty, String course, LocalDate date, Status status) {
        this.title = title;
        this.prompt = prompt;
        this.timeCompletion = timeCompletion;
        this.hints = hints;
        this.similarQuestions = similarQuestions;
        this.comments = comments;
        this.mainSolutions = mainSolutions;
        this.solutions = solutions;
        this.id = id;
        this.course = course;
        this.sections = new ArrayList<>();
        this.types = new ArrayList<>();
        this.difficulty = difficulty;
        this.date = date;
        this.status = status;
    }
    
    /** 
     * returns the lsit of IDs corresponding to similar questions 
     * 
     * @return list of similar questions UUIDs
     */
    public ArrayList<UUID> getSimilarQuestionsID() {
        return this.similarQuestionsID;
    }

    /**
     * Sets author ID for this question 
     * 
     * @param authorID the UUID fo the author 
     */
    public void setAuthorID(UUID authorID) {
        this.authorID = authorID;
    }

    /**
     * returns the author ID of this questions
     * @return the author's UUID 
     */
    public UUID getAuthorID() {
        return this.authorID;
    }

    /**
     * sets the list of similar questions IDs
     * 
     * @param similarQuestionsID the list of UUIDs corresponding to similar questions
     */
    public void setSimilarQuestionsID(ArrayList<UUID> similarQuestionsID) {
        this.similarQuestionsID = similarQuestionsID;
    }

    /**
     * sets the list of similar questions
     * @param similarQuestions the list of similar questions to set for this question
     */
    public void setSimilarQuestions(ArrayList<Question> similarQuestions) {
        this.similarQuestions = similarQuestions;
    }


    //Comments

    /**
     * adds a comment ot the question 
     * 
     * if the comment is null, no action is taken 
     * 
     * @param userID the ID fo teh user adding comment 
     * @param comment the comment to add
     */
    public void addComment(UUID userID, Comment comment) {

        //Ignore null commments so unnecessary data isnt added
        if (comment == null || userID == null) {
            return;
        }

        comments.add(comment);
    }

    /**
     * edits exisiting comment 
     * 
     * if the comment or content is invalid, no changes are made 
     * 
     * @param userID the ID of the user editing the comment 
     * @param content the ew content for the comment 
     * @param comment the comment to edit 
     */
    public void editComment(UUID userID, String content, Comment comment) {

        // only update if content is added in comment
        if (comment == null || content == null || content.trim().isEmpty() || userID == null) { 
            return; 
        }
        
        comment.setContent(content);
    }

    /** 
     * Deletes a comment from the question 
     * 
     * @param userID the ID of the user deleting the comment 
     * @param comment the comment to remove 
     */
    public void deleteComment(UUID userID, Comment comment) {
       
        if (comment == null || userID == null) {
            return;
        }

        comments.remove(comment);
    }

    //Question Type

    /**
     * adds a question type if it is not already present 
     * 
     * @param type the question type to add
     */
    public void addQuestionType(QuestionType type) {
        if (type == null) return; 

        // prevent duplicate question types
        for (int i = 0; i < types.size(); i++) { 
            if (types.get(i) == type) {
                return;
            }
        }

        types.add(type);
    }

    /**
     * removes a question type from the question 
     * 
     * @param type the question type to remove
     */
    public void removeQuestionType(QuestionType type) {
        if (type == null) return;

        for (int i = 0; i < types.size(); i++) { 
            if (types.get(i) == type) {
                types.remove(i);
                return;
            }
        }
        types.remove(type);
    }

    /**
     * checks if the question has a specific type
     * 
     * @param type the question type to check for
     * @return true if the question has the specified type, false otherwise
     */
    public boolean hasQuestionType(QuestionType type) {
        if (type == null) return false; 

        for (int i = 0; i < types.size(); i++) { 
            if (types.get(i) == type) {
                return true;
            }
        }
        return false;
    }

    //Section

    /**
     * adds a section with title and content 
     * @param title the title of the section
     * @param content the content of the section
     */
    public void addSection(String title, String content) {
        if (title == null || content == null) return;
        Section section = new Section(title, content);
        sections.add(section);
    }

    /**
     * adds a section with media only 
     * @param media the media for the section 
     */
    public void addSection(Media media) {
        if (media == null) return;
        Section section = new Section(media);
        sections.add(section);
    }

    /**
     * adds a section with content and media
     * @param content the content of the section
     * @param media the media for the section
     */
    public void addSection(String content, Media media) {
        if (content == null || media == null) return;
        Section section = new Section(content, media);
        sections.add(section);
    }

    /**
     * adds a section with title, content, and media
     * @param title the title of the section
     * @param content the content of the section
     * @param media the media for the section
     */
    public void addSection(String title, String content, Media media) {
        if (title == null || content == null || media == null) return;
        Section section = new Section(title, content, media);
        sections.add(section);
    }

    /**
     * edits an exisiting section by replacing it with a new section object
     * @param section the section to edit, identified by its reference in the sections list. The new content for the section should be included in the provided section object. If the section is not found in the sections list, no changes are made.
     */
    public void editSection(Section section) {

        if (section == null) return; 

        for (int i = 0; i < sections.size(); i++) {
            if (sections.get(i) == section) {
                sections.set( i, section);
                return;
            }
        }
    }

    /**
     * removes a section from the question
     * @param section the section to remove, identified by its reference in the sections list. If the section is not found in the sections list, no changes are made.
     */
    public void removeSection(Section section) {

        if (section == null) return; 

        sections.remove(section);
    }


    //Similar Question

    /**
     * adds a similar question if not already present 
     * 
     * @param question the similar question to add
     */
    public void addSimilarQuestion(Question question) {
        if (question == null) return;

        if (!similarQuestions.contains(question)) {
            similarQuestions.add(question);
        }
    }

    /**
     * removes a similar question
     * @param question the question to remove 
     */
    public void removeSimilarQuestion(Question question) {
        if (question == null) return;

        similarQuestions.remove(question);
    }

    //Hint

    /**
     * adds a hint to the question 
     * 
     * @param hint the hint to add 
     */
    public void addHint(String hint) {
        if (hint == null || hint.trim().isEmpty()) return;
        hints.add(hint);
    }

    /**
     * removes a hint from the question
     * @param hint the hint to remove 
     */
    public void removeHint(String hint) {
        if(hint == null) return; 
        hints.remove(hint);
    }

    // Solution
    /**
     * adds a new solution to the question 
     * @param title the solution title 
     * @param description the solution description 
     */
    public void addSolution(String title, String description) {
        if(title == null || title.isBlank() || description == null || description.isBlank()) return;
        Solution solution = new Solution(title, description);
        if (!solutions.contains(solution)) {
            solutions.add(solution);
        }
    }

    // Getters 

    /**
     * returns main solutions 
     * 
     * @return the list of main solutions
     */
    public ArrayList<Solution> getMainSolutions() {
        return this.mainSolutions;
    }

    /**
     * returns the creation date of the question 
     * @return the date
     */

    public LocalDate getDate() {
        return this.date;
    }

    /**
     * returns the comments on the question
     * 
     * @return list of comments 
     */
    public ArrayList<Comment> getComments() {
        return this.comments;
    }

    /**
     * returns the similar questions 
     * 
     * @return the lsit of similar questions
     */
    public ArrayList<Question> getSimilarQuestions() {
        return this.similarQuestions;
    }

    /**
     * returns the title of the question
     * @return the title 
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * returns the prompt of the questions 
     * 
     * @return the prompt 
     */
    public String getPrompt() {
        return this.prompt;
    }
    
    /**
     * Returns the estimated completion time 
     * 
     * @return the time to complete
     */
    public String getTimeCompletion() {
        return this.timeCompletion;
    }

    /**
     * returns the hints associated with the question 
     * 
     * @return the list of hints 
     */
    public ArrayList<String> getHints() {
        return this.hints;
    }

    /**
     * returns the unique identifier for the question
     * @return the UUID 
     */
    public UUID getId() {
        return this.id;
    }

    /**
     * returns course associated with the question
     * @return the course 
     */
    public String getCourse() {
        return this.course;
    }

    /**
     * returns the author of the question 
     * @return teh author 
     */
    public Editor getAuthor() {
        return this.author;
    }

    /**
     * returns the sections of the question
     * @return the list of sections
     */
    public ArrayList<Section> getSections() {
        return this.sections;
    }

    /**
     * returns the solutions for the question
     * @return the list of solutions
     */
    public ArrayList<Solution> getSolutions() {
        return this.solutions;
    }

    /**
     * returns the question types associated with the question
     * @return the list of question types
     */
    public ArrayList<QuestionType> getTypes() { 
        return this.types;
    }

    /**
     * returns the publication status of the question
     * @return the status
     */
    public Status getStatus() { 
        return this.status; 
    }

    /**
     * returns the difficulty level of the question
     * @return the difficulty
     */
    public Difficulty getDifficulty() {
        return this.difficulty;
    }

    //Setters 
 
    /**
     * sets author of the question 
     * @param author the new author 
     */
    public void setAuthor(Editor author) {
        if (author == null) return;
        this.author = author;
    }

    /**
     * sets the title of the question
     * @param title the new title 
     */
    public void setTitle(String title) {
        if (title != null){
            this.title = title;
        }
    }
    
    /**
     * sets the prompt of the question
     * @param prompt the new prompt
     */
    public void setPrompt(String prompt) {
        if (prompt != null){
            this.prompt = prompt;
        }
    }

    /**
     * sets the estimated time to complete the question
      * @param timeCompletion the new time completion
     */
    public void setTimeCompletion(String timeCompletion) {
        if (timeCompletion != null){
            this.timeCompletion = timeCompletion;
        }
    }

    /**
     * sets the course associated with the question
     * @param course the new course
     */
    public void setCourse(String course) {
        if (course != null){
            this.course = course;
        }
    }

    /**
     * sets the difficulty level of the question
     * @param difficulty the new difficulty
     */

    public void setDifficulty(Difficulty difficulty) {
        if (difficulty != null){
            this.difficulty = difficulty;
        }
    }

    /**
     * sets the publication status of the question
     * @param status the new status
     */
    public void setStatus(Status status) {
        if (status != null){
            this.status = status;
        }
    }

    /**
     * sets the date of the question
     * @param date the new date
     */
    public void setDate(LocalDate date) {
        
        //helpful if future tests need to restore data
        if (date != null){
            this.date = date;
        }
    }

    /**
     * returns a string representation of the question 
     * 
     * @return a string containing the title and prompt
     */
    @Override
    public String toString() {
        return title + " = " + prompt;
    }
}