/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.poepart3;

 import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class MessagesArrayTest {

@Before
public void setUp() {
// Clear all static lists before each test
MessagesArray.sentMessages.clear();
MessagesArray.disregardedMessages.clear();
MessagesArray.storedMessages.clear();
MessagesArray.messageHashes.clear();
MessagesArray.messageIDs.clear();
}

@Test
public void testSentMessagesArrayPopulated() {
// Test data
MessagesArray msg1 = new MessagesArray("MSG1", "+27834557896", "Did you get the cake?");
MessagesArray msg2 = new MessagesArray("MSG2", "+27838884567", "Where are you? You are late! I have asked you to be on time.");
MessagesArray msg3 = new MessagesArray("MSG3", "+27834484567", "Yohoooo, I am at your gate.");
MessagesArray msg4 = new MessagesArray("0838884567", "Developer", "It is dinner time!");
MessagesArray msg5 = new MessagesArray("MSG5", "+27838884567", "Ok, I am leaving without you.");

// Perform actions
msg1.sendMessage("send");
msg2.sendMessage("store");
msg3.sendMessage("disregard");
msg4.sendMessage("send");
msg5.sendMessage("store");

// Assertions
assertEquals(2, MessagesArray.sentMessages.size());
assertTrue(MessagesArray.sentMessages.contains("Did you get the cake?"));
assertTrue(MessagesArray.sentMessages.contains("It is dinner time!"));
}

@Test
public void testDisplayLongestMessage() {
MessagesArray msg1 = new MessagesArray("MSG1", "+27834557896", "Did you get the cake?");
MessagesArray msg2 = new MessagesArray("MSG2", "+27838884567", "Where are you? You are late! I have asked you to be on time.");
MessagesArray msg4 = new MessagesArray("0838884567", "Developer", "It is dinner time!");

msg1.sendMessage("send");
msg2.sendMessage("send");
msg4.sendMessage("send");

String expected = "Longest message:\nWhere are you? You are late! I have asked you to be on time.";
assertEquals(expected, MessagesArray.displayLongestMessage());
}

@Test
public void testSearchByMessageID() {
MessagesArray msg4 = new MessagesArray("0838884567", "Developer", "It is dinner time!");
msg4.sendMessage("send");

String expected = "Message found:\nRecipient: Recipient 1\nMessage: It is dinner time!";
assertEquals(expected, MessagesArray.searchByMessageID("0838884567"));
}

@Test
 public void testSearchByRecipient() {
MessagesArray msg2 = new MessagesArray("MSG2", "+27838884567", "Where are you? You are late! I have asked you to be on time.");
MessagesArray msg5 = new MessagesArray("MSG5", "+27838884567", "Ok, I am leaving without you.");

msg2.sendMessage("store");
msg5.sendMessage("store");

String expected = "No messages found for that recipient.";
 
assertEquals(expected, MessagesArray.searchByRecipient("+27838884567"));
}

@Test
public void testDeleteMessageByHash() {
MessagesArray msg = new MessagesArray("MSG4", "Developer", "It is dinner time!");
msg.sendMessage("send");

// Get the generated hash for this message
String hash = MessagesArray.messageHashes.get(0);

String expected = "Message deleted successfully.";
assertEquals(expected, MessagesArray.deleteMessageByHash(hash));
assertTrue(MessagesArray.sentMessages.isEmpty());
}

@Test
public void testGenerateReport() {
MessagesArray msg1 = new MessagesArray("MSG1", "+27834557896", "Did you get the cake?");
MessagesArray msg4 = new MessagesArray("0838884567", "Developer", "It is dinner time!");

msg1.sendMessage("send");
msg4.sendMessage("send");

String report = MessagesArray.generateReport();

assertTrue(report.contains("Message ID: MSG1"));
assertTrue(report.contains("Message ID: 0838884567"));
assertTrue(report.contains("Hash:"));
assertTrue(report.contains("Did you get the cake?"));
assertTrue(report.contains("It is dinner time!"));
}
}