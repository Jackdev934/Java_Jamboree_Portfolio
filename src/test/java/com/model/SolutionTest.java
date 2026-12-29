package com.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * The Solution testing class
 * @author Alec Williams
 */
public class SolutionTest {
    private Account account = new Account("bWhite", "bobbyB123!", LocalDate.now(), "bobbyWhite@gmail.com", "V12341234");
    private Solution solution = new Solution("Binary Search", "Use two pointers to search the array.");

    /**
     * Test for creating a solution
     */
    @Test
    public void testSolutionConstructor() {
        assertEquals("Binary Search", solution.getTitle());
        assertEquals("Use two pointers to search the array.", solution.getDescription());
        assertNotNull(solution.getSections());
        assertNotNull(solution.getComments());
        assertTrue(solution.getSections().isEmpty());
        assertTrue(solution.getComments().isEmpty());
    }

    /**
     * Test for adding a section with title and content
     */
    @Test
    public void testAddSectionTitleAndContent() {
        solution.addSection("Step 1", "Split the array in half.");
        assertEquals(1, solution.getSections().size());
    }

    /**
     * Test for adding a comment to a solution
     */
    @Test
    public void testAddCommentValid() {
        solution.addComment(account, "This explanation is helpful.");
        assertEquals(1, solution.getComments().size());
        assertEquals("This explanation is helpful.", solution.getComments().get(0).getContent());
    }

    /**
     * Test for adding an empty comment to a solution
     */
    @Test
    public void testAddCommentEmpty() {
        solution.addComment(account, "");
        assertTrue(solution.getComments().isEmpty());
    }

    /**
     * Test for adding a null comment to a solution
     */
    @Test
    public void testAddCommentNull() {
        solution.addComment(account, null);
        assertTrue(solution.getComments().isEmpty());
    }

    /**
     * Test for editing a comment in a solution
     */
    @Test
    public void testEditCommentValid() {
        solution.addComment(account, "Old comment.");
        Comment comment = solution.getComments().get(0);
        solution.editComment(account, "New comment.", comment);
        assertEquals("New comment.", solution.getComments().get(0).getContent());
    }

    /**
     * Test for editing a comment with blank content
     */
    @Test
    public void testEditCommentBlankContent() {
        solution.addComment(account, "Old comment.");
        Comment comment = solution.getComments().get(0);
        solution.editComment(account, "", comment);
        assertFalse(solution.getComments().get(0).getContent().equals(""));
        assertEquals("Old comment.", solution.getComments().get(0).getContent());
    }

    /**
     * Test for deleting a comment from a solution
     */
    @Test
    public void testDeleteComment() {
        solution.addComment(account, "Delete this comment.");
        Comment comment = solution.getComments().get(0);
        solution.deleteComment(account, comment);
        assertFalse(solution.getComments().contains(comment));
    }

    /**
     * Test for setting comments to null
     */
    @Test
    public void testSetCommentsNull() {
        solution.setComments(null);
        assertNotNull(solution.getComments());
        assertTrue(solution.getComments().isEmpty());
    }

    /**
     * Test for adding a comment with a null writer
     */
    @Test
    public void testAddCommentNullWriter() {
        solution.addComment(null, "This should not be added.");
        assertTrue(solution.getComments().isEmpty());
    }

    /**
     * Test for editing a comment not in the solution comment list
     */
    @Test
    public void testEditCommentNotInList() {
        Comment comment = new Comment(account, "Not stored.");
        solution.editComment(account, "Edited", comment);
        assertTrue(solution.getComments().isEmpty());
    }

    /**
     * Test for deleting a null comment
     */
    @Test
    public void testDeleteNullComment() {
        solution.addComment(account, "Keep this comment.");
        solution.deleteComment(account, null);
        assertEquals(1, solution.getComments().size());
    }

    /**
     * Test for removing a null section
     */
    @Test
    public void testRemoveNullSection() {
        solution.addSection("Step 1", "Split the array.");
        solution.removeSection(null);
        assertEquals(1, solution.getSections().size());
    }

    /**
     * Test for adding a section with content only
     */
    @Test
    public void testAddSectionContentOnly() {
        solution.addSection("This is section content only.");
        assertEquals(1, solution.getSections().size());
    }

    /**
     * Test for adding a section with null content only
     */
    @Test
    public void testAddSectionNullContentOnly() {
        solution.addSection((String) null);
        assertEquals(1, solution.getSections().size());
    }

    /**
     * Test for adding a section with null media
     */
    @Test
    public void testAddSectionNullMediaOnly() {
        solution.addSection((Media) null);
        assertEquals(1, solution.getSections().size());
    }

    /**
     * Test for adding a section with null title and content
     */
    @Test
    public void testAddSectionNullTitleAndContent() {
        solution.addSection((String) null, (String) null);
        assertEquals(1, solution.getSections().size());
    }

        /**
     * Test for adding a section with media only
     */
    @Test
    public void testAddSectionMediaOnly() {
        Media media = new Media();
        media.setUrl("image.png");
        solution.addSection(media);
        assertEquals(1, solution.getSections().size());
    }

    /**
     * Test for adding a section with content and media
     */
    @Test
    public void testAddSectionContentAndMedia() {
        Media media = new Media();
        media.setUrl("video.mp4");
        solution.addSection("Watch this explanation.", media);
        assertEquals(1, solution.getSections().size());
    }

    /**
     * Test for adding a section with title, content, and media
     */
    @Test
    public void testAddSectionTitleContentAndMedia() {
        Media media = new Media();
        media.setUrl("diagram.png");
        solution.addSection("Step 1", "Read the diagram.", media);
        assertEquals(1, solution.getSections().size());
    }

    /**
     * Test for editing a null section
     */
    @Test
    public void testEditNullSection() {
        solution.addSection("Step 1", "Original content.");
        solution.editSection(null);
        assertEquals(1, solution.getSections().size());
    }

    /**
     * Test for editing an existing section
     */
    @Test
    public void testEditExistingSection() {
        solution.addSection("Step 1", "Original content.");
        Section section = solution.getSections().get(0);
        solution.editSection(section);
        assertEquals(1, solution.getSections().size());
        assertTrue(solution.getSections().contains(section));
    }

    /**
     * Test for removing an existing section
     */
    @Test
    public void testRemoveSection() {
        solution.addSection("Step 1", "Remove this section.");
        Section section = solution.getSections().get(0);
        solution.removeSection(section);
        assertFalse(solution.getSections().contains(section));
    }

    /**
     * Test for editing a comment with a null writer
     */
    @Test
    public void testEditCommentNullWriter() {
        solution.addComment(account, "Old comment.");
        Comment comment = solution.getComments().get(0);
        solution.editComment(null, "Edited comment.", comment);
        assertEquals("Old comment.", solution.getComments().get(0).getContent());
    }

    /**
     * Test for editing a comment with null content
     */
    @Test
    public void testEditCommentNullContent() {
        solution.addComment(account, "Old comment.");
        Comment comment = solution.getComments().get(0);
        solution.editComment(account, null, comment);
        assertEquals("Old comment.", solution.getComments().get(0).getContent());
    }

    /**
     * Test for editing a null comment
     */
    @Test
    public void testEditNullComment() {
        solution.addComment(account, "Old comment.");
        solution.editComment(account, "Edited comment.", null);
        assertEquals("Old comment.", solution.getComments().get(0).getContent());
    }

    /**
     * Test for deleting a comment not in the list
     */
    @Test
    public void testDeleteCommentNotInList() {
        solution.addComment(account, "Keep this comment.");
        Comment comment = new Comment(account, "Not in list.");
        solution.deleteComment(account, comment);
        assertEquals(1, solution.getComments().size());
    }

    /**
     * Test for setting comments with a valid list
     */
    @Test
    public void testSetCommentsValidList() {
        ArrayList<Comment> comments = new ArrayList<Comment>();
        comments.add(new Comment(account, "First comment."));
        solution.setComments(comments);
        assertEquals(1, solution.getComments().size());
        assertEquals("First comment.", solution.getComments().get(0).getContent());
    }

    /**
     * Test for solution toString
     */
    @Test
    public void testToString() {
        String output = solution.toString();
        assertTrue(output.contains("Binary Search"));
        assertTrue(output.contains("Use two pointers to search the array."));
    }

}