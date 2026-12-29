package com.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

/**
 * Represents an Editor account int the system .
 * 
 * Editor can: 
 * Create questions (intially unpublished) 
 * Edit question details (title, prompt, difficulty, etc.)
 * Manage published and unpublished questions 
 * Approve questions (if they have admin permissions)
 * 
 * @author Jackdev934
 */
public class Editor extends Account {

    private ArrayList<Question> unpublishedQuestion;
    private ArrayList<Question> publishedQuestion;

    // ID lists for JSON storage / rebuilding links
    private ArrayList<UUID> unpublishedQuestionsID;
    private ArrayList<UUID> publishedQuestionsID;

    /**
    * Contructs a new editor with minimal required info 
    * default placeholder values are used for inheritied account fields 
    * 
    * @param username the editor's username
    * @param password the editor's password 
    */
    public Editor(String username, String password, LocalDate dob, String email, String USCid) {
        // placeholder values to call Account constructor
        super(username, password, dob, email, USCid);

        this.unpublishedQuestion = new ArrayList<>();
        this.publishedQuestion = new ArrayList<>();

        this.unpublishedQuestionsID = new ArrayList<>();
        this.publishedQuestionsID = new ArrayList<>();

        setAccountTag(Permission.EDITOR);
    }

    /**
     * Recontructs an Editor from teh stored data (used fro laoding from JSON)
     * 
     * @param username the editor's username
     * @param password the editor's password
     * @param dob the editor's date of birth
     * @param email the editor's email
     * @param USCid the editor's USC id
     * @param id the editor's unique ID
     * @param lastLoggedIn the editor's last login date
     * @param accountTag the editor's permission level (should be EDITOR or ADMIN)
     */
    public Editor(String username, String password, LocalDate dob, String email, String USCid,
                  UUID id, LocalDate lastLoggedIn, Permission accountTag) {

        super(username, password, dob, email, USCid, id, lastLoggedIn, accountTag);

        this.unpublishedQuestion = new ArrayList<>();
        this.publishedQuestion = new ArrayList<>();

        this.unpublishedQuestionsID = new ArrayList<>();
        this.publishedQuestionsID = new ArrayList<>();
    }

    /**
     * Ensures all internal lists are initialized to prevent 
     * null pointer issues 
     */
    private void initLists() {
        if (unpublishedQuestion == null) unpublishedQuestion = new ArrayList<>();
        if (publishedQuestion == null) publishedQuestion = new ArrayList<>();
        if (unpublishedQuestionsID == null) unpublishedQuestionsID = new ArrayList<>();
        if (publishedQuestionsID == null) publishedQuestionsID = new ArrayList<>();
    }

    /**
     * sets the list of published questions IDs
     * @param publishedQuestionsID List of UUIDs for published questions
     */
    public void setPublishedQuestionsID(ArrayList<UUID> publishedQuestionsID) {
        this.publishedQuestionsID = (publishedQuestionsID == null) ? new ArrayList<>() : publishedQuestionsID;
    }

    /**
     * sets the list of unpublished questions IDs
     * @param unpublishedQuestionsID List of UUIDs for unpublished questions
     */ 
    public void setUnpublishedQuestionsID(ArrayList<UUID> unpublishedQuestionsID) {
        this.unpublishedQuestionsID = (unpublishedQuestionsID == null) ? new ArrayList<>() : unpublishedQuestionsID;
    }

    /**
     * Returns the list of published question IDs for this editor.
     * @return List of UUIDs for published questions
     */
    public ArrayList<UUID> getPublishedQuestionsID() {
        initLists();
        return this.publishedQuestionsID;
    }

    /**
     * Returns the list of unpublished question IDs for this editor.
     * @return List of UUIDs for unpublished questions
     */
    public ArrayList<UUID> getUnpublishedQuestionsID() {
        initLists();
        return this.unpublishedQuestionsID;
    }

    /**
     * Returns unpublished questions list.
     * @return List of unpublished questions
     */
    public ArrayList<Question> getUnpublishedQuestion() {
        initLists();
        return unpublishedQuestion;
    }

    /**
     * Returns published questions list.
     * @return List of published questions
     */
    public ArrayList<Question> getPublishedQuestion() {
        initLists();
        return publishedQuestion;
    }

    /**
     * Updates the unpublised question list 
     * 
     * @param unpublishedQuestion new list of unpublished questions 
     */
    public void setUnpublishedQuestion(ArrayList<Question> unpublishedQuestion) {
        this.unpublishedQuestion = (unpublishedQuestion == null) ? new ArrayList<>() : unpublishedQuestion;
        initLists();
    }

    /**
     * Updates the published question list
     * @param publishedQuestion new list of published questions
     */
    public void setPublishedQuestion(ArrayList<Question> publishedQuestion) {
        this.publishedQuestion = (publishedQuestion == null) ? new ArrayList<>() : publishedQuestion;
        initLists();
    }

    /**
     * Edits a title for a question.
     * 
     * @param question the question to edit
     * @param title the new title for the question
     */
    public void editTitle(Question question, String title) {
        if (question == null) return;
        if (title == null || title.trim().isEmpty()) return;
        question.setTitle(title);
    }

    /**
     * Edits a prompt for a question.
     * 
     * @param question the question to edit
     * @param prompt the new prompt for the question
     */
    public void editPrompt(Question question, String prompt) {
        if (question == null) return;
        if (prompt == null || prompt.trim().isEmpty()) return;
        question.setPrompt(prompt);
    }

    /**
     * Creates a new question draft and adds it to unpublished list.
     * 
     * @param title the title of the question
     * @param prompt the prompt of the question
     * @param timeCompletion the expected time to complete the question
     * @param hints the list of hints for the question
     * @param solutions the list of solutions for the question
     * @return the created question, or null if title/prompt are invalid
     */
    @Override
    public Question createQuestion(String title, String prompt, String timeCompletion,
                                   ArrayList<String> hints, ArrayList<Solution> solutions) {

        initLists();

        if (title == null || title.trim().isEmpty()) return null;
        if (prompt == null || prompt.trim().isEmpty()) return null;
        if (hints == null) hints = new ArrayList<>();

        Question q = new Question(title, prompt, timeCompletion, hints, solutions, this);

        q.setAuthor(this);
        q.setStatus(Status.UNPUBLISHED);

        addToUnpublished(q);

        // keep UUID list in sync for persistence
        UUID qid = q.getId();
        if (qid != null && !unpublishedQuestionsID.contains(qid)) {
            unpublishedQuestionsID.add(qid);
        }

        return q;
    }

    /**
     * Adds a question to unpublished list.
     * 
     * @param question the question to add
     */
    public void addToUnpublished(Question question) {
        if (question == null) return;
        initLists();
        if (!unpublishedQuestion.contains(question)) {
            unpublishedQuestion.add(question);
        }
    }

    /**
     * Removes a question from unpublished list.
     * @param question the question to remove
     */
    public void removeFromUnpublished(Question question) {
        if (question == null) return;
        initLists();
        if (unpublishedQuestion.contains(question))
            unpublishedQuestion.remove(question);
    }

    /**
     * Adds a question to published list.
     * @param question the question to add
     */
    public void addToPublished(Question question) {
        if (question == null) return;
        initLists();
        if (!publishedQuestion.contains(question)) {
            publishedQuestion.add(question);
        }
    }

    /**
     * Removes a question from published list.
     * @param question the question to remove
     */
    public void removeFromPublished(Question question) {
        if (question == null) return;
        initLists();
        if (publishedQuestion.contains(question))
            publishedQuestion.remove(question);
    }

    /**
     * Adds a solution to a question.
     * @param question the question to add the solution to
     * @param solution the solution to add
     */
    public void addSolution(Question question, Solution solution) {
        if (question == null || solution == null) return;

        ArrayList<Solution> list = question.getSolutions();
        if (list == null) return;

        if (!list.contains(solution)) {
            list.add(solution);
        }
    }

    /**
     * Approves a question for publishing.
     * @param question the question to approve
     * @return true if the question was approved, false otherwise

     */
    @Override
    public boolean approveQuestion(Question question) {
        if (question == null) return false;

        initLists();
        if(getAccountTag() != Permission.ADMIN) return false;
        //unpublishedQuestion.remove(question);
        //addToPublished(question);
        //question.setStatus(Status.PUBLISHED);

        // sync UUID lists
        UUID qid = question.getId();
        if (qid != null) {
            unpublishedQuestionsID.remove(qid);
            if (!publishedQuestionsID.contains(qid)) {
                publishedQuestionsID.add(qid);
            }
        }

        return true;
    }

    /**
     * Approves an editor request.
     * @return true if the request was approved, false otherwise
     */
    public boolean approveRequest(Account account) {
       if (isAdmin(this.getAccountTag())) {
        account.setAccountTag(Permission.EDITOR);
        return true;
       }
       return false;
    }

    /**
     * Edits a question's difficulty.
     * @param question the question to edit
     * @param difficulty the new difficulty level
     */
    public void editDifficulty(Question question, Difficulty difficulty) {
        if (question == null || difficulty == null) return;
        question.setDifficulty(difficulty);
    }

    public void editDifficulty(Question question) { /* implement later */ }

    /**
     * Edits similar questions list.
     * @param question the question to edit
     * @param similar the new list of similar questions
     */
    public void editSimilarQuestions(Question question, ArrayList<Question> similar) {
        if (question == null || similar == null) return;
        for (Question q : similar) {
            if (q != null) question.addSimilarQuestion(q);
        }
    }

    /**
     * Checks if the given permission is ADMIN
     * 
     * @param accounTag the permission level
     * @return true if the permission is ADMIN, false otherwise
     */
    private boolean isAdmin(Permission accountTag) {
        return getAccountTag() == Permission.ADMIN;
    }

}