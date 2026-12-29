package com.model;

/**
 * represents media content associated with question or section 
 * 
 * A Media object stores a URL along with either a video extenstion 
 * or an image extension. Only one type of media (video or image) is intended 
 * to be active at a time 
 * 
 * this class provides utility methods to validate media types, check for the 
 * presense of media, and ensures clean input values 
 * 
 * @author Jackdev934
 */
public class Media {

    private String url;
    private String videoExtention; 
    private String pictureExtention;

    // contructs empty media object with no URL or extensions 
    public Media() {
        this.url = null;
        this.videoExtention = null;
        this.pictureExtention = null;
    }

    /**
     * contructs a Media object with the specificed URL and extensions 
     * 
     * All input values are cleaned trimmed and validated before assignemtn 
     * 
     * @param url the URL of the media content
     * @param videoExtention the video extension
     * @param pictureExtention the image extension
     */
    public Media(String url, String videoExtention, String pictureExtention) {
        this.url = clean(url);
        this.videoExtention = clean(videoExtention);
        this.pictureExtention = clean(pictureExtention);
    }

    /**
     * Returns the media URL 
     * 
     * @return the URL, or null if not set 
     */
    public String getUrl() {
        return url;
    }

    /**
     * returns the video file extension (if present)
     * 
     * @returns the video extension, or null if not set 
     */
    public String getVideoExtention() {
        return videoExtention;
    }

    /**
     * returns the image file extension (if present)
     * @return the image extension, or null if not set
     */
    public String getPictureExtention() {
        return pictureExtention;
    }

    /**
     * Sets the media URL.
     * @param url the URL to set, or null to clear the URL
     */
    public void setUrl(String url) {
        this.url = clean(url);
    }

    /**
     * Sets the video file extension 
     * 
     * if a valid video extension is set, the image extension is cleared 
     * to ensure only one media type is active 
     * 
     * @param videoExtention the video extension to set, or null to clear the video extension
     */
    public void setVideoExtention(String videoExtention) {
        this.videoExtention = clean(videoExtention);
        if (this.videoExtention != null) {
            this.pictureExtention = null;
        }
    }

    /**
     * Sets the image file extension
     * if valid image extension is set, video extension is cleared 
     * to ensure only one media type is active 
     * @param pictureExtention
     */
    public void setPictureExtention(String pictureExtention) {
        this.pictureExtention = clean(pictureExtention);
        if (this.pictureExtention != null) {
            this.videoExtention = null;
        }
    }

    /**
     * determines whether the given extension is a valid video type 
     * 
     * @param extension the file extension to check 
     * @return true if the extension is a valid video type; false otherwise
     */
    public boolean isVideoType(String extension) {
        if (extension == null) return false;
        extension = extension.toLowerCase();
        return extension.equals("mp4") || extension.equals("mov") || extension.equals("avi");
    }

    /**
     * determines whether the given extensions is a valid image type
     * 
     * @param extension the file extention to check 
     * @return true if the extension is a valid image type; false otherwise
     */
    public boolean isImageType(String extension) {
        if (extension == null) return false;
        extension = extension.toLowerCase();
        return extension.equals("jpg") || extension.equals("jpeg")
            || extension.equals("png") || extension.equals("gif");
    }

    /**
     * Checks if this media has an associated video.
     * @return true if a valid video extension is set; false otherwise
     */
    public boolean hasVideo() {
        return isVideoType(videoExtention);
    }


    /**
     * Checks if this media has an associated image.
     * @return true if a valid image extension is set; false otherwise
     */
    public boolean hasImage() {
        return isImageType(pictureExtention);
    }

    /**
     * Checks if this media has an associated URL.
     * @return true if a URL is set; false otherwise
     */
    public boolean hasUrl() {
        return url != null;
    }

    /**
     * Checks if this media object has no URL or valid extensions set.
     * @return true if no media content is set; false otherwise
     */
    public boolean isEmpty() {
        return url == null && videoExtention == null && pictureExtention == null;
    }

    /**
     * cleans string value by trimming whitespace and converting empty strings to null 
     * 
     * @param value string to clean 
     * @return cleaned string, or null if input is null or empty after trimming
     */
    private String clean(String value) {
        if (value == null) return null;
        value = value.trim();
        return value.isEmpty() ? null : value;
    }


    /**
     * returns a string representations of this media object 
     * 
     * @return a string representation of this media object, including URL and extensions
     */
    @Override
    public String toString() {
        return "Media [url=" + url
            + ", videoExtention=" + videoExtention
            + ", pictureExtention=" + pictureExtention + "]";
    }
}