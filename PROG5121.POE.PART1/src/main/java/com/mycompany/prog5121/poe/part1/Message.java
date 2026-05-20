package com.mycompany.prog5121.poe.part1;

import javax.swing.JOptionPane;
import java.util.Random;

public class Message {

    private String messageID;
    private int numMessagesSent;
    private String recipient;
    private String message;
    private String messageHash;

    public Message(int numMessagesSent, String recipient, String message) {
        this.numMessagesSent = numMessagesSent;
        this.recipient = recipient;
        this.message = message;
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
    }

    // Generate random 10-digit ID
    private String generateMessageID() {
        Random random = new Random();
        long number = 1000000000L + (long)(random.nextDouble() * 9000000000L);
        return String.valueOf(number);
    }

    // Check message ID
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    // Check recipient number
    public boolean checkRecipientCell() {
        return recipient.matches("^\\+27\\d{9}$");
    }

    // Create message hash
    public String createMessageHash() {

        String[] words = message.split(" ");

        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();

        return messageID.substring(0, 2) + ":" +
                numMessagesSent + ":" +
                firstWord + lastWord;
    }

    // Validate message length
    public boolean checkMessageLength() {
        return message.length() <= 250;
    }

    // Send/store/disregard menu
    public String sentMessage() {

        String option = JOptionPane.showInputDialog(
                """
                Choose an option:
                
                1) Send Message
                2) Disregard Message
                3) Store Message to send later
                """
        );

        switch (option) {

            case "1":
                return "Message successfully sent.";

            case "2":
                return "Press 0 to delete the message.";

            case "3":
                return "Message successfully stored.";

            default:
                return "Invalid option selected.";
        }
    }

    // Print message details
    public String printMessages() {

        return """
               Message ID: """ + messageID +
               "\nMessage Hash: " + messageHash +
               "\nRecipient: " + recipient +
               "\nMessage: " + message;
    }

    // Return total messages
    public int returnTotalMessages() {
        return numMessagesSent;
    }
}