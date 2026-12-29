package com.model;

import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 * The Section testing class
 * @author Selvin333
 */
public class SectionTest {

    /**
     * Test for the Section all-arguments constructor
     */
    @Test
    public void testSectionAllArgsConstructor() {
        Media media = new Media("image.png", "png", "");
        Section section = new Section("Title", "Content", media);
        assertTrue(section!=null);
    }

    /**
     * Test for the Section all-string arguments constructor
     */
    @Test
    public void testSectionStringArgsConstructor() {
        Section section = new Section("Title", "content");
        assertTrue(section!=null);
    }

    /**
     * Test for the Section content-only constructor
     */
    @Test
    public void testSectionContentArgConstructor() {
        Section section = new Section("Content");
        assertTrue(section!=null);
    }

    /**
     * Test for the Section content and media constructor
     */
    @Test
    public void testSectionContentMediaArgsConstructor() {
        Media media = new Media("image.png", "png", "");
        Section section = new Section("Content", media);
        assertTrue(section!=null);
    }

    /**
     * Test for the Section media-only constructor
     */
    @Test
    public void testSectionMediaArgConstructor() {
        Media media = new Media("image.png", "png", "");
        Section section = new Section(media);
        assertTrue(section!=null);
    }

    /**
     * Test for the Section all-arguments constructor with null values
     */
    @Test
    public void testSectionAllNullArgsConstructor() {
        Section section = new Section(null, null, null);
        assertTrue(section==null);
    }

    /**
     * Test for the Section all-string arguments constructor with null values
     */
    @Test
    public void testSectionTwoNullArgsConstructor() {
        Media media = null;
        Section section = new Section(null, media);
        assertTrue(section==null);
    }

    @Test
    public void testSectionNullMediaArgConstructor() {
        Media media = null;
        Section section = new Section(media);
        assertTrue(section==null);
    }

    @Test
    public void testSectionNullContentArgsConstructor() {
        String content = null;
        Section section = new Section(content);
        assertTrue(section==null);
    }

    @Test
    public void testSectionHasMedia() {
        Media media = new Media("image.png", "png", "");
        Section section = new Section(media);
        assertTrue(section.hasMedia());
    }

    @Test
    public void testSectionHasNoMedia() {
        Section section = new Section("Content");
        assertTrue(!section.hasMedia());
    }
}
