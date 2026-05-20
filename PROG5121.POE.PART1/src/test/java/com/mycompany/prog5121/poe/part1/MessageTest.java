package com.mycompany.prog5121.poe.part1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    @Test
    public void testMessageIDIsCreated() {
        Message msg = new Message(1, "+27831234567", "Hi Dezlan can you join us tonight");
        assertTrue(msg.checkMessageID());
    }

    @Test
    public void testCorrectRecipientCell() {
        Message msg = new Message(1, "+27831234567", "Hi Dezlan can you join us tonight");
        assertTrue(msg.checkRecipientCell());
    }

    @Test
    public void testIncorrectRecipientCell() {
        Message msg = new Message(1, "0831234567", "Hi Dezlan can you join us tonight");
        assertFalse(msg.checkRecipientCell());
    }

    @Test
    public void testMessageLengthAccepted() {
        Message msg = new Message(1, "+27831234567", "Hi Dezlan can you join us tonight");
        assertTrue(msg.checkMessageLength());
    }

    @Test
    public void testMessageLengthRejected() {
        String longMessage = "A".repeat(251);
        Message msg = new Message(1, "+27831234567", longMessage);
        assertFalse(msg.checkMessageLength());
    }

    @Test
    public void testTotalMessages() {
        Message msg = new Message(2, "+27831234567", "Hi Dezlan can you join us tonight");
        assertEquals(2, msg.returnTotalMessages());
    }
}