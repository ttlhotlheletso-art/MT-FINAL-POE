/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapp;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
/**
 *
 * @author ttlho
 */


public class LoginTest {

    Login login = new Login();

    
    public void testCheckUserName() {
        assertTrue(login.checkUserName("abc_"));
    }

  
    public void testCheckUserNameIncorrect() {
        assertFalse(login.checkUserName("abcdef"));
    }

   
    public void testPasswordComplexity() {
        assertTrue(login.checkPasswordComplexity("Pass@123"));
    }

    
    public void testPasswordComplexityIncorrect() {
        assertFalse(login.checkPasswordComplexity("password"));
    }

    
    public void testCellPhoneNumberCorrect() {
        assertTrue(login.checkCellPhoneNumber("+27831234567"));
    }

    
    public void testCellPhoneNumberIncorrect() {
        assertFalse(login.checkCellPhoneNumber("0831234567"));
    }
}