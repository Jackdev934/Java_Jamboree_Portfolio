package com.model;

import org.junit.Test;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertEquals;


/*

+-----------------------------------------------+-----------------------------------------------------------------+
| Test                                          | Reasoning                                                       |
+-----------------------------------------------+-----------------------------------------------------------------+
| Empty Media Object                            | The starting of a new media object should start with no data    |
| Trims with Whitespace                         | input with any extra spaces, spaces should be removed not stored|
| Blank strings become null                     | Empty values shouln't count for media and shouldnt be stored    |                                      |
| Setting URL makes media non-empty             | Adding the URL means the object has data                        |              |
| Setting Video Extension clears picture        | Setting Picture extension clears video                          |
| isVideoType returns mp4                       | Program need to have valid video formats for publishing         |
| isVideoType returns false for invalid type    | Invalid type of media shouldn't be stored as media              |
| isImageType returns jpg                       | program need to have a valid image format for publishing        |
| isImageType works with case sensitivity       | should ignore case sensitivity when checking for media types    |
| isImageType returns false for invalid         | Invalid types of images shouldn't be stored                     |
| hasVideo returns true for valid video         | object should see and accept if valid video is stored           |
| hasVideo returns false for invalid video      | An invalid video should not be stored as a video                |
| hasImage returns true for valid image         | Object should store video if it is valid                        |
| hasImage returns false for invalid image      | Invalid image data should not be stored as a real image         |
| isEmpty returns false when URL exists         | Having a URL means object isn't empty                           |
| isEmpty returns false when video exists       | Having a video mean the object isn't empty                      |
| isEmpty returns false when picture exists     | Having an image mean the object isn't empty                     |
| toString contains sotred values               | Helps verify stored data when there is debugging                | 
+-----------------------------------------------+--------------------------------------------------------------+

*/

/**
 * Testing for Media Class
 * @author Jackdev934
*/ 
public class MediaTest {

    // Tests that a new Media object starts completely empty.
    @Test
    public void defaultConstructorCreatesEmptyMedia() {
        Media media = new Media();

        assertNull(media.getUrl());
        assertNull(media.getVideoExtention());
        assertNull(media.getPictureExtention());
        assertTrue(media.isEmpty());
    }

    // Tests that the constructor trims whitespace from all inputs.
    @Test
    public void constructorTrimsWhitespaceFromInputs() {
        Media media = new Media("  example.com  ", "  mp4  ", "  jpg  ");

        assertEquals("example.com", media.getUrl());
        assertEquals("mp4", media.getVideoExtention());
        assertEquals("jpg", media.getPictureExtention());
    }

    // Tests that blank constructor inputs become null.
    @Test
    public void constructorConvertsBlankStringsToNull() {
        Media media = new Media("   ", "   ", "");

        assertNull(media.getUrl());
        assertNull(media.getVideoExtention());
        assertNull(media.getPictureExtention());
        assertTrue(media.isEmpty());
    }

    // Tests that setting a valid url makes the object no longer empty.
    @Test
    public void setUrlMakesMediaNonEmpty() {
        Media media = new Media();
        media.setUrl("mysite.com");

        assertTrue(media.hasUrl());
        assertFalse(media.isEmpty());
    }

    // Tests that setting a blank url clears the stored url.
    @Test
    public void setUrlWithBlankStringClearsUrl() {
        Media media = new Media("mysite.com", null, null);
        media.setUrl("   ");

        assertNull(media.getUrl());
        assertFalse(media.hasUrl());
    }

    // Tests that setting a video extension removes any image extension already stored.
    @Test
    public void setVideoExtensionClearsPictureExtension() {
        Media media = new Media();
        media.setPictureExtention("jpg");

        media.setVideoExtention("mp4");

        assertEquals("mp4", media.getVideoExtention());
        assertNull(media.getPictureExtention());
        assertTrue(media.hasVideo());
        assertFalse(media.hasImage());
    }

    // Tests that setting a picture extension removes any video extension already stored.
    @Test
    public void setPictureExtensionClearsVideoExtension() {
        Media media = new Media();
        media.setVideoExtention("mp4");

        media.setPictureExtention("jpg");

        assertEquals("jpg", media.getPictureExtention());
        assertNull(media.getVideoExtention());
        assertTrue(media.hasImage());
        assertFalse(media.hasVideo());
    }

    // Tests that mp4 is accepted as a valid video type.
    @Test
    public void isVideoTypeReturnsTrueForMp4() {
        Media media = new Media();

        assertTrue(media.isVideoType("mp4"));
    }

    // Tests that video type checking ignores case.
    @Test
    public void isVideoTypeIsCaseInsensitive() {
        Media media = new Media();

        assertTrue(media.isVideoType("MP4"));
    }

    // Tests that a non-video extension is rejected as a video type.
    @Test
    public void isVideoTypeReturnsFalseForInvalidType() {
        Media media = new Media();

        assertFalse(media.isVideoType("jpg"));
    }

    // Tests that jpg is accepted as a valid image type.
    @Test
    public void isImageTypeReturnsTrueForJpg() {
        Media media = new Media();

        assertTrue(media.isImageType("jpg"));
    }

    // Tests that image type checking ignores case.
    @Test
    public void isImageTypeIsCaseInsensitive() {
        Media media = new Media();

        assertTrue(media.isImageType("JPG"));
    }

    

    // Tests that a non-image extension is rejected as an image type.
    @Test
    public void isImageTypeReturnsFalseForInvalidType() {
        Media media = new Media();

        assertFalse(media.isImageType("mp4"));
    }

    // Tests that hasVideo is true when a valid video extension exists.
    @Test
    public void hasVideoReturnsTrueForValidStoredVideo() {
        Media media = new Media();
        media.setVideoExtention("mp4");

        assertTrue(media.hasVideo());
    }

    // Tests that hasVideo is false when the stored extension is not a real video type.
    @Test
    public void hasVideoReturnsFalseForInvalidStoredVideo() {
        Media media = new Media();
        media.setVideoExtention("hello");

        assertFalse(media.hasVideo());
    }

    // Tests that hasImage is true when a valid image extension exists.
    @Test
    public void hasImageReturnsTrueForValidStoredImage() {
        Media media = new Media();
        media.setPictureExtention("jpg");

        assertTrue(media.hasImage());
    }

    // Tests that hasImage is false when the stored extension is not a real image type.
    @Test
    public void hasImageReturnsFalseForInvalidStoredImage() {
        Media media = new Media();
        media.setPictureExtention("hello");

        assertFalse(media.hasImage());
    }

    // Tests that isEmpty returns false when only a url is stored.
    @Test
    public void isEmptyReturnsFalseWhenUrlExists() {
        Media media = new Media();
        media.setUrl("example.com");

        assertFalse(media.isEmpty());
    }

    // Tests that isEmpty returns false when only a video extension is stored.
    @Test
    public void isEmptyReturnsFalseWhenVideoExists() {
        Media media = new Media();
        media.setVideoExtention("mp4");

        assertFalse(media.isEmpty());
    }

    // Tests that isEmpty returns false when only a picture extension is stored.
    @Test
    public void isEmptyReturnsFalseWhenPictureExists() {
        Media media = new Media();
        media.setPictureExtention("jpg");

        assertFalse(media.isEmpty());
    }

    // Tests that toString includes the values currently stored in the object.
    @Test
    public void toStringContainsStoredFieldValues() {
        Media media = new Media("site.com", "mp4", "jpg");
        String output = media.toString();

        assertTrue(output.contains("site.com"));
        assertTrue(output.contains("mp4"));
        assertTrue(output.contains("jpg"));
    }
}