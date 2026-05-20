package com.mycompany.prog5121.poe.part1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    @Test
    public void testCorrectUsername() {
        Login login = new Login();
        assertTrue(login.checkUserName("ab_1"));
    }

    @Test
    public void testIncorrectUsername() {
        Login login = new Login();
        assertFalse(login.checkUserName("abcdef"));
    }

    @Test
    public void testCorrectPassword() {
        Login login = new Login();
        assertTrue(login.checkPasswordComplexity("Password1!"));
    }

    @Test
    public void testIncorrectPassword() {
        Login login = new Login();
        assertFalse(login.checkPasswordComplexity("password"));
    }

    @Test
    public void testCorrectCellNumber() {
        Login login = new Login();
        assertTrue(login.checkCellPhoneNumber("+27831234567"));
    }

    @Test
    public void testIncorrectCellNumber() {
        Login login = new Login();
        assertFalse(login.checkCellPhoneNumber("0831234567"));
    }

    @Test
    public void testLoginSuccessful() {
        Login login = new Login();
        login.registerUser("ab_1", "Password1!", "+27831234567");
        assertTrue(login.loginUser("ab_1", "Password1!"));
    }

    @Test
    public void testLoginFailed() {
        Login login = new Login();
        login.registerUser("ab_1", "Password1!", "+27831234567");
        assertFalse(login.loginUser("wrong", "wrong"));
    }
}