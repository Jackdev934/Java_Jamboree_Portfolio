package com.model;
import java.util.ArrayList;
import java.util.UUID;
import java.io.FileReader;
import java.time.LocalDate;
import java.util.HashMap;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

/**
 * Dataloader is responsible fro reader and reconstructing 
 * application data from JSON files 
 * 
 * Load:
 * Accounts
 * Questions
 * Comments and Solutions
 * 
 * It also resolves relationships between objectssuch as: 
 * linking questions to authors 
 * linking comments to their writers 
 * mapping UUIDs to actual objects  
 */
public class DataLoader extends DataConstants{

    /**
     * loads all accounts from storage and resolves relationships 
     * 
     * @returnArrayList of all Account objects
     */
    public static ArrayList<Account> getAccounts() {
        ArrayList<Account> accounts = new ArrayList<Account>();
        HashMap<UUID, Question> questionMapping = loadQuestions();
        HashMap<UUID, Account> accountMapping = loadAccounts();
        if (questionMapping == null || accountMapping == null) {
            return accounts;
        }
        resolveQuestionsAndCommentWriter(questionMapping, accountMapping);
        addQuestionToAccount(accountMapping, questionMapping);
        accounts.addAll(accountMapping.values());
        return accounts;
    }

    /**
     * Resolves question relationships such as 
     * similar questions 
     * author assignemnt 
     * comment writers 
     * 
     * @param questionMapping mapping of question UUIDs to question objects
     * @param accountMapping mapping of account UUIDs to account objects    
     */
    private static void resolveQuestionsAndCommentWriter(HashMap<UUID, Question> questionMapping, HashMap<UUID, Account> accountMapping) {
        for (Question question : questionMapping.values()) {
            ArrayList<UUID> similarQID = question.getSimilarQuestionsID();
            ArrayList<Question> similarQuestions = mapToQuestion(questionMapping, similarQID);
            UUID authorID = question.getAuthorID();
            Editor author = ((Editor) accountMapping.get(authorID));
            question.setSimilarQuestions(similarQuestions);
            question.setAuthor(author);
            ArrayList<Comment> comments = question.getComments();
            if (comments != null)
                for (int i = 0; i < comments.size(); ++i) resolveCommentWriters(accountMapping, comments.get(i));
        }
    }

    /**
     * recursivly resolves the writer of a comment and its replies 
     * 
     * @param accountMapping Map of accoutn IDs to Accoutn objects
     * @param comment The comment to resolve 
     */
    private static void resolveCommentWriters(HashMap<UUID, Account> accountMapping, Comment comment) {
        UUID commentWriterID = comment.getTempID();
        for (UUID uuid : accountMapping.keySet()) {
            if (uuid.equals(commentWriterID)) {
                comment.setWriter(accountMapping.get(uuid));
                break;
            }
        }
        ArrayList<Comment> replies = comment.getReplies();
        if (replies != null)
            for (int i = 0; i < replies.size(); ++i) resolveCommentWriters(accountMapping, replies.get(i));
    }

    /**
     * Links questions to accounts by converting stored UUIDs into objects 
     * 
     * @param accountMapping Map of account IDs to Account objects 
     * @param questionMapping Map of question IDs to Question objects
     */
    private static void addQuestionToAccount(HashMap<UUID, Account> accountMapping, HashMap<UUID, Question> questionMapping) {
        for (Account account : accountMapping.values()) {
            ArrayList<UUID> bookmarkedID = account.getBookmarkedID();
            ArrayList<UUID> completedID = account.getCompletedQuestionsID();
            ArrayList<UUID> inProgressID = account.getInProgressQuestionsID();
            UUID dailyQuestionID = account.getDailyQuestionID();
            ArrayList<Question> bookmarkedQuestion = mapToQuestion(questionMapping, bookmarkedID);
            ArrayList<Question> completedQuestion = mapToQuestion(questionMapping, completedID);
            ArrayList<Question> inProgressQuestion = mapToQuestion(questionMapping, inProgressID);
            Question dailyQuestion = questionMapping.get(dailyQuestionID);
            account.setDailyQuestion(dailyQuestion);
            account.setBookmarked(bookmarkedQuestion);
            account.setCompletedQuestion(completedQuestion);
            account.setInProgressQuestion(inProgressQuestion);
            if (account.getAccountTag() != Permission.STUDENT) {
                ArrayList<UUID> publishedIDs = ((Editor) account).getPublishedQuestionsID();
                ArrayList<UUID> unPublishedIDs = ((Editor) account).getUnpublishedQuestionsID();
                ArrayList<Question> publishedQuestions = mapToQuestion(questionMapping, publishedIDs);
                ArrayList<Question> unPublishedQuestions = mapToQuestion(questionMapping, unPublishedIDs);
                ((Editor) account).setUnpublishedQuestion(unPublishedQuestions);
                ((Editor) account).setPublishedQuestion(publishedQuestions);
                for (Question question : publishedQuestions) question.setAuthor(((Editor) account));
            }
        }
    }

    /**
     * Converts a JSON array of UUID strings into an ArrayList of UUIDs 
     * 
     * @param objectJSON JSON onject containing the array 
     * @param keys Key used to access the array 
     * @return List of UUIDs
     */
    private static ArrayList<UUID> addToUUIDList(JSONObject objectJSON, String keys) {
        ArrayList<UUID> idArray = new ArrayList<UUID>();
        JSONArray array = (JSONArray)objectJSON.get(keys);
        if (array == null) return idArray;
        for (int i = 0; i < array.size(); ++i) {
            UUID elementID = UUID.fromString((String)array.get(i));
            idArray.add(elementID);
        }
        return idArray;
    }
    
    /**
     * Maps a list of UUIDs to thier corresponding Question objects 
     * 
     * @param questionMapping Map of question IDs to Question objects
     * @param questionUUIDs List of question UUIDs 
     * @return List of Question objects
     */
    private static ArrayList<Question> mapToQuestion(HashMap<UUID, Question> questionMapping, ArrayList<UUID> questionUUIDs) {
        ArrayList<Question> questions = new ArrayList<>();
        if (questionUUIDs == null) return questions;
        for (UUID id : questionUUIDs) {
            Question question = questionMapping.get(id);
            if (question != null) questions.add(question);
        }
        return questions;  
    }

    /**
     * Loads all questions from the JSON file and builds Question objects 
     * 
     * @return Map of UUID to Question 
     */
    private static HashMap<UUID, Question> loadQuestions() {
        try {
            HashMap<UUID, Question> questionMap = new HashMap<UUID, Question>();
            FileReader reader = new FileReader(QUESTION_FILE_NAME);
            JSONArray questionsJSON = (JSONArray)new JSONParser().parse(reader);
            for (int i = 0; i < questionsJSON.size(); ++i) {
                JSONObject questionJSON = (JSONObject)questionsJSON.get(i);
                UUID id = UUID.fromString((String)questionJSON.get(QUESTION_ID));
                String title = (String)questionJSON.get(TITLE);
                String prompt = (String)questionJSON.get(QUESTION_PROMPT);
                String timeCompletion = (String)questionJSON.get(QUESTION_TIME_COMPLETION);
                ArrayList<String> hints = new ArrayList<>();
                JSONArray hintsJSON = (JSONArray)questionJSON.get(QUESTION_HINTS);
                if (hintsJSON != null && !hintsJSON.isEmpty()) {
                    for (int j = 0; j < hintsJSON.size(); ++j) {
                        String hint = (String)hintsJSON.get(j);
                        hints.add(hint);
                    }
                }
                JSONArray mainSolutionsJSON = (JSONArray)questionJSON.get(QUESTION_SOLUTION);
                ArrayList<Solution> mainSolutions = new ArrayList<Solution>();

                if (mainSolutionsJSON != null && !mainSolutionsJSON.isEmpty()) {
                    for (int j = 0; j < mainSolutionsJSON.size(); ++j) {
                        JSONObject mainSolutionJSON = (JSONObject)mainSolutionsJSON.get(j);
                        Solution aMainSolution = parseSolution(mainSolutionJSON);
                        mainSolutions.add(aMainSolution);
                    }
                }
                LocalDate date = LocalDate.parse((String)questionJSON.get(QUESTION_DATE));
                // JSONArray similarQuestionsJSON = (JSONArray)questionJSON.get(QUESTION_SIMILAR_QUESTIONS);
                JSONArray commentsJSON = (JSONArray)questionJSON.get(COMMENTS);
                ArrayList<Comment> comments = new ArrayList<Comment>();
                if (commentsJSON != null && !commentsJSON.isEmpty()) {
                    for (int j = 0; j < commentsJSON.size(); ++j) {
                        JSONObject commentJSON = (JSONObject)commentsJSON.get(j);
                        Comment comment = parseComment(commentJSON);
                        comments.add(comment);
                    }
                }
                JSONArray solutionsJSON = (JSONArray)questionJSON.get(QUESTION_SOLUTIONS);
                ArrayList<Solution> solutions = new ArrayList<Solution>();
                if (solutionsJSON != null && !solutionsJSON.isEmpty()) {
                    for (int j = 0; j < solutionsJSON.size(); ++j) {
                        JSONObject accountSolutionJSON = (JSONObject)solutionsJSON.get(j);
                        Solution accountSolution = parseSolution(accountSolutionJSON);
                        solutions.add(accountSolution);
                    }
                }
                String course = (String)questionJSON.get(QUESTION_COURSE);
                UUID authorID = null;
                if (questionJSON.get(QUESTION_AUTHOR) != null) {
                    authorID = UUID.fromString((String)questionJSON.get(QUESTION_AUTHOR));
                }
                ArrayList<Section> sections = new ArrayList<Section>();
                JSONArray sectionsArray = (JSONArray)questionJSON.get(SECTIONS);
                if (sectionsArray != null && !sectionsArray.isEmpty()) {
                    for (int j = 0; j < sectionsArray.size(); ++j) {
                        JSONObject sectionJSON = (JSONObject)sectionsArray.get(j);
                        Section section = parseSection(sectionJSON);
                        sections.add(section);
                    }
                }
                Difficulty difficulty;
                if (questionJSON.get(QUESTION_DIFFICULTY) != null) difficulty = Enum.valueOf(Difficulty.class, ((String)questionJSON.get(QUESTION_DIFFICULTY)).toUpperCase());
                else difficulty = null;
                ArrayList<QuestionType> types = new ArrayList<QuestionType>();
                JSONArray questionTypesJSON = (JSONArray)questionJSON.get(QUESTION_TYPES);
                if (questionTypesJSON != null && !questionTypesJSON.isEmpty()) {
                    for (int j = 0; j < questionTypesJSON.size(); ++j) {
                        QuestionType type = Enum.valueOf(QuestionType.class, ((String)questionTypesJSON.get(j)).toUpperCase());
                        types.add(type);
                    }
                }
                Status status = null;
                if (questionJSON.get(QUESTION_STATUS) != null) {
                    status = Enum.valueOf(Status.class,
                        ((String)questionJSON.get(QUESTION_STATUS)).toUpperCase());
                }
                ArrayList<UUID> similarQuestionsUUID = addToUUIDList(questionJSON, QUESTION_SIMILAR_QUESTIONS);
                Question question = new Question(title, prompt, timeCompletion, hints, null, comments, mainSolutions, solutions, id, difficulty, course, date, status);
                question.setSimilarQuestionsID(similarQuestionsUUID);
                question.setAuthorID(authorID);
                question.setDate(date);
                for (int j = 0; j < sections.size(); ++j) {
                    Section section = sections.get(j);
                    if (section.getTitle() != null && section.getContent() != null && section.getMedia() != null) {
                        question.addSection(section.getTitle(), section.getContent(), section.getMedia());
                    } else if (section.getTitle() != null && section.getContent() != null) {
                        question.addSection(section.getTitle(), section.getContent());
                    } else if (section.getContent() != null && section.getMedia() != null) {
                        question.addSection(section.getContent(), section.getMedia());
                    } else if (section.getMedia() != null) {
                        question.addSection(section.getMedia());
                    }
                }
                for (int j = 0; j < types.size(); ++j) {
                    question.addQuestionType(types.get(j));
                }
                questionMap.put(id, question);
            }
            return questionMap;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Loads all accounts from the JSON file and builds Account objects 
     * 
     * @return Map of UUID to Account 
     */
    private static HashMap<UUID, Account> loadAccounts() {
        try {
            HashMap<UUID, Account> accountMap = new HashMap<UUID, Account>();
            FileReader reader = new FileReader(ACCOUNT_FILE_NAME);
            JSONArray accountsJSON = (JSONArray)new JSONParser().parse(reader);
            for (int i = 0; i < accountsJSON.size(); ++i) {
                JSONObject accountJSON = (JSONObject)accountsJSON.get(i);
                UUID id = UUID.fromString((String)accountJSON.get(ACCOUNT_UUID));
                if (accountMap.containsKey(id)) continue; // Move on to next loop if id was found
                String username = (String)accountJSON.get(ACCOUNT_USERNAME);
                String password = (String)accountJSON.get(ACCOUNT_PASSWORD);
                LocalDate dateOfBirth = LocalDate.parse((String)accountJSON.get(ACCOUNT_DATE_OF_BIRTH));
                String email = (String)accountJSON.get(ACCOUNT_EMAIL);
                String uscid = (String)accountJSON.get(ACCOUNT_USCID);
                String stringTag = (String)accountJSON.get(ACCOUNT_TAG);
                String lastLoginString = (String)accountJSON.get(ACCOUNT_LAST_LOGIN);
                LocalDate lastLoggedIn;

                if (lastLoginString != null && !lastLoginString.isEmpty()) {
                    lastLoggedIn = LocalDate.parse(lastLoginString);
                } else {
                    lastLoggedIn = LocalDate.now();
                }
                String dailyQuestionString = (String)accountJSON.get(ACCOUNT_DAILY);
                UUID dailyQuestionID = null;

                if (dailyQuestionString != null && !dailyQuestionString.isEmpty()) {
                    dailyQuestionID = UUID.fromString(dailyQuestionString);
                }
                Permission accountTag = Enum.valueOf(Permission.class, stringTag.toUpperCase());
                ArrayList<UUID> bookmarkedID = addToUUIDList(accountJSON, ACCOUNT_BOOKMARKED);
                ArrayList<UUID> completedQuestionsID = addToUUIDList(accountJSON, ACCOUNT_COMPLETED_QUESTIONS);
                ArrayList<UUID> inProgressQuestionsID = addToUUIDList(accountJSON, ACCOUNT_IN_PROGRESS_QUESTIONS);
                if (!(accountTag == Permission.STUDENT)){
                    Editor editor = new Editor(username, password, dateOfBirth, email, uscid, id, lastLoggedIn, accountTag);
                    ArrayList<UUID> publishedQuestionsID = addToUUIDList(accountJSON, ACCOUNT_PUBLISHED_QUESTIONS);
                    ArrayList<UUID> unpublishedQuestionsID = addToUUIDList(accountJSON, ACCOUNT_UNPUBLISHED_QUESTIONS);
                    editor.setPublishedQuestionsID(publishedQuestionsID);
                    editor.setUnpublishedQuestionsID(unpublishedQuestionsID);
                    editor.setBookmarkedID(bookmarkedID);
                    editor.setCompletedQuestionsID(completedQuestionsID);
                    editor.setInProgressQuestionID(inProgressQuestionsID);
                    editor.setDailyQuestionID(dailyQuestionID);
                    accountMap.put(id, editor);
                    continue;
                }
                String major = (String)accountJSON.get(ACCOUNT_MAJOR);
                int graduationYear = ((Long)accountJSON.get(ACCOUNT_GRADUATION_YEAR)).intValue();
                int streak = ((Long)accountJSON.get(ACCOUNT_STREAK)).intValue();
                Student student = new Student(username, password, dateOfBirth, email, uscid, id, lastLoggedIn, accountTag, major, graduationYear, streak);
                student.setBookmarkedID(bookmarkedID);
                student.setCompletedQuestionsID(completedQuestionsID);
                student.setInProgressQuestionID(inProgressQuestionsID);
                student.setDailyQuestionID(dailyQuestionID);
                accountMap.put(id, student);
            }
            reader.close();
            return accountMap;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Parses a JSON object into a Comment, including nested replies 
     * 
     * @param commentJSON JSON object representing a comment 
     * @return Parsed Commnet object
     */
    private static Comment parseComment(JSONObject commentJSON) {
        UUID accountID = UUID.fromString((String)commentJSON.get(COMMENT_AUTHOR));
        String content = (String)commentJSON.get(COMMENT_CONTENT);
        int likeCount = ((Long)commentJSON.get(COMMENT_LIKE_COUNT)).intValue();
        int dislikeCount = ((Long)commentJSON.get(COMMENT_DISLIKE_COUNT)).intValue();
        LocalDate date = LocalDate.parse((String)commentJSON.get(COMMENT_DATE));
        ArrayList<Comment> replies = new ArrayList<>();
        JSONArray repliesArray = (JSONArray)commentJSON.get(REPLIES);
        if (repliesArray != null) { // If not null then loop through replies
            for (int i = 0; i < repliesArray.size(); ++i) {
                JSONObject replyJSON = (JSONObject)repliesArray.get(i);
                replies.add(parseComment(replyJSON));
            }
        }
        Comment comment = new Comment(null, content);
        comment.setTempID(accountID);
        comment.setDislikeCount(dislikeCount);
        comment.setLikeCount(likeCount);
        comment.setDate(date);
        return comment;
    }

    /**
     * Parses a JSON object into a Solution, including commetns. 
     * 
     * @param solutionJSON JSON object representing a solution 
     * @return Parsed Solution Object 
     */ 
    private static Solution parseSolution(JSONObject solutionJSON) {
        String title = (String)solutionJSON.get(TITLE);
        String description = (String)solutionJSON.get(SOLUTION_DESCRIPTION);
        ArrayList<Comment> comments = new ArrayList<>();
        JSONArray commentArray = (JSONArray)solutionJSON.get(COMMENTS);
        if (commentArray != null)
            for (int i = 0; i < commentArray.size(); ++i) {
                JSONObject commentJSON = (JSONObject)commentArray.get(i);
                Comment comment = parseComment(commentJSON);
                comments.add(comment);
            }
        Solution solution = new Solution(title, description);
        solution.setComments(comments);
        JSONArray sectionArray = (JSONArray)solutionJSON.get(SECTIONS);
        if (sectionArray != null) {
            for (int i = 0; i < sectionArray.size(); ++i) {
                JSONObject sectionJSON = (JSONObject)sectionArray.get(i);
                Section section = parseSection(sectionJSON);
                if (section.getTitle() != null && section.getContent() != null && section.getMedia() != null) {
                    solution.addSection(section.getTitle(), section.getContent(), section.getMedia());
                } else if (section.getContent() != null && section.getMedia() != null) {
                    solution.addSection(section.getContent(), section.getMedia());
                } else if (section.getMedia() != null) {
                    solution.addSection(section.getMedia());
                } else if (section.getContent() != null) {
                    solution.addSection(section.getContent());
                }
            }
        }
        return solution;

    }

    /**
     * parses a JSON object into a Section
     * 
     * @param sectionJSON JSON object representing a section
     * @return Parsed Section object
     */
    private static Section parseSection(JSONObject sectionJSON) {
        String title = null;
        String content = null;
        Media media = null;
        if (sectionJSON.get(TITLE) != null) {
            title = (String)sectionJSON.get(TITLE);
        }
        if (sectionJSON.get(CONTENT) != null) {
            content = (String)sectionJSON.get(CONTENT);
        }
        if(sectionJSON.get(SECTION_MEDIA) != null) {
            JSONObject mediaJSON = (JSONObject)sectionJSON.get(SECTION_MEDIA);
            media = parseMedia(mediaJSON);
        }
        Section section = new Section(title, content, media);
        return section;
    }

    /**
     * Parses a JSON object into a Media object
     * @param mediaJSON JSON object representing media
     * @return Parsed Media object
     */
    private static Media parseMedia(JSONObject mediaJSON) {
        Media media = new Media();
        String url = (String)mediaJSON.get(URL);
        media.setUrl(url);
        if (mediaJSON.get(IE) != null) {
            String imageExtention = (String)mediaJSON.get(IE);
            media.setPictureExtention(imageExtention);
            return media;
        }
        String videoExtention = (String)mediaJSON.get(VE);
        media.setVideoExtention(videoExtention);
        return media;
    }

    /**
     * Loads all questions from storage and resolves relationships 
     * 
     * @return ArrayLIst of all Question objects
     */
    public static ArrayList<Question> getQuestions() {
        ArrayList<Question> questions = new ArrayList<Question>();
        HashMap<UUID, Question> questionMapping = loadQuestions();
        HashMap<UUID, Account> accountMapping = loadAccounts();

        if (questionMapping == null || accountMapping == null) {
            return questions;
        }

        resolveQuestionsAndCommentWriter(questionMapping, accountMapping);
        addQuestionToAccount(accountMapping, questionMapping);
        questions.addAll(questionMapping.values());
        return questions;
    }
}
