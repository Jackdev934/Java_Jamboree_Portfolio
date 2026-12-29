package com.model;

import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 * The AccountList testing class
 * @author Selvin333
 */
public class AccountListTest {
    private AccountList accountList = AccountList.getInstance();

    /**
     * Test for creating a valid account
     */
    @Test
    public void testAddAccountValid() {
        Student student = accountList.createAccount("bWhite", "bobbyB123!", "bWhite@email.sc.edu", "03-03-2009", "V12341234");
        assertTrue(student!=null);
        accountList.removeAccount(student);
    }
    
    /**
     * Test for creating an account without a username
     */
    @Test
    public void testAddAccountBlankUsername() {
        Student student = accountList.createAccount("", "bobbyB123!", "bWhite@email.sc.edu", "03-03-2009", "V12341234");
        assertTrue(student==null);
    }

    /**
     * Test for creating an account without a password
     */
    @Test
    public void testAddAccountBlankPassword() {
        Student student = accountList.createAccount("bWhite", "", "bWhite@email.sc.edu", "03-03-2009", "V12341234");
        assertTrue(student==null);
    }

    /**
     * Test for creating an account without an email
     */
    @Test
    public void testAddAccountBlankEmail() {
        Student student = accountList.createAccount("bWhite", "bobbyB123!", "", "03-03-2009", "V12341234");
        assertTrue(student==null);
    }

    /**
     * Test for creating an account without a date of birth
     */
    @Test
    public void testAddAccountBlankDOB() {
        Student student = accountList.createAccount("bWhite", "bobbyB123!", "bWhite@email.sc.edu", "", "V12341234");
        assertTrue(student==null);
    }

    /**
     * Test for creating an account without a USCID
     */
    @Test
    public void testAddAccountBlankUSCID() {
        Student student = accountList.createAccount("bWhite", "bobbyB123!", "bWhite@email.sc.edu", "03-03-2009", "");
        assertTrue(student==null);
    }

    /**
     * Test for creating an already existing account/same username
     */
    @Test
    public void testAddDuplicateAccount() {
        Student student = accountList.createAccount("sparrow", "ihateRed9*", "sparrow@email.sc.edu", "09-18-2007", "B12345678");
        assertTrue(student==null);
    }

    /**
     * Test for an invalid email
     */
    @Test
    public void testAddAccountInvalidEmail() {
        Student student = accountList.createAccount("bWhite", "bobbyB123!", "bWhiteemail.sc.edu", "03-03-2009", "V12341234");
        assertTrue(student==null);
    }

    /**
     * Test for an invalid date of birth
     */
    @Test
    public void testAddAccountInvalidDOB() {
        Student student = accountList.createAccount("bWhite", "bobbyB123!", "bWhite@email.sc.edu", "03-03-20", "V12341234");
        assertTrue(student==null);
    }

    /**
     * Test for a password without a special Character
     */
    @Test
    public void testAddAccountInvalidPassword() {
        Student student = accountList.createAccount("jWhite", "johnnyJ123", "jWhite@email.sc.edu", "03-03-2009", "V12341334");
        assertTrue(student==null);
    }

    /**
     * Test for a password without a number
     */
    @Test
    public void testAddAccountInvalidPassword2() {
        Student student = accountList.createAccount("dWhite", "donnieD!", "dWhite@email.sc.edu", "03-03-2009", "V12341243");
        assertTrue(student==null);
    }

    /**
     * Test for a password less than 8 characters
     */
    @Test
    public void testAddAccountInvalidPassword3() {
        Student student = accountList.createAccount("sWhite", "sS123!", "sWhite@email.sc.edu", "02-15-2007", "V12441243");
        assertTrue(student==null);
    }

    /**
     * Test for a password with no uppercase letter
     */
    @Test
    public void testAddAccountInvalidPassword4() {
        Student student = accountList.createAccount("dWhite", "donnied123!", "dWhite@email.sc.edu", "03-03-2009", "V12241243");
        assertTrue(student==null);
    }

    /**
     * Test for an invalid USCID
     */
    @Test
    public void testAddAccountInvalidUSCID() {
        Student student = accountList.createAccount("rWhite", "ronnieR123!", "rWhite@email.sc.edu", "03-03-2009", "V123412");
        assertTrue(student==null);
    }

    /**
     * Test for valid login
     */
    @Test
    public void testGetAccountValid() {
        Account account = accountList.getAccount("jBauer", "jimmyRulez123");
        assertTrue(account!=null);
    }

    /**
     * Test for invalid login due to non existing account
     */
    @Test
    public void testGetAccountInvalid() {
        Account account = accountList.getAccount("kWhite","konnieK123!");
        assertTrue(account==null);
    }

    /**
     * Test for invalid login due to incorrect username
     */
    @Test
    public void testGetAccountInvalidUsername() {
        Account account = accountList.getAccount("jbauer", "jimmyRulez123");
        assertTrue(account==null);
    }

    /**
     * Test for invalid login due to incorrect password
     */
    @Test
    public void testGetAccountInvalidPassword() {
        Account account = accountList.getAccount("jBauer", "jimmyrulez123");
        assertTrue(account==null);
    }
}
