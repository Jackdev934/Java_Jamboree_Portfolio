package com.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

/**
 * Represents a user account in system
 * 
 * An accoun sores personal info such as username, pass, 
 * dob, emal, USC ID, and account ID. Also manages the user's
 * bookmarked, completed, and in-progress questions. Provides methods
 * 
 * Account supports actions like commenting on question and solutions
 * submitting solutions, and creating questions depending on permissions (account type) 
 * 
 * newly created accounts are made as student 
 * 
 * @author Jackdev934
 */
public class Account {

    private String username;
    private String password;
    private LocalDate dob;
    private String email;
    private String USCid;
    private UUID id;
    protected LocalDate lastLoggedIn;
    private Question dailyQuestion;
    private ArrayList<Question> bookmarked;
    private ArrayList<Question> completedQuestions;
    private ArrayList<Question> inProgressQuestions;
    private LocalDate dailyQuestionDate;

    private ArrayList<UUID> bookmarkedID;
    private ArrayList<UUID> completedQuestionsID;
    private ArrayList<UUID> inProgressQuestionsID;
    private UUID dailyQuestionID;

    private Permission accountTag;

    /**
     * Contruction of new account with given user info
     * 
     * new unique ID is generated automaticallt, all tracking lists are initialized
     * account is assigned the defualt permission level (student) 
     * 
     * @param username the username of account
     * @param password the password of account
     * @param dob the date of birth of account
     * @param email the email of account
     * @param USCid the USC ID of account
     */
     
    public Account(String username, String password, LocalDate dob, String email, String USCid) {
        this.username = username;
        this.password = password;
        this.dob = dob;
        this.email = email;
        this.USCid = USCid;
        this.id = UUID.randomUUID();
        this.lastLoggedIn = LocalDate.now();
        this.dailyQuestion = null;
        initLists();
        this.accountTag = Permission.STUDENT;
        this.dailyQuestionDate = null;
    }

    /**
     * recontruction of exisiting accout form stored data 
     * 
     * useful when loading account from persistent storage
     * accepts ecisiting account ID and permission level
     * 
     * @param username the username of account
     * @param password the password of account
     * @param dob the date of birth of account
     * @param email the email of account
     * @param USCid the USC ID of account
     * @param id the unique ID of account
     * @param accountTag the permission level of account
     */
    public Account(String username, String password, LocalDate dob, String email, String USCid,
                   UUID id, LocalDate lastLoggedIn, Permission accountTag) {
        this.username = username;
        this.password = password;
        this.dob = dob;
        this.email = email;
        this.USCid = USCid;
        this.id = id;
        initLists();
        this.lastLoggedIn = lastLoggedIn;
        this.accountTag = accountTag;
        this.dailyQuestionDate = null;
    }

    /**
     * sets list of bookmarked question IDs
     * @param bookmarkedID the list of bookmarked question IDs
     */
    public void setBookmarkedID(ArrayList<UUID> bookmarkedID) {this.bookmarkedID = bookmarkedID;}

    /**
     * Returns list of bookmarked questions IDs
     * @return the bookmarked question IDs
     */
    public ArrayList<UUID> getBookmarkedID() {return this.bookmarkedID;}


    /**
     * Sets list of completed question IDs
     * @param completedQuestionsID list of completed question IDs
     */
    public void setCompletedQuestionsID(ArrayList<UUID> completedQuestionsID) {this.completedQuestionsID = completedQuestionsID;}

    /**
     * returns list of completed questions IDs
     * @return completed question IDs
     */
    public ArrayList<UUID> getCompletedQuestionsID() {return this.completedQuestionsID;}

    /**
     * set list of in-progress question IDs
     * @param inProgressQuestionsID list of in-progress question IDs
     */
    public void setInProgressQuestionID(ArrayList<UUID> inProgressQuestionsID) {this.inProgressQuestionsID = inProgressQuestionsID;}

    /**
     * returns list of in-progress question IDs
     * @return in-progress question IDs
     */
    public ArrayList<UUID> getInProgressQuestionsID() {return this.inProgressQuestionsID;}

    /**
     * Initializes all question-tracking lists for account
     * includes both object list and UUID list used 
     * for bookmmarked, completed, adn in-progress questions
     */
    private void initLists() {

        this.bookmarked = new ArrayList<>();
        this.completedQuestions = new ArrayList<>();
        this.inProgressQuestions = new ArrayList<>();

        this.bookmarkedID = new ArrayList<>();
        this.completedQuestionsID = new ArrayList<>();
        this.inProgressQuestionsID = new ArrayList<>();
    }

    /**
     * Returns username.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Returns password.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Returns date of birth.
     */
    public LocalDate getDob() {
        return dob;
    }

    /**
     * Returns email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Returns USC ID.
     */
    public String getUSCid() {
        return USCid;
    }

    /**
     * Returns UUID.
     */
    public UUID getId() {
        return id;
    }

    public LocalDate getLastLoggedIn() {
        return lastLoggedIn;
    }
    public void setLastLoggedIn(LocalDate lastLoggedIn) {
        this.lastLoggedIn = lastLoggedIn;
    }
    /**
     * Returns bookmarked questions.
     */
    public ArrayList<Question> getBookmarked() {
        return bookmarked;
    }

    /**
     * Returns completed questions.
     */
    public ArrayList<Question> getCompletedQuestion() {
        return completedQuestions;
    }

    /**
     * Returns in-progress questions.
     */
    public ArrayList<Question> getInProgressQuestion() {
        return inProgressQuestions;
    }

    /**
     * Returns permission level.
     */
    public Permission getAccountTag() {
        return accountTag;
    }

    /**
     * Sets username.
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Sets password.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Sets date of birth.
     */
    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    /**
     * Sets email.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Sets USC ID.
     */
    public void setUSCid(String USCid) {
        this.USCid = USCid;
    }

    /**
     * Sets UUID.
     */
    public void setId(UUID id) {
        this.id = id;
    }

    /**
     * Sets bookmarked list.
     * If null is passed, an empty list is created.
     */
    public void setBookmarked(ArrayList<Question> bookmarked) {
        this.bookmarked = (bookmarked == null) ? new ArrayList<>() : bookmarked;
    }

    /**
     * Sets completed list.
     */
    public void setCompletedQuestion(ArrayList<Question> completedQuestion) {
        this.completedQuestions = (completedQuestion == null) ? new ArrayList<>() : completedQuestion;
    }

    /**
     * Sets in-progress list.
     */
    public void setInProgressQuestion(ArrayList<Question> inProgressQuestion) {
        this.inProgressQuestions = (inProgressQuestion == null) ? new ArrayList<>() : inProgressQuestion;
    }

    /**
     * Sets permission level.
     */
    public void setAccountTag(Permission accountTag) {
        this.accountTag = accountTag;
    }

    /**
     * Sets the account's daily question.
     *
     * @param dailyQuestion the question to use as the daily question
     */
    public void setDailyQuestion(Question dailyQuestion) {
        this.dailyQuestion = dailyQuestion;

        if (dailyQuestion != null) {
            this.dailyQuestionID = dailyQuestion.getId();
        }
    }

    /**
     * Returns the account's current daily question.
     *
     * @return the current daily question
     */
    public Question getDailyQuestion() {
        return this.dailyQuestion;
    }

    /**
     * Sets the date when the daily question was selected.
     *
     * @param dailyQuestionDate the daily question date
     */
    public void setDailyQuestionDate(LocalDate dailyQuestionDate) {
        this.dailyQuestionDate = dailyQuestionDate;
    }

    /**
     * Returns the date when the daily question was selected.
     *
     * @return the daily question date
     */
    public LocalDate getDailyQuestionDate() {
        return this.dailyQuestionDate;
    }

    /**
     * Sets the stored ID for the daily question.
     *
     * @param dailyQuestionID the daily question ID
     */
    public void setDailyQuestionID(UUID dailyQuestionID) {
        this.dailyQuestionID = dailyQuestionID;
    }

    /**
     * Returns the stored daily question ID.
     *
     * @return the daily question ID
     */
    public UUID getDailyQuestionID() {
        return this.dailyQuestionID;
    }
    /**
     * determines whether given login creds are non-null and non-empty
     * 
     * @param username the username to validate
     * @param password the password to validate
     * @return true if both username and password are non-null and non-empty, false otherwise
     */
    private boolean isValid(String username, String password) {
        return username != null && !username.trim().isEmpty()
            && password != null && !password.trim().isEmpty();
    }

    /**
     * Checks whether the provided credentials match this account
     * 
     * @param username the username to compare
     * @param password the password to compare
     * @return true if credentials match this account, false otherwise
     */
    public boolean isMatch(String username, String password) {
        if (!isValid(username, password)) return false;
        if (this.username == null || this.password == null) return false;

        return this.username.equals(username) && this.password.equals(password);
    }

    /**
     * Adds a comment to given question
     * if question is null, content is null, or content is empty, no comment is added
     * 
     * @param question the question to add comment to
     * @param content the content of the comment
     */
    public void addComment(Question question, String content) {
        if (question == null || content == null || content.trim().isEmpty()) return;
        question.addComment(getId(), new Comment(this, content));
    }

    /**
     * Adds a comment to a solution.
     * if solution is null, content is null, or content is empty, no comment is added
     * 
     * @param solution the solution to add comment to
     * @param content the content of the comment
     */
    public void addComment(Solution solution, String content) {
        if (solution == null || content == null || content.trim().isEmpty()) return;
        solution.addComment(this, content);
    }

    /**
     * Edits a comment on question if this account is original writer
     * 
     * @param question the question containing the comment 
     * @param comment the comment to edit
     */
    public void editComment(Question question, Comment comment) {
        if (question == null || comment == null) return;
       
        if (comment.getWriter() != null &&
            comment.getWriter().getId().equals(this.id)) {
            
                question.editComment(getId(), comment.getContent(), comment);
        }
    }

    /**
     * Delete a comment from question if theis account is original writer 
     * or has admin permissions 
     * 
     * @param question the question containing the comment
     * @param comment the comment to delete
     */
    public void deleteComment(Question question, Comment comment) {
        if (question == null || comment == null) return;
       
        if ((comment.getWriter() != null &&
            comment.getWriter().getId().equals(this.id))
            || accountTag == Permission.ADMIN) {
            
                question.deleteComment(getId(), comment);
        }
    }

    /**
     * Adds question to bookmarked list if it is not alreadt present 
     * @param question the question bookmark
     */
    public void addBookmarked(Question question) {
        if (question == null) return;
        if (!bookmarked.contains(question)) {
            bookmarked.add(question);
        }
    }

    /**
     * Removes question from the bookmarked list
     * @param question the question remove
     */
    public void removeBookmarked(Question question) {
        if (question == null) return;
        bookmarked.remove(question);
    }

    /**
     * adds question to the completed questions list if not already present 
     * @param question the completed question
     */
    public void addCompleted(Question question) {
        if (question == null) return;
        if (inProgressQuestions.contains(question)) {
            removeInProgress(question);
        }
        if (!completedQuestions.contains(question)) {
            completedQuestions.add(question);
        }
    }

    /**
     * removes question from completed question list
     * @param question the question to remove
     */
    public void removeCompleted(Question question) {
        if (question == null) return;
        completedQuestions.remove(question);
    }

    /**
     * add question to the in=progess questions list if now already present 
     * @param question the in-progress question
     */
    public void addInProgress(Question question) {
        if (question == null) return;
        if (!inProgressQuestions.contains(question)) {
            inProgressQuestions.add(question);
        }
    }

    /**
     * Removes a question from in-progress question list 
     * @param question the question to remove
     */
    public void removeInProgress(Question question) {
        if (question == null) return;
        inProgressQuestions.remove(question);
    }

    /**
     * Submits solution to question by adding it to question;s solution list
     * @param question the question to submit the solution to
     * @param solution the solution to submit
     */
    public void submitSolution(Question question, Solution solution) {
        if (question == null || solution == null) return;

        ArrayList<Solution> list = question.getSolutions();
        if (list != null && !list.contains(solution)) {
            list.add(solution);
        }
    }

    /**
     * Creates new question if this account has permission to do so 
     * 
     * only accaount with editor or admin status cn create questions 
     * if the account is not student the created questions author is set 
     * to this account
     * 
     * @param title the title of the question
     * @param prompt the prompt of the question
     * @param timeCompletion the expected time to complete the question
     * @param hints the list of hints for the question
     * @param solution the list of solutions for the question
     * @return the created question if creation is successful, null otherwise
     */
    public Question createQuestion(String title, String prompt, String timeCompletion,
                                ArrayList<String> hints, ArrayList<Solution> solution) {
    
        if (!ableToCreateQuestion(this.accountTag)) return null;

        if (title == null || title.trim().isEmpty()) return null;
        if (prompt == null || prompt.trim().isEmpty()) return null;
        if (hints == null) hints = new ArrayList<>();
        if (solution == null || solution.isEmpty()) return null;

        Question q = new Question(title, prompt, timeCompletion, hints, solution, (Editor) this);

        return q;
    }

    /**
     * Determines whether provided permission level allows question creation
     * 
     * @param accountTag the permission level to check
     * @return true if accountTag is EDITOR or ADMIN, false otherwise
     */
    private boolean ableToCreateQuestion(Permission accountTag) {
        return accountTag == Permission.EDITOR || accountTag == Permission.ADMIN;
    }

    /**
     * Approve the given question 
     * 
     * @param question the question to approve
     */
    public boolean approveQuestion(Question question) {
        return false;
    }

    /**
     * Marks a question as unpublished when it is submitted.
     * Default account behavior used by the facade.
     */
    public void submitQuestion(Question question) {
        if (question == null) return;
        question.setStatus(Status.UNPUBLISHED);
    }   
    /**
     * Updates the account's streak information for the given date.
     * Base Account objects do not track streak values directly, so this method
     * is left empty and can be overridden by Student if needed.
     *
     * @param currentDate the current date used to update streak information
     */
    public void updateStreak(LocalDate currentDate) {}
    
    /**
    * Finds the user's recommended difficulty level based on completed questions.
    * Completed medium and hard questions are weighted more heavily than easy
    * questions when calculating the user's skill level.
    *
    * @return the recommended difficulty level for the user
    */
    private Difficulty findSkillLevel() {
        int easy = 0, medium = 0, hard = 0, total = 0;
        for (Question question : completedQuestions) {
            if (null != question.getDifficulty()) switch (question.getDifficulty()) {
                case EASY:
                    ++easy;
                    break;
                case MEDIUM:
                    ++medium;
                    break;
                case HARD:
                    ++hard;
                    break;
                default:
                    break;
            }
        }
        total = easy + (3 * medium) + (5 * hard);
        if (total >= 150 && hard >= 5) return Difficulty.HARD;
        else if (total >= 50 && (hard >= 3 || medium >= 5)) return Difficulty.MEDIUM;
        else return Difficulty.EASY;
    }

    /**
    * Finds the user's preferred question type based on completed questions.
    * The type that appears most often in the user's completed questions is
    * returned. If there is a tie, the method returns the first matching type
    * in the priority order used by the comparisons.
    *
    * @return the user's preferred question type
    */
    private QuestionType findPreference() {
        int AG = 0, DS = 0, BEH = 0, CON = 0;
        for (Question question : completedQuestions) {
            for (QuestionType type : question.getTypes()) {
                if (null != type) switch (type) {
                    case ALGORITHM_DESIGN:
                        ++AG;
                        break;
                    case DATA_STRUCTURE:
                        ++DS;
                        break;
                    case BEHAVIORAL:
                        ++BEH;
                        break;
                    case CONCEPTUAL:
                        ++CON;
                        break;
                    default:
                        break;
                }
            }
        }
        if (AG >= DS && AG >= BEH && AG >= CON) return QuestionType.ALGORITHM_DESIGN;
        else if(DS >= BEH && DS >= CON) return QuestionType.DATA_STRUCTURE;
        else if(BEH >= CON) return QuestionType.BEHAVIORAL;
        else return QuestionType.CONCEPTUAL;
    }

    /**
     * Selects a daily question from the available question list.
     * The method first tries to find a question that matches the user's
     * skill level and preference and has not been viewed or completed.
     * If none are available, it falls back to any unviewed and incomplete
     * question, then any incomplete question, then any question.
     *
     * @param questions the list of available questions
     * @param accountDifficulty the user's suggested difficulty level
     * @param accountPreference the user's suggested question type
     */
    private void generateDaily(ArrayList<Question> questions, Difficulty accountDifficulty, QuestionType accountPreference) {
        if (questions == null || questions.isEmpty()) {
            return;
        }

        ArrayList<Question> preferredQuestions = new ArrayList<>();
        ArrayList<Question> untouchedQuestions = new ArrayList<>();
        ArrayList<Question> incompleteQuestions = new ArrayList<>();

        for (Question question : questions) {
            if (question == null) {
                continue;
            }

            boolean isCompleted = completedQuestions != null && completedQuestions.contains(question);
            boolean isInProgress = inProgressQuestions != null && inProgressQuestions.contains(question);
            boolean matchesDifficulty = question.getDifficulty() == accountDifficulty;
            boolean matchesPreference = question.getTypes() != null && question.getTypes().contains(accountPreference);

            if (!isCompleted && !isInProgress && matchesDifficulty && matchesPreference) {
                preferredQuestions.add(question);
            }

            if (!isCompleted && !isInProgress) {
                untouchedQuestions.add(question);
            }

            if (!isCompleted) {
                incompleteQuestions.add(question);
            }
        }

        ArrayList<Question> choices;

        if (!preferredQuestions.isEmpty()) {
            choices = preferredQuestions;
        } else if (!untouchedQuestions.isEmpty()) {
            choices = untouchedQuestions;
        } else if (!incompleteQuestions.isEmpty()) {
            choices = incompleteQuestions;
        } else {
            choices = questions;
        }

        int randomIndex = (int) (Math.random() * choices.size());
        setDailyQuestion(choices.get(randomIndex));
    }

    /**
     * Updates the user's daily question if a new one is needed.
     * A new question is selected once per day for each account.
     * The question stays the same for the user when they leave the dashboard,
     * log out, or log back in on the same day.
     *
     * @param today the current date
     * @param questions the list of available questions
     */
    public void updateDailyQuestion(LocalDate today, ArrayList<Question> questions) {
        if (today == null || questions == null || questions.isEmpty()) {
            return;
        }

        if (dailyQuestion != null && today.equals(dailyQuestionDate)) {
            return;
        }

        Difficulty accountDifficulty = findSkillLevel();
        QuestionType accountPreference = findPreference();

        generateDaily(questions, accountDifficulty, accountPreference);
        dailyQuestionDate = today;
    }
}