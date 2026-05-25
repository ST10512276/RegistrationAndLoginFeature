/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.registrationandloginfeature;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class MessageTest {

    public MessageTest() {
    }

    @BeforeAll
    public static void setUpClass() {
    }

    @AfterAll
    public static void tearDownClass() {
    }

    @BeforeEach
    public void setUp() {
    }

    @AfterEach
    public void tearDown() {
    }

    @Test
    public void testCheckMessageID() {
        Message instance = new Message(1234567890L, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        boolean result = instance.checkMessageID();
        assertEquals(true, result);
    }

    @Test
    public void testCheckRecipientCellSuccess() {
        Message instance = new Message(1234567890L, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String result = instance.checkRecipientCell();
        assertEquals("Cell number successfully captured", result);
    }

    @Test
    public void testCheckRecipientCellFailure() {
        Message instance = new Message(1234567890L, "08575975889", "Hi Keegan, did you receive the payment?");
        String result = instance.checkRecipientCell();
        assertEquals("Cell number incorrectly formatted or does not contain international code", result);
    }

    @Test
    public void testCreateMessageHash() {
        Message instance = new Message(1234567890L, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String result = instance.createMessageHash();
        assertEquals("12:2:HITONIGHT?", result);
    }

    @Test
    public void testSentMessageSend() {
        Message instance = new Message(1234567890L, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String result = instance.sentMessage(1);
        assertEquals("Message successfully sent", result);
    }

    @Test
    public void testSentMessageDisregard() {
        Message instance = new Message(1234567890L, "08575975889", "Hi Keegan, did you receive the payment?");
        String result = instance.sentMessage(2);
        assertEquals("Message disregarded", result);
    }

    @Test
    public void testSentMessageStore() {
        Message instance = new Message(1234567890L, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        instance.createMessageHash(); 
        String result = instance.sentMessage(3);
        assertEquals("Message successfully stored", result);
    }

    @Test
    public void testMessageLengthSuccess() {
        Message instance = new Message(1234567890L, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String result = instance.checkMessageLength();
        assertEquals("Message ready to send.", result);
    }

    @Test
    public void testMessageLengthFailure() {
        String longMessage = "a".repeat(251);
        Message instance = new Message(1234567890L, "+27718693002", longMessage);
        String result = instance.checkMessageLength();
        assertEquals("Message exceeds 250 characters by 1; please reduce the size.", result);
    }

    @Test
    public void testReturnTotalMessages() {
        Message instance = new Message(1234567890L, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        instance.sentMessage(1);
        int result = instance.returnTotalMessages();
        assertEquals(1, result);
    }

    @Test
    public void testPrintMessages() {
        Message instance = new Message(1234567890L, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        instance.createMessageHash(); 
        instance.createMessageHash();
        String result = instance.printMessages();
        assertNotNull(result);
    }
}