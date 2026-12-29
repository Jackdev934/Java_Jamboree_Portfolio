package com.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

/**
 * represents the singleton list of all accounts in system
 * 
 * class is responsible for laoding, storing, creating, retriving,
 * and saving Account object. Uses singleton design pattern so
 * only one shared instance of account list exisits during program 
 * execution 
 * 
 * Accounts are initally loaded from persisit storage through
 * DataLoader. If no accounts are found, an empty list is created 
 * 
 * @author Jackdev934
 */
public class AccountList {

    // single shared intance of the account list
    private static AccountList accountList;
    // collection of all accounts currently stored in system
    private ArrayList<Account> accounts;

    /**
     * Contructs the singleton account list
     * 
     * cpmtructor is private so class cannot be instantiated
     * directly from outside the class. It attempts to load accounts from 
     * storage using DataLoader. If no accounts returned, empty list 
     * is created to prevent null reference errors
     */
    private AccountList() {
    
        //using DataLoader and makes sure null doesnt crash
        accounts = DataLoader.getAccounts();

        if (accounts == null) {
            accounts = new ArrayList<Account>();
        }
    }

    /**
     * Returns the singleton instance of account list
     * 
     * If account list has not been created, method initalizes 
     * it before returning 
     * 
     * @return the singleton AccountList instance
     */
    public static AccountList getInstance() {
        if (accountList == null) {
            accountList = new AccountList();
        }
        return accountList;
    }

    /**
     * creates new student account and saves to storage
     * 
     * mathod validates all required fields are non-blanks, ensures
     * username is unique, and parses the date of birth using the formate (dd-mm-yyyy). 
     * validation fails or date cant be parsed, mathod returns null
     * @param username the username for the new account
     * @param password the password for the new account
     * @param email the email for the new account
     * @param dob the date of birth for the new account in format (dd-mm-yyyy)
     * @param USCid the USC id for the new account
     * @return the created Student account, or null if validation fails
     */

    public Student createAccount(String username, String password, String email, String dob, String USCid) {
        // Reject blank and or missing 
        if (isBlank(username) || isBlank(password) || isBlank(email) || isBlank(dob) || isBlank(USCid)) {
            return null;
        }
        // Reject duplicate Username
        if (getAccount(username) != null) {
            return null;
        }
        LocalDate parsedDob;
        try{
            parsedDob = LocalDate.parse(dob, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        } catch (DateTimeParseException e) {
            return null;
        }
        Student newStudent = new Student(username, password, parsedDob, email, USCid);
        save(newStudent);
        return newStudent;
    }
    /**
     * returns account associated with given username 
     * 
     * if provided username is null, or if no matching account 
     * exists, method returns null
     * @param username the username to search for
     * @return matching Account, or null if not found
     */
    public Account getAccount(String username) {
        if (username == null) return null;

        for (Account a : accounts) {
            if (a != null && a.getUsername() != null && a.getUsername().equals(username)) {
                return a;
            }
        }
        return null;
    }

    /**
     * Returns account matching given username and password 
     * 
     * if matching account found and password is correct, account streak 
     * is updated using current date. The account is then removed from 
     * current list before being returned
     * 
     * if no account matches account found, or password does not match 
     * method returns null 
     * 
     * @param username the username to search for
     * @param password the password to match
     * @return matching Account with updated streak, or null if not found or password mismatch
     */
    public Account getAccount(String username, String password) {
        Account a = getAccount(username);
        if (a == null) return null;
        if(a.isMatch(username, password)) {
            //a.updateStreak(LocalDate.now());
            return a;
        }
        return null;
    }

    /** 
     * Determines whether string is null, empty, or contains only whitespace
     * 
     * @param s the string to check
     * @return true if string is null, empty, or whitespace only; false otherwise
    */
    private boolean isBlank(String s){
        return s == null || s.trim().isEmpty();
    }

    /**
     * Add account to account list 
     * @param account the account to add
     */
    public void addAccount(Account account) {
        // implement later (validation + duplicate username checks)
        accounts.add(account);
    }

    /**
     * removes account from account list
     * @param account the account to remove
     */
    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    /**
     * Saves account by adding it to list and writing all accounts to storage
     * 
     * if save process completes successfully, method returns true
     * if an exception occurs, stack trace is printed and false returns
     * 
     * @param account the account to save
     * @return true if save successful, false if an exception occurs
     */
    public boolean save(Account account) {
        try {
            addAccount(account);
            DataWriter.saveAccounts();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * returns list of all accounts in system
     *  
     * @return list of all accounts in system
     */
    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    /**
     * Replaces current account list with given list 
     * 
     * if null provided, method replaces with empty list to prevent 
     * null reference errors 
     * 
     * @param accounts the new list of accounts
     */
    public void setAccounts(ArrayList<Account> accounts) {
        this.accounts = (accounts == null) ? new ArrayList<>() : accounts;
    }

}