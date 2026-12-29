package com.model;

import java.util.ArrayList;

/**
     * Acts as main facade for the application 
     * 
     * class serves as central point of intersaction bwtween UI 
     * and undelying system logic. It manages user sessions, delages 
     * actions to Account and QuestionLiszt, and ensures data is 
     * saved appropriently 
     * 
     * the Application class follows design pattern by simplifyinh interactions 
     * with multiple subsystems such as account managemnet and question management 
     * 
     * It also tracks the surrent session state, including the logged-in user 
     * and currently opened question. 
     * 
     * @author Jackdev934
     */

public class Application {

    private static Application application; // singleton instance

    private AccountList userList;
    private QuestionList questionList;
    private Account currentUser; // Tracking who is logged in (current session)
    private Question currentQuestion;
    private Solution currentSolution;
    private static Application application1;
    private Question dailyQuestion;

    /**
     * contructs a new Application instance 
     * 
     * this initilaizes the singleton instance of AccountList
     * and QuestionList, and resets the session state so that no 
     * user or question is surrently active.
     */

    private Application() {

        //gets the singletons once
        userList = AccountList.getInstance();
        questionList = QuestionList.getInstance();

        //Track Session State
        currentUser = null; 
        currentQuestion = null;
    }

    public static Application getInstance() {
        if (application == null) {
            application = new Application();
        }
        return application;
    }

    /**
     * Saves the current user to persistent storage 
     * 
     * User is first removed from the account list to prevent duplicate entries
     * then readded and saved through AccountList 
     * If no user is logged in, this method does nothing.
     */
    private void saveCurrentUser() { 
        if(currentUser == null) return; 
        userList.removeAccount(currentUser); //remove first, prevents duplicates
        userList.save(currentUser); //save add back and writes JSON through DataWriter
    }

    private void saveCurrentQuestion() {
        if (currentQuestion == null) return;
        questionList.removeQuestion(currentQuestion); //remove first, prevents duplicates
        questionList.addQuestion(currentQuestion); //add back updated question
        questionList.save(); // writes JSON through DataWriter
    }

    /** saves all questions to peristnet storage 
     * 
     * delegates saving responsibility of QuestionList
     */
    public void saveQuestions() {
        questionList.save(); // writes JSON through DataWriter
    }


    /** Checks whether a user is currently logged in 
     * @return true if a user is logged in, false otherwise 
    */
    public boolean isLoggedIn() {
        return currentUser != null;
    }

    /**
     * Set the currently opened question
     * 
     * @retrun the current Account, or null if no user logged in 
     */
    public Account getCurrentUser() {
        return currentUser;
    }

    /**
     * Sets the currently opened question 
     * 
     * @param question the question to open 
     */
    public void openQuestion(Question question) {
    currentQuestion = question;

    if (currentUser != null) {
        currentUser.updateStreak(java.time.LocalDate.now());
    }
}
    public void closeQuestion() {
        questionList.addQuestion(currentQuestion);
        currentQuestion = null;
        saveQuestions();
    }

    /**
     * Sets the currently opened solution
     * @param solution the solution to open
     */
    public void openSolution(Solution solution) {
        currentSolution = solution;
    }

    /**
     * Closes the currently opened solution, clearing session state
     */
    public void closeSolution() {
        currentSolution = null;
    }

    /** 
     * Returns the currently opne question 
     * @return the currently opened question, or null if no question is open
     */
    public Question getCurrentQuestion() { 
        return currentQuestion;
    }

    /**
     * returns the currently opened solution
     * @return
     */
    public Solution getCurrentSolution() {
        return currentSolution;
    }


    /** 
     * creates a new question through the application facade
     * 
     * provides the UI wiht a simplified interface for question 
     * creation, delegates permission chacking and object contruction to the current logged-in
     * user, then coordinates soriting and saving the question 
     * through the question list subsystem 
     * 
     * @param title the title of the question
     * @param prompt the prompt of the question
     * @param timeCompletion the estimated time to complete the question
     * @param hints the list of hints for the question
     * @param solutions the list of solutions for the question
     * @return true if question creation successful, false if user not logged in or creation fails
    */
    public boolean createQuestion(String title, String prompt, String timeCompletion, ArrayList<String> hints, ArrayList<Solution> solutions){
        if (!isLoggedIn()) return false;

        Question createdQuestion = currentUser.createQuestion(title, prompt, timeCompletion, hints, solutions);
        if (createdQuestion == null) return false;

        currentQuestion = createdQuestion;
        questionList.addQuestion(createdQuestion);
        saveQuestions();

        return true;
    }

    /** 
     * Approves question through application facade 
     * 
     * method hides approval details from the UI by delegating approval 
     * behavior to currently logged-in user. If approval succeeds, teh updated question 
     * state is saved through the question list subsystems
     * 
     * @param question the question to approve
     * @return true if approval successful, false if user not logged in, question is null 
     */
    public boolean approveQuestion(Question question) {
        if (!isLoggedIn() || question == null) return false;

        if (!currentUser.approveQuestion(question)) return false;

        questionList.addQuestion(question);
        return true;
    }

    /**
     * Creates a new student account and logs user in 
     * 
     * @param username the username for the account 
     * @param password the password for the account
     * @param email the email for the account
     * @param dob the date of birth for the account, in format "dd-MM-yyyy"
     * @param USCid the USC id for the account
     * @return true if account creation successful, false otherwise
     */
    public boolean createAccount(String username, String password, String email, String dob, String USCid) {
        // Creates student
        currentUser = userList.createAccount(username, password, email, dob, USCid);
        return (currentUser != null);
    }

    /**
     * Logs a user into the system 
     * 
     * @param username the username
     * @param password the password
     * @return true if login successful, false otherwise
     */
    public boolean login(String username, String password) {
        currentUser = userList.getAccount(username, password);
        return currentUser != null;
    }

    /** 
     * Logs the current user out of the system 
     * 
     * current user's data is saved before cleariung session state 
     * 
     * @return true if logout successful, false if no user currently logged in
     */
    public boolean logout() {
    try {
        if (currentUser != null) {
            saveCurrentUser();
        }

        if (currentQuestion != null) {
            saveCurrentQuestion();
        }
        } catch (Exception e) {
             e.printStackTrace();
        } finally {
            currentUser = null;
            currentQuestion = null;
        }

        return true;
    }
    /**
     * Adds a question to the user's bookmarked list 
     * 
     * @param question question to bookmark
     */
    public void addToBookmarked(Question question) {

        if(!isLoggedIn()) return;
        currentUser.addBookmarked(question);
    }

    /**
     * Removes a question from the user's bookmarked list
     * @param question question to remove from bookmarks
     */
    public void removeFromBookmarked(Question question) {
        if (!isLoggedIn()) return;

        currentUser.removeBookmarked(question);
    }

    /**
     * Adds question to current users completed list 
     * 
     * @param question th completed question
     */
    public void addToCompleted(Question question) {

        if (!isLoggedIn()) return;

        currentUser.addCompleted(question);
    }

    /**
     * Removes a question from the user's completed list
     * @param question the question to remove
     */
    public void removeFromCompleted(Question question) {

        if (!isLoggedIn()) return;

        currentUser.removeCompleted(question);  
    }

    /**
     * Adds a question to the current user's in-progress list
     * @param question the in-progress question
     */
    public void addToInProgress(Question question) {

        if (!isLoggedIn()) return;

        currentUser.addInProgress(question);     
    }

    /**
     * Removes a question from the current user's in-progress list
     * 
     * @param question the question to remove 
     */
    public void removeFromInProgress(Question question) {

        if (!isLoggedIn()) return;

        currentUser.removeInProgress(question);  
    }

    /**
     * adds a comment to a question
     * @param question the question to comment on 
     * @param content the content of comment 
     */
    public void addComment(Question question, String content){
        if (!isLoggedIn()) return;
        //if (isBlank(content)) return;

        currentUser.addComment(question, content); // Delegates to Account for adding comment
    }

    /**
     * adds a comment to a solution
     * @param solution the solution to comment on
     * @param content the content of the comment
     */
    public void addComment(Solution solution, String content){
        if (!isLoggedIn()) return;
        //if (isBlank(content)) return;

        solution.addComment(currentUser, content);
        saveQuestions();
    }

    /**
     * removes a comment from question
     * @param question the question containing the comment 
     * @param comment the comment to remove
     */
    public void removeComment(Question question, Comment comment){

        if (!isLoggedIn()) return;

        currentUser.deleteComment(question, comment);

        saveQuestions();
    }

    /**
     * replies to an existing comment 
     * @param parent the parent comment
     * @param content the reply content
     */
    public void replyToComment(Comment parent, String content) {
        if (!isLoggedIn()) return;
        if (parent == null) return;

        parent.addReply(currentUser, content);
        saveQuestions();
    }

    /**
     * Allows the current user to request editor privileges
     * @return true if user is logged in and request successful, false otherwise
     */
    public boolean requestEditor() { 
        return true;
    }

    /**
     * returns all questions in the system 
     * @return a list fo all questions
     */
    public ArrayList<Question> findQuestion() {

        // UI get question through facade without touching QuestionList directly
        return questionList.getQuestions();
    }

    /**
     * Returns all questions matching a specific type
     * @param type the type fo question to filter by
     * @return a list of questions matching the specified type, or an empty list if type is null
     */
    public ArrayList<Question> findQuestion(QuestionType type){
        if (type == null) return new ArrayList<>();
        return questionList.getQuestions(type);
    }

    public ArrayList<Question> findQuestion(String string) {
        if(string == null || string.trim().isEmpty()) return new ArrayList<>();
        return questionList.getQuestions(string);
    }

    /**
     * submits a question through the current user
     * 
     * keeps the application class acting as a facade 
     * while delegating submission logic to Account
     * 
     * @param questions the question to submit
     */
    public void submitQuestion(Question question) {
        if (!isLoggedIn() || question == null) return;
        questionList.addQuestion(question);
        questionList.save();
    }
    public void initializeLeaderboard() {
        Leaderboard leaderboard = Leaderboard.getInstance();
        for (Account account : userList.getAccounts()) {
            if (leaderboard.getStudents().contains(account)) continue;
            if (account.getAccountTag() == Permission.STUDENT) {
                leaderboard.addStudent((Student) account);
                System.out.println(account + " added to leaderboard");
            }
        }
    }

    /**
    * Returns the daily question for the current session.
    * If no daily question has been set yet, a random question
    * is selected from the QuestionList and stored.
    *
    * @return the daily Question for this session
    */
    public Question getDailyQuestion() {
        if (dailyQuestion == null) {
            dailyQuestion = QuestionList.getInstance().getRandomQuestion();
        }
        return dailyQuestion;
    }
}