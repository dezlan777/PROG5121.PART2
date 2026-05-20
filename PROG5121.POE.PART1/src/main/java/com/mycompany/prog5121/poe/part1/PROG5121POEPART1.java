package com.mycompany.prog5121.poe.part1;

import javax.swing.JOptionPane;

public class PROG5121POEPART1 {

    public static void main(String[] args) {

        Login login = new Login();

        String username;
        String password;
        String cellPhone;

        // USERNAME
        do {
            username = JOptionPane.showInputDialog(
                    "Enter username (must contain _ and be max 5 characters):");

            if (username == null) {
                exitProgram();
            }

            if (!login.checkUserName(username)) {

                JOptionPane.showMessageDialog(null,
                        "Username is not correctly formatted.\n"
                        + "Please ensure that your username contains an underscore "
                        + "and is no more than five characters in length.");
            }

        } while (!login.checkUserName(username));

        // PASSWORD
        do {

            password = JOptionPane.showInputDialog(
                    "Enter password (min 8 chars, capital, number, special char):");

            if (password == null) {
                exitProgram();
            }

            if (!login.checkPasswordComplexity(password)) {

                JOptionPane.showMessageDialog(null,
                        "Password is not correctly formatted.\n"
                        + "Please ensure that the password contains at least "
                        + "eight characters, a capital letter, a number, and a special character.");
            }

        } while (!login.checkPasswordComplexity(password));

        // CELL NUMBER
        do {

            cellPhone = JOptionPane.showInputDialog(
                    "Enter phone number with +27:");

            if (cellPhone == null) {
                exitProgram();
            }

            if (!login.checkCellPhoneNumber(cellPhone)) {

                JOptionPane.showMessageDialog(null,
                        "Cell phone number incorrectly formatted "
                        + "or does not contain international code.");
            }

        } while (!login.checkCellPhoneNumber(cellPhone));

        // REGISTER
        JOptionPane.showMessageDialog(null,
                login.registerUser(username, password, cellPhone));

        // LOGIN
        String loginUser = JOptionPane.showInputDialog("Enter username to login:");

        String loginPass = JOptionPane.showInputDialog("Enter password to login:");

        boolean loginStatus = login.loginUser(loginUser, loginPass);

        JOptionPane.showMessageDialog(null,
                login.returnLoginStatus(loginStatus));

        // PART 2 STARTS HERE

        if (loginStatus) {

            JOptionPane.showMessageDialog(null,
                    "Welcome to QuickChat.");

            int totalMessages = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "How many messages would you like to send?"));

            int messagesSent = 0;

            while (true) {

                String menu = JOptionPane.showInputDialog(
                        """
                        Choose an option:
                        
                        1) Send Messages
                        2) Show recently sent messages
                        3) Quit
                        """
                );

                switch (menu) {

                    case "1":

                        if (messagesSent >= totalMessages) {

                            JOptionPane.showMessageDialog(null,
                                    "You have reached your message limit.");

                            break;
                        }

                        String recipient = JOptionPane.showInputDialog(
                                "Enter recipient cell number:");

                        String messageText = JOptionPane.showInputDialog(
                                "Enter your message:");

                        Message msg = new Message(
                                messagesSent + 1,
                                recipient,
                                messageText);

                        // CHECK RECIPIENT
                        if (!msg.checkRecipientCell()) {

                            JOptionPane.showMessageDialog(null,
                                    "Cell phone number incorrectly formatted.");

                            break;
                        }

                        // CHECK MESSAGE LENGTH
                        if (!msg.checkMessageLength()) {

                            JOptionPane.showMessageDialog(null,
                                    "Please enter a message of less than 250 characters.");

                            break;
                        }

                        else {

                            JOptionPane.showMessageDialog(null,
                                    "Message sent.");

                            JOptionPane.showMessageDialog(null,
                                    msg.sentMessage());

                            JOptionPane.showMessageDialog(null,
                                    msg.printMessages());

                            messagesSent++;
                        }

                        break;

                    case "2":

                        JOptionPane.showMessageDialog(null,
                                "Coming Soon.");

                        break;

                    case "3":

                        JOptionPane.showMessageDialog(null,
                                "Total messages sent: " + messagesSent);

                        System.exit(0);

                        break;

                    default:

                        JOptionPane.showMessageDialog(null,
                                "Invalid option.");
                }
            }
        }
    }

    public static void exitProgram() {

        JOptionPane.showMessageDialog(null,
                "Program cancelled.");

        System.exit(0);
    }
}