package com.model;
/**
 * represents the difficulty level of a question 
 * 
 * enumeration defines the possible levels fo difficulty that can be assigned 
 * to a Question. It is used to catagorize questions 
 * based on the complexity and expected level of effort required to solve them 
 * 
 * Easy - basic problems with strightforward solutions 
 * Medium - Moderatly challenging problems required deeper understanding 
 * Hard - Complex problems the require advanced problem-solving
 */
public enum Difficulty {
    EASY,
    MEDIUM,
    HARD;
    // prints out string version
    @Override
    public String toString() {
        switch(this) {
            case EASY:
                return "Easy";
            case MEDIUM:
                return "Medium";
            case HARD:
                return "Hard";
        }
        // returns old base value
        return super.toString();
    }
}
