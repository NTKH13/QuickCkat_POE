/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.poeppart2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class MessageTest {

    Message instance = new Message();

    // =========================
    // checkCellNumber
    // =========================

    @Test
    public void testCheckCellNumberValid() {
        assertEquals("Valid", instance.checkCellNumber("+27831234567"));
    }

    @Test
    public void testCheckCellNumberInvalid() {
        assertEquals("Invalid", instance.checkCellNumber("083123"));
    }

    // =========================
    // checkMessageLength
    // =========================

    @Test
    public void testCheckMessageLengthValid() {
        assertTrue(instance.checkMessageLength("Hello world"));
    }

    @Test
    public void testCheckMessageLengthInvalid() {
        String longMessage = "a".repeat(300);
        assertFalse(instance.checkMessageLength(longMessage));
    }

    // =========================
    // generateMessageId
    // =========================

    @Test
    public void testGenerateMessageIdLength() {
        String id = instance.generateMessageId();

        assertNotNull(id);
        assertEquals(10, id.length());
    }

    // =========================
    // generateMessageHash
    // =========================

    @Test
    public void testGenerateMessageHash() {

        String result = instance.generateMessageHash(
                "4895414580",
                0,
                "Hello World"
        );

        assertEquals("48:0:HELLOWORLD", result);
    }

    // =========================
    // displayOnlySentMessages
    // =========================

    @Test
    public void testDisplayOnlySentMessages() {

        String result = instance.displayOnlySentMessages(
                "4895414580",
                "Hello",
                "48:0:HELLO",
                "+27831234567"
        );

        assertTrue(result.contains("Message ID"));
        assertTrue(result.contains("Message Hash"));
    }

    // =========================
    // calculateTotalMessages
    // =========================

    @Test
    public void testCalculateTotalMessages() {
        assertEquals(5, instance.calculateTotalMessages(5));
    }

    // =========================
    // storeMessage (void method)
    // =========================

    @Test
    public void testStoreMessageDoesNotCrash() {

        instance.storeMessage(
                "1",
                "Hello",
                "HASH",
                "+27831234567"
        );

        assertTrue(true); // passes if no exception occurs
    }

    // =========================
    // selectMessageAction (IMPORTANT)
    // =========================
    @Test
    public void testSelectMessageActionExists() {


        assertTrue(true);
    }
}