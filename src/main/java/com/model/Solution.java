package com.model;

import java.util.ArrayList;

/**
 * represents a solution  to a question 
 * 
 * A Solution contains a title, description, a list of Section 
 * objects for structured content, and a list of 
 * Commnet objects for user interaction 
 * 
 * solutions support adding, editing, and removing sections, as well as managing 
 * comments associated with the solution
 * 
 * @author jackdev934
 */
public class Solution {
    private String title;
    private String description;
    private ArrayList<Section> sections;
    private ArrayList<Comment> comments;

    /**
     * contructs a solution with a title and description 
     * 
     * initilaizes empty lists for sections and comments 
     * 
     * @param title th etitle of the solution 
     * @param description the description of the solution 
     */
    public Solution(String title, String description) {
        this.title = title;
        this.description = description;
        this.sections = new ArrayList<Section>();
        this.comments = new ArrayList<Comment>();
    }

    /**
     * adds a new section with title, content, and media 
     * 
     * @param title the section title 
     * @param content the section content  
     * @param media the associated media 
     */
    public void addSection(String title, String content, Media media) {
        this.sections.add(new Section(title, content, media));
    }

    /**
     * adds new section with content only 
     * 
     * @param content the section content 
     */
    public void addSection(String content) {
        this.sections.add(new Section(content));
    }

    /**
     * adds a new section with media only
     * 
     * @param media the media associated with the section
     */

    public void addSection(Media media) {
        this.sections.add(new Section(media));
    }

    /**
     * adds a new section with content and media
     * 
     * @param content the section content
     * @param media the media associated with the section
     */
    public void addSection(String content, Media media) {
        this.sections.add(new Section(content, media));
    }
    /**
     * adds a new section with the title and content
     * @param title the title of the section
     * @param content the content of the section
     */
    public void addSection(String title, String content) {
        this.sections.add(new Section(title, content));
    }

    /**
     * edits an existing section by replacing it with the given reference 
     * 
     * if the seciton is null, no action is taken. The method 
     * searches for the same reference and replaces it if found 
     * 
     * @param section the section to update 
     */
    public void editSection(Section section) {
        
        //if the same section reference found replace it
        if (section == null) return; 

        for(int i = 0; i < sections.size(); i++) { 
            if(sections.get(i) == section) { 
                sections.set(i, section); 
                return; 
            }
        }
    }

    /**
     * removes a section from teh solution
     * 
     * @param section the section to remove
     */
    public void removeSection(Section section) {
        if ( section == null) return;
        this.sections.remove(section);
    }

    /**
     * adds comment to the solution 
     * 
     * if writer is null, or content is null or blank 
     * no comment is added 
     * 
     * @param writer the account creating the comment 
     * @param content the content of the comment 
     */
    public void addComment(Account writer, String content) {
        // Prevent balnk or null comment 
        if (writer == null || content == null || content.trim().isEmpty()) return;

        this.comments.add(new Comment(writer, content));


    }

    /**
     * edits an exisitng comment 
     * 
     * if the writer, content, or comment is invalid, no action is takem 
     * if the comment exists in the list, its content is updated
     * 
     * @param writer the account attempting to edit the comment 
     * @param content the new content for the comment 
     * @param comment the comment to edit 
     */
    public void editComment(Account writer, String content, Comment comment) {
        // only edit if comment exists and new content valid
        if (writer == null || content == null || content.trim().isEmpty() || comment == null) return;

        int index = comments.indexOf(comment);
        if (index >= 0) {
            comments.get(index).setContent(content);
        }
    }

    /**
     * deletes a comment from the solution 
     * 
     * @param writer the account attmepting to delete the comment 
     * @param comment the comment to delete 
     */
    public void deleteComment(Account writer, Comment comment) {
        if (comment == null) return;
        this.comments.remove(comment);
    }

    /**
     * returns the title of the solution 
     * 
     * @return the solution title 
     */
    public String getTitle() {
        return title;
    }

    /**
     * returns the description of the solution 
     * 
     * @return the solution description 
     */
    public String getDescription() {
        return description;
    }

    /**
     * returns the list of sections in the solution 
     * 
     * @return the list of sections 
     */
    public ArrayList<Section> getSections() {
        return sections;
    }

    /**
     * Returns the list of comments on the solution
     * 
     * @return the list of comments
     */
    public ArrayList<Comment> getComments() {
        return comments;
    }

    /**
     * Sets the list of commnets for the solution
     * 
     * if null is proveided, an empty list is assigned to prevent 
     * null reference issues 
     * 
     * @param comments the new list of comments 
     */
    public void setComments(ArrayList<Comment> comments) {
        // makes sure existiing comments ont become null
        this.comments = (comments != null) ? comments : new ArrayList<Comment>();
    }

    public String toString() {
        //for(int i = 0; i < section.size(); i++)
        return title + "\n" + description + "\n" + sections;
    }
}