package com.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;


/**
* represents a comment made by a user on a question or solution
* 
* A comment stores information about the author, content
* reaction counts (likes/dislikes), creation date, and any replies.
* Comments can be nested through replies, allowing for threaded discussions
* 
* Each comment may also have a temporary ID used for tracking or 
* identification purposes within the system 
*
* @author Jackdev934
*/
public class Comment {
    private Account writer;
    private String content;
    private int likeCount;
    private int dislikeCount;
    private LocalDate date;
    private ArrayList<Comment> replies;
    private UUID tempID;

    /**
     * Contructs a new comment with the given wirter and content
     * 
     * the comment is initializedwiht zero likes/dislikes, the current date, 
     * and an empty list of replies
     * 
     * @param writer the account creating the comment
     * @param content the text content of the comment 
     */
    public Comment(Account writer, String content) {
        this.writer = writer;
        this.content = content;
        this.likeCount = 0;
        this.dislikeCount = 0;
        this.date = LocalDate.now();
        this.replies = new ArrayList<>();
    }

    /**
     * Sets the writer (author) of this comment 
     * @param writer the new writer
     */
    public void setWriter(Account writer) {this.writer = writer;}
    
    /**
     * Increments the like count of this comment by one 
     */
    public void addLike() {
        this.likeCount++;
    }

    /**
     * Increments the dislike count of this comment by one 
     */
    public void addDislike() {
        this.dislikeCount++;
    }

    /**
     * Decrements the like count of this comment by one 
     */
    public void removeLike() {
        if (this.likeCount > 0) {
            this.likeCount--;
        }
    }

    /**
     * Decrements the dislike count of this comment by one 
     */
    public void removeDislike() {
        if (this.dislikeCount > 0) {
            this.dislikeCount--;
        }
    }

    /**
     * Adds a reply to this comment
     * 
     * If the qriter or content is invalid (null or blank), no reply is added 
     * 
     * @param writer the account creating the reply
     * @param content the text content of the reply
     */
    public void addReply(Account writer, String content) {
        if (writer == null || content == null || content.trim().isEmpty()) return;

        if (replies == null) {
            replies = new ArrayList<>();
        }

        replies.add(new Comment(writer, content));
    }

    /**
     * returns the account that wrote this comment 
     * @return the comment writer
     */
    public Account getWriter() {
        return writer;
    }

    /**
     * Returns the content of this comment 
     * @return the comment content
     */
    public String getContent() {
        return content;
    }

    /**
     * Returns the number of likes on this comment
     * @return the like count
     */
    public int getLikeCount() {
        return likeCount;
    }

    /**
     * Returns the number of dislikes on this comment
     * @return the dislike count
     */
    public int getDislikeCount() {
        return dislikeCount;
    }

    /**
     * Returns the date thios comment was created
     * @return the creation date
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Returns the list of replies to this comment 
     * 
     * @return the list of replies
     */
    public ArrayList<Comment> getReplies() {
        return replies;
    }

    /**
     * Sets the content of thsi comment 
     * @param content the new content
     */
    public void setContent(String content) {
        this.content = content;
    }

    /**
     * Setsthe temporary ID for this comment 
     * 
     * @param id the UUID assign 
     */
    public void setTempID(UUID id) {
        this.tempID = id;
    }

    /**
     * Returns the temporart ID of this comment 
     * 
     * @return the temporary UUID
     */
    public UUID getTempID() {
        return this.tempID;
    }

    /**
     * Sets the like count for this comment 
     * @param Like the new like count
     */
    public void setLikeCount(int Like) {
        this.likeCount = Like;
    }

    /**
     * Sets the disike count for this comment
     * @param Dislike the new dislike count 
     */
    public void setDislikeCount(int Dislike) {
        this.dislikeCount = Dislike;
    }

    /**
     * Sets the data of this comment 
     * @param date new date 
     */
    public void setDate(LocalDate date) {
        this.date = date;
    }
}