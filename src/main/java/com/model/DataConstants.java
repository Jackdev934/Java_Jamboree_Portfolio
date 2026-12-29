package com.model;

/**
 * contains the constant values used for data storage and JSON serialization
 * 
 * class defines all string keys and file paths used when reading 
 * and writing account and question data to JSON files. Centralizing these constants helps 
 * maintain consistency across the application and reduces
 * the risl of sypos when accessing JSON fields 
 * 
 * Contants are goruped into two categories: account-related and question-related constants
 * 
 * class is abstract because it is not meant to be instantiated
 * 
 * @author jackdev934
 */
public abstract class DataConstants {
    protected static final String ACCOUNT_FILE_NAME = "JSON/accounts.json";
    protected static final String ACCOUNT_TEMP_FILE_NAME = "JSON/temp_accounts.json";
    protected static final String ACCOUNT_USERNAME = "username";
    protected static final String ACCOUNT_PASSWORD = "password";
    protected static final String ACCOUNT_DATE_OF_BIRTH = "dob";
    protected static final String ACCOUNT_EMAIL = "email";
    protected static final String ACCOUNT_USCID = "USCid";
    protected static final String ACCOUNT_UUID = "id";
    protected static final String ACCOUNT_BOOKMARKED = "bookmarked";
    protected static final String ACCOUNT_COMPLETED_QUESTIONS = "completed_questions";
    protected static final String ACCOUNT_IN_PROGRESS_QUESTIONS = "in_progress_questions";
    protected static final String ACCOUNT_TAG = "account_tag";
    protected static final String ACCOUNT_MAJOR = "major";
    protected static final String ACCOUNT_GRADUATION_YEAR = "graduation_year";
    protected static final String ACCOUNT_STREAK = "streak";
    protected static final String ACCOUNT_UNPUBLISHED_QUESTIONS = "unpublished_questions";
    protected static final String ACCOUNT_PUBLISHED_QUESTIONS = "published_questions";
    protected static final String ACCOUNT_TYPE = "type";
    protected static final String ACCOUNT_LAST_LOGIN = "last_login";
    protected static final String ACCOUNT_DAILY = "daily_question";

    protected static final String QUESTION_FILE_NAME = "JSON/questions.json";
    protected static final String QUESTION_TEMP_FILE_NAME = "JSON/temp_questions.json";
    protected static final String TITLE = "title";
    protected static final String QUESTION_PROMPT = "prompt";
    protected static final String QUESTION_SIMILAR_QUESTIONS = "similar_questions";
    protected static final String QUESTION_TIME_COMPLETION = "time_completion";
    protected static final String QUESTION_HINTS = "hints";
    protected static final String COMMENTS = "comments";
    protected static final String QUESTION_SOLUTION = "main_solutions";
    protected static final String SOLUTION_DESCRIPTION = "description";
    protected static final String SECTIONS = "sections";
    protected static final String CONTENT = "content";
    protected static final String SECTION_MEDIA = "media";
    protected static final String URL = "url";
    protected static final String IE = "image_extention";
    protected static final String VE = "video_extention";
    protected static final String COMMENT_AUTHOR = "writer";
    protected static final String COMMENT_CONTENT = "content";
    protected static final String COMMENT_LIKE_COUNT = "like_count";
    protected static final String COMMENT_DISLIKE_COUNT = "dislike_count";
    protected static final String COMMENT_DATE = "date";
    protected static final String REPLIES = "replies";
    protected static final String QUESTION_SOLUTIONS = "solutions";
    protected static final String QUESTION_ID = "id";
    protected static final String QUESTION_COURSE = "course";
    protected static final String QUESTION_AUTHOR = "author";
    protected static final String QUESTION_DATE = "date";
    protected static final String QUESTION_DIFFICULTY = "difficulty";
    protected static final String QUESTION_TYPES = "types";
    protected static final String QUESTION_STATUS = "status";
}
