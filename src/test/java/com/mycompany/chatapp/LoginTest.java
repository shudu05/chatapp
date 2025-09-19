/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.chatapp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_Lab
 */
public class LoginTest {
    
    public LoginTest() {
    }


    /**
     * Test of checkUsername method, of class Login.
     */
    @org.junit.jupiter.api.Test
    public void testCheckUsername() {
        System.out.println("checkUsername");
        String username = "kyl_1";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkUsername(username);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkPasswordComplexity method, of class Login.
     */
    @org.junit.jupiter.api.Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "Ch&&sec@ke99!";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkPasswordComplexity(password);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkCellphonenumber method, of class Login.
     */
    @org.junit.jupiter.api.Test
    public void testCheckCellphonenumber() {
        System.out.println("checkCellphonenumber");
        String number = "+27636305309";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkCellphonenumber(number);
        assertEquals(expResult, result);
    }

    /**
     * Test of registerUSER method, of class Login.
     */
    @org.junit.jupiter.api.Test
    public void testRegisterUSER() {
        System.out.println("registerUSER");
        String username = "Shu_d";
        String password = "Mashuduu@05";
        String number = "+27636305309";
        Login instance = new Login();
        String expResult = "Username, password and cellphonenumber is correct";
        String result = instance.registerUSER(username, password, number);
        assertEquals(expResult, result);
    }

    /**
     * Test of loginUser method, of class Login.
     */
    @org.junit.jupiter.api.Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String username = "kyl_1";
        String password = "Ch&&sec@ke99!";
        String newUsername = "Shu_d";
        String newPassword = "Mashuduu@05";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.loginUser(username, password, newUsername, newPassword);
        assertEquals(expResult, result);
    }

    /**
     * Test of returnLoginStatus method, of class Login.
     */
    @org.junit.jupiter.api.Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        String username = "kyl_1";
        String password = "Ch&&sec@ke99!";
        String newUsername = "kyl_1";
        String newPassword = "Ch&&sec@ke99!";
        Login instance = new Login();
        String expResult = "Correct login";
        String result = instance.returnLoginStatus(username, password, newUsername, newPassword);
        assertEquals(expResult, result);
    }
    
}
