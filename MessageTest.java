/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Makaziwe Mtsweni
 */
public class MessageTest {
    
    public MessageTest() {
    }
    
   

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class MessageTest {

    // Shared objects - created ONCE before all tests
    private static MessageManager manager;
    private static Message msg1, msg2, msg3, msg4, msg5;

    // @BeforeAll = runs ONE TIME before any test runs
    @BeforeAll
    static void setUp() {
        Message.resetCount(); // reset counter for predictable IDs
        manager = new MessageManager();

        // Create the 5 test messages (exactly as per POE)
        msg1 = new Message("+27834557896",
            "Did you get the cake?", "Sent");
        manager.addMessage(msg1);

        msg2 = new Message("+27838884567",
            "Where are you? You are late! I have asked "
            + "you to be on time.", "Stored");
        manager.addMessage(msg2);

        msg3 = new Message("+27834484567",
            "Yohoooo, I am at your gate.", "Disregard");
        manager.addMessage(msg3);

        msg4 = new Message("0838884567",
            "It is dinner time !", "Sent");
        manager.addMessage(msg4);

        msg5 = new Message("+27838884567",
            "Ok, I am leaving without you.", "Stored");
        manager.addMessage(msg5);
    }

   
    // TEST 1: Sent Messages array correctly populated
    
    @Test
    @Order(1)
    @DisplayName("Test 1 - Sent array has messages 1 and 4")
    void testSentMessagesPopulated() {
        ArrayList<String> sent = manager.getSentMessages();

        // Must have exactly 2 sent messages
        assertEquals(2, sent.size(),
            "Sent array should contain 2 messages");

        assertTrue(sent.contains("Did you get the cake?"),
            "Should contain Message 1 text");

        assertTrue(sent.contains("It is dinner time !"),
            "Should contain Message 4 text");
    }

   
    // TEST 2: Display longest message
    
    @Test
    @Order(2)
    @DisplayName("Test 2 - Longest message is Message 2")
    void testDisplayLongestMessage() {
        String longest = manager.displayLongestMessage();

        assertEquals(
            "Where are you? You are late! I have asked "
            + "you to be on time.",
            longest,
            "Message 2 should be the longest"
        );
    }

    
    // TEST 3: Search by Message ID → returns Message 4
   
    @Test
    @Order(3)
    @DisplayName("Test 3 - Search by ID returns msg 4 payload")
    void testSearchByMessageID() {
        String id4   = msg4.getMessageID();
        String result = manager.searchByMessageID(id4);

        assertEquals("It is dinner time !", result,
            "Searching msg4 ID should return its text");
    }

   
    // TEST 4: Search by recipient +27838884567
    
    @Test
    @Order(4)
    @DisplayName("Test 4 - Search recipient finds msgs 2 and 5")
    void testSearchByRecipient() {
        ArrayList<String> results =
            manager.searchByRecipient("+27838884567");

        assertEquals(2, results.size(),
            "Should find 2 messages for +27838884567");

        assertTrue(results.contains(
            "Where are you? You are late! I have asked "
            + "you to be on time."),
            "Should contain Message 2");

        assertTrue(results.contains(
            "Ok, I am leaving without you."),
            "Should contain Message 5");
    }

   
    // TEST 5: Delete Message 2 by its hash
    
    @Test
    @Order(5)
    @DisplayName("Test 5 - Delete msg 2 by hash returns success")
    void testDeleteByHash() {
        String hash2  = msg2.getMessageHash();
        String result = manager.deleteByHash(hash2);

        assertTrue(result.contains("successfully deleted"),
            "Delete should confirm success");

        // Verify it is actually gone
        boolean gone = manager.getAllMessages().stream()
            .noneMatch(m -> m.getMessageHash().equals(hash2));
        assertTrue(gone, "Message 2 should be removed");
    }

   
    // TEST 6: Valid recipient "+27834557896" passes check
   
    @Test
    @Order(6)
    @DisplayName("Test 6 - Valid recipient passes check")
    void testValidRecipient() {
        Message m = new Message(
            "+27834557896", "Test", "Sent");
        assertTrue(m.checkRecipientCell(),
            "+27834557896 should pass");
    }

   
    // TEST 7: Recipient without "+" fails check
   
    @Test
    @Order(7)
    @DisplayName("Test 7 - Recipient without + fails")
    void testInvalidRecipientNoPlus() {
        Message m = new Message(
            "27834557896", "Test", "Sent");
        assertFalse(m.checkRecipientCell(),
            "Number without + should fail");
    }

    // ==========================================================
    // TEST 8: Short message passes length check
    // ==========================================================
    @Test
    @Order(8)
    @DisplayName("Test 8 - Short message passes length check")
    void testMessageLengthValid() {
        Message m = new Message(
            "+27834557896", "Hello!", "Sent");
        assertTrue(m.checkMessageLength(),
            "Short message should pass the 250 char check");
    }

   
    // TEST 9: Message over 250 chars fails length check
   
    @Test
    @Order(9)
    @DisplayName("Test 9 - 251 char message fails length check")
    void testMessageLengthTooLong() {
        String longMsg = "A".repeat(251);
        Message m = new Message(
            "+27834557896", longMsg, "Sent");
        assertFalse(m.checkMessageLength(),
            "251 char message should fail");
    }

    
    // TEST 10: sentMessage() returns correct text for Sent flag
   
    @Test
    @Order(10)
    @DisplayName("Test 10 - sentMessage returns correct text")
    void testSentMessageStatus() {
        Message m = new Message(
            "+27834557896", "Did you get the cake?", "Sent");
        assertEquals("Message successfully sent.", 
            m.sentMessage(),
            "Sent flag should return success message");
    }

