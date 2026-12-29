package com.model;
import java.time.Month;
import java.util.ArrayList;
import java.time.LocalDate;
/**
 * Driver class sued to simulate and test various application scenarios 
 * It executes mulitple test cases (scenarios) to validate functionality such as 
 * login, logout, account creation, bookmarking, and solution submission 
 */
public class Driver {
    private Application application = Application.getInstance();

    /**
     * runs all predefined test scenatios sequentially
     */
    public void run() {
        duplicateTest();
        createAccountandQuestion();
        JimmyScenario();
    }

    /**
     * tests login functions functionality with both invalid and valid credentials
     */
    public void scenario1() {
        if(application.login("exampStudent", "password123"))
            System.out.println("Welcome exampleStudent!");
        else
            System.out.println("Failed to login. Invalid username or password");

        if(application.login("exampleStudent", "password123"))
            System.out.println("Welcome exampleStudent!");
        else
            System.out.println("Failed to login.");
    }

    /**
     * tests logout functionality and ensures that user data is 
     * saved properly upon logout
     */
    public void scenario2() {
        if(application.logout()) 
            System.out.println("Successfully saved and logged out");
    }

    /**
     * tests account creation with valid credentials and checks for proper handling 
     * of duplicate accounts
     */
    public void duplicateTest() {
        if(application.createAccount("sparrow", "ihateRed9*", "sparrow@email.sc.edu", "09-18-2007", "B12345678"))
            System.out.println("Successfully created account");
        else
            System.out.println("Could not create account duplicate account.");
    }

    /**
     * tests bookmarking functionality while logged out to ensure 
     * that the application handles this edge case gracefully without crashing
     */
    /* 
    public void scenario4() {
        Editor maker = new Editor("Mr.Edit", "ilikeEditing444");
        java.util.ArrayList<Solution> solutions = new java.util.ArrayList<Solution>();
        solutions.add(new Solution("Test Title", "desc."));

        Question q = new Question("Test Title", "Test Prompt", "10 min", new java.util.ArrayList<>(), solutions, maker);
        QuestionList.getInstance().addQuestion(q);
        QuestionList.getInstance().save();
        System.out.println("Testing bookmarked methods while logged out...");
        application.addToBookmarked(q);
        application.removeFromBookmarked(q);
        System.out.println("No crash while logged out");    
    }
    */
    /**
     * tests the question submission process by creating a new question, 
     * submitting it, and verifying that its status is updated to UNPUBLISHED as expected
     */
    public void createAccountandQuestion() {
        Editor editor = new Editor("sally_sparrow", "sal123*", LocalDate.of(2006,Month.AUGUST,20), "green@yahoo.com", "B87654321");
        AccountList.getInstance().addAccount(editor);
        AccountList.getInstance().save(editor);
        if (application.login("sally_sparrow", "sal123*"))
            System.out.println("Welcome " + application.getCurrentUser().getUsername() + "!");
        else 
            System.out.println("Your login was unsuccessful");
        ArrayList<String> hints = new ArrayList<String>();
        ArrayList<Solution> mainSolutions = new ArrayList<Solution>();
        hints.add("the array can contain negative numbers");
        Solution solution1 = new Solution("Solution 1 - Brute Force Approach","Try every possible subarray and compute its sum");
        solution1.addSection("Time Complexity", "O(n^2)");
        solution1.addSection("Code:", "bruteforce.java");
        Solution solution2 = new Solution("Solution 2 - HashMap Version", "Idea is to keep track of each sum in a HashMap.\nIf: currentPrefixSum - previousPrefixSum = k\nThen: previousPrefixSum = currentPrefixSum - k\nSo while iterating:\nKeep track of prefix sum.\nStore the first occurence of each prefix sum in a HashMap\nIf(prefixSum - k) exists in the map -> we found a valid subarray");
        solution2.addSection("Why store the first occurence?","Because we want the longest subarray");
        solution2.addSection("Time Complexity", "O(n)");
        solution2.addSection("Code:","longestSubarrayHashMap.java");
        mainSolutions.add(solution1);
        mainSolutions.add(solution2);
        application.createQuestion("Longest Subarray with given Sum","Given an integer arry nums and an integer sum, return the length of the longest contiguous subarray whose total equals k.", "20 minutes", hints, mainSolutions);
        System.out.println(application.getCurrentQuestion().toString());
        application.getCurrentQuestion().addSection("Example 1:", "Input: nums = [1, -1, 5, -2, 3], k = 3\nOutput: 4\nExplanation:\nThe subarray[1, -1, 5, -2] sums to 3 and has length 4");
        application.getCurrentQuestion().addSection("Example 2:", "Input: nums = [1, -1, 5, -2] sums to 3 and has length 4.");
        application.getCurrentQuestion().addSection("Follow-up Questions:", "What is the time complexity of your algorithm?\nCan you find a way to make your algorithm faster?");
        application.logout();
    }

    /**
     * tests account creation with duplicate usernames to ensure that
     * the application properly prevents duplicate accounts and maintains data integrity
     */
    public void scenario6() {
        String username = "dupetest" + System.currentTimeMillis();

        boolean first = application.createAccount(
            username,
            "Pass123!",
            "dupe@yahoo.com",
            "03-03-2026",
            "B12345680"
        );

        application.logout();

        boolean second = application.createAccount(
            username,
            "Pass123!",
            "dupe2@yahoo.com",
            "03-03-2026",
            "B12345681"
        );

        System.out.println("First create should be true: " + first);
        System.out.println("Second create should be false: " + second);
    }

    /**
     * tests login functionality with invalid credentials to ensure 
     * that the application properly handles failed login attempts without 
     * crashing and provides appropriate feedback to the user
     */
    public void scenario7() {
        boolean login = application.login("notARealUser", "wrongPass");
        System.out.println("Invalid login should be false: " + login);
    }

    /**
     * tests login and logout functionality together to ensure 
     * that users can successfully log in and out of their accounts, 
     * and that the application properly manages user sessions and data persistence 
     * during these operations
     */
    public void scenario8() {
        boolean login = application.login("exampleStudent", "password123");
        System.out.println("Valid login should be true: " + login);

        boolean logout = application.logout();
        System.out.println("Logout should be true: " + logout);
    }

    /**
     * tests bookmarking and unbookmarking functionality by logging in, creating a question, bookmarking it, 
     * verifying that it is bookmarked, then unbookmarking it and verifying that it has been removed from the user's 
     * bookmarks as expected
     */
    public void scenario9() {
        application.login("exampleStudent", "password123");
        Editor maker = new Editor("Mr.Edit", "ilikeEditing444", java.time.LocalDate.now(), "editor@email.sc.edu", "M12345678", java.util.UUID.randomUUID(), java.time.LocalDate.now(), Permission.EDITOR);
        java.util.ArrayList<Solution> solutions = new java.util.ArrayList<Solution>();
        solutions.add(new Solution("Test Title", "desc."));
        Question q = new Question("Bookmark Test", "Prompt", "10 min", new java.util.ArrayList<>(), solutions, maker);
        QuestionList.getInstance().addQuestion(q);
        QuestionList.getInstance().save();
        application.addToBookmarked(q);

        boolean isBookmarked = application.getCurrentUser().getBookmarked().contains(q);
        System.out.println("Question should be bookmarked: " + isBookmarked);

        application.removeFromBookmarked(q);

        boolean removed = !application.getCurrentUser().getBookmarked().contains(q);
        System.out.println("Question should be removed from bookmarks: " + removed);

        application.logout();
    }

    /**
     * tests the solution submission process by logging in as a student, creating a question, 
     * submitting a solution to that question, and verifying that the solution is properly added to the question's list of 
     * solutions as expected
     */
    public void scenario10() {
        application.login("exampleStudent", "password123");
        Editor maker = new Editor("Mr.Edit", "ilikeEditing444", java.time.LocalDate.now(), "editor@email.sc.edu", "M12345678", java.util.UUID.randomUUID(), java.time.LocalDate.now(), Permission.EDITOR);
        AccountList.getInstance().addAccount(maker);
        java.util.ArrayList<Solution> solutions = new java.util.ArrayList<Solution>();
        solutions.add(new Solution("Test Title", "desc."));
        Question q = new Question("Question", "Prompt", "10 min", new java.util.ArrayList<>(), solutions, maker);
        QuestionList.getInstance().addQuestion(q);
        QuestionList.getInstance().save();

        Solution s = new Solution("My Solution", "This is my answer");
        application.getCurrentUser().submitSolution(q, s);

        boolean added = q.getSolutions() != null && q.getSolutions().contains(s);
        System.out.println("Solution should be added: " + added);
        application.logout();
    }

    /**
     * tests the question approval process by logging in as an admin, creating a 
     * question, approving it for publishing,
     */
    public void scenario11() {
        java.util.ArrayList<Solution> solutions = new java.util.ArrayList<Solution>();
        solutions.add(new Solution("Test Title", "desc."));
        Editor maker = new Editor("Mr.Edit", "ilikeEditing444", java.time.LocalDate.now(), "editor@email.sc.edu", "M12345678", java.util.UUID.randomUUID(), java.time.LocalDate.now(), Permission.EDITOR);
        maker.createQuestion("test-title", "test-prompt", "testTime", new java.util.ArrayList<String>(), solutions);
        QuestionList.getInstance().addQuestion(maker.getUnpublishedQuestion().get(0));
        QuestionList.getInstance().save();
    }

    public void JimmyScenario() {
        boolean x = application.login("jBauer", "jimmyRulez123");
        if(x)
            System.out.println("Welcome " + application.getCurrentUser().getUsername());
        System.out.println("Current Streak: " + ((Student)application.getCurrentUser()).getStreak());
        application.openQuestion(application.getCurrentUser().getDailyQuestion());
        System.out.println(application.getCurrentQuestion().toString());
        for(int i = 0; i < application.getCurrentQuestion().getMainSolutions().size(); i++) 
            System.out.println(application.getCurrentQuestion().getMainSolutions().get(i).toString());
        application.getCurrentQuestion().getMainSolutions().get(1).addComment(application.getCurrentUser(), "Would using a stack be more beneficial?");
        QuestionFileWriter.writeQuestionToFile(application.getCurrentQuestion(), application.getCurrentQuestion().getTitle());
        application.closeQuestion();
        for(Question question: application.findQuestion("Binary Search Tree")) {
            System.out.println(question.toString());
        }
        System.out.println("Current Streak: " + ((Student)application.getCurrentUser()).getStreak());
        application.logout();
        
    }

    /**
     * main method that starts the application driver 
     * 
     * @param args Commend-line arguments (not used)
     */
    public static void main(String[] args) {
        Driver driver = new Driver();
        driver.run();
    }
}
