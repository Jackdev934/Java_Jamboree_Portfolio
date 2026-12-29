package com.model;

/**
* represents a section within a question 
* 
* A Section contains textual content and may optionally 
* include a title associated Media, Sections are used to organize
* information within a question, such as explanations, examples, or 
* suporting material 
* 
* different contructiors allowed flexible creation of sections with 
* varying combinations of title content and media 
* 
* @author Jackdev934
*/

public class Section {


    private String title;
    private String content;
    private Media media;

    /** 
     * Contructs a Section with a title and content 
     * 
     * @param title the title of the section 
     * @param content the content of the section 
     */

    public Section(String title, String content) {
        this.title = title;
        this.content = content;
    }

    /**
     * contructs Section with only context 
     * @param content the content of the section 
     */

    public Section (String content) {
        this.content = content;

    }

    /** 
     * contructs a section with only media 
     * 
     * @param media the media associated with the section 
     */
    public Section (Media media) {
        this.media = media;
    }

    /**
     * constructs a section with content and media 
     * 
     * @param content the content of the section 
     * @param media the media associated withthe section 
     */
    public Section (String content, Media media) {
        this.content = content;
        this.media = media;
    }

    /**
     * contructs a section with title, content, and media 
     * 
     * only non-null values are assigned 
     * 
     * @param title the title of the section 
     * @param content the content of the section 
     * @param media the media associated with the section 
     */
    public Section ( String title, String content, Media media) {
        if(title != null)
            this.title = title;
        if(content != null)
            this.content = content;
        if(media != null)
            this.media = media;
    }
    
    /**
     * returns the title of the section 
     * 
     * @return the section title 
     */
    public String getTitle() {
        return title;
    }

    /**
     * returns the content of the section
     *  
     * @return the section content 
     */

    public String getContent() {
        return content;
    }

    /**
     * Returns the media associated with the section 
     * 
     * @return the media object, or null if none exists 
     */
    public Media getMedia() {
        return media;
    }

    /**
     * sets the title of section 
     * 
     * @param title the new title 
     */
     public void setTitle(String title) {
        this.title = title;
    }

    /**
     * sets the content of the section 
     * 
     * @param content the new content 
     */
    public void setContent(String content) {
        this.content = content;
    }

    /**
     * sets the media associated wiht the seciton 
     * 
     * @param media the new media object 
     */
    public void setMedia(Media media) {
        this.media = media;
    }

    /**
     * determines whether this section contains media 
     * 
     * @return true if media is present; false otherwise
     */
    public boolean hasMedia() {
        return media != null;
    }

    /**
     * returns a string representation of this section 
     * 
     * @return a string describing the section 
     */
    @Override
    public String toString() {
        return title + "\n" + content;
    }
}