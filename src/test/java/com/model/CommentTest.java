package com.model;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import java.util.UUID;
import org.junit.BeforeClass;
import org.junit.Test;
/**
 * Test class for comment
 * @author Vinkee
 */
public class CommentTest {
    @Test
    public void testCommentReplyEmptyContent() {
        String writerContent = "Solution is:";
        String content = "";
        LocalDate dob = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account account = new Account("","",dob,"","");
        Comment comment = new Comment(account, writerContent);
        comment.addReply(account, content);
        assertEquals(comment.getReplies().size(),0);
    }
    @Test
    public void testCommentReplyNullContent() {
        String writerContent = "Solution is:";
        LocalDate dob = LocalDate.parse("22-03-2006",DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        Account account = new Account("","",dob,"","");
        Comment comment = new Comment(account, writerContent);
        comment.addReply(account, null);
        assertEquals(comment.getReplies().size(),0);
    }
}
