/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poepart3;

 import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import javax.swing.JOptionPane;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MessagesArray {
    
    public String messageID;
public String recipientCell;
public String messageText;

 public static List<String> sentMessages = new ArrayList<>();
public static List<String> disregardedMessages = new ArrayList<>();
public static List<String> storedMessages = new ArrayList<>();
public static List<String> messageHashes = new ArrayList<>();
public static List<String> messageIDs = new ArrayList<>();

 
public MessagesArray(String messageID, String recipientCell, String messageText) {
this.messageID = messageID;
this.recipientCell = recipientCell;
this.messageText = messageText;
}

 
public boolean checkMessageID() {
return messageID != null && messageID.length() <= 10;
}

 
public int checkRecipientCell() {
if (recipientCell == null) return 0;
if (recipientCell.startsWith("+") && recipientCell.length() >= 10) {
return 1;
} else {
return 0;
}
}

 
public String checkMessageLength() {
int length = messageText.length();
if (length <= 250) {
return "Message ready to send.";
} else {
int exceededBy = length - 250;
return "Message exceeds 250 characters by " + exceededBy + ", please reduce size.";
}
}

 
public String createMessageHash() {
int hash = messageText.hashCode();
String result = String.valueOf(hash);
messageHashes.add(result);
return result;
}

 
public String sendMessage(String choice) {
if (choice == null) return "Invalid option.";

switch (choice.toLowerCase()) {
case "send":
sentMessages.add(messageText);
messageIDs.add(messageID);
createMessageHash();
return "Message sent successfully.";

case "store":
storedMessages.add(messageText);
return "Message stored for later use.";

case "discard":
case "disregard":
disregardedMessages.add(messageText);
return "Message disregarded.";

default:
return "Invalid option.";
}
}

 public static String displayAllSentMessages() {
if (sentMessages.isEmpty()) return "No sent messages found.";
StringBuilder sb = new StringBuilder("Sent Messages:\n");
for (int i = 0; i < sentMessages.size(); i++) {
sb.append("Message ID: ").append(messageIDs.get(i))
.append("\nRecipient: ").append("Recipient " + (i + 1))
.append("\nText: ").append(sentMessages.get(i))
.append("\n---------------------\n");
}
return sb.toString();
}

 
public static String displayLongestMessage() {
if (sentMessages.isEmpty()) return "No messages to check.";
String longest = sentMessages.get(0);
for (String msg : sentMessages) {
if (msg.length() > longest.length()) {
longest = msg;
}
}
return "Longest message:\n" + longest;
}

 
public static String searchByMessageID(String id) {
for (int i = 0; i < messageIDs.size(); i++) {
if (messageIDs.get(i).equals(id)) {
return "Message found:\nRecipient: Recipient " + (i + 1) +
"\nMessage: " + sentMessages.get(i);
}
}
return "Message ID not found.";
}

 
public static String searchByRecipient(String recipient) {
StringBuilder sb = new StringBuilder();
for (MessagesArray msg : allMessages()) {
if (msg.recipientCell.equals(recipient)) {
sb.append(msg.messageText).append("\n");
}
}
return sb.length() == 0 ? "No messages found for that recipient." : sb.toString();
}


public static String deleteMessageByHash(String hash) {
int index = messageHashes.indexOf(hash);
if (index != -1) {
sentMessages.remove(index);
messageHashes.remove(index);
messageIDs.remove(index);
return "Message deleted successfully.";
}
return "Message not found for the given hash.";
}

 
public static String generateReport() {
if (sentMessages.isEmpty()) return "No sent messages available.";
StringBuilder report = new StringBuilder("SENT MESSAGES REPORT\n");
for (int i = 0; i < sentMessages.size(); i++) {
report.append("Message ID: ").append(messageIDs.get(i))
.append("\nHash: ").append(messageHashes.get(i))
.append("\nText: ").append(sentMessages.get(i))
.append("\n-------------------------\n");
}
return report.toString();
}

 
private static List<MessagesArray> allMessages() {
List<MessagesArray> list = new ArrayList<>();
for (int i = 0; i < sentMessages.size(); i++) {
list.add(new MessagesArray(messageIDs.get(i), "Recipient " + (i + 1), sentMessages.get(i)));
}
return list;
}

 
public static String readMessagesFromJSONFile(String filePath) {
try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
StringBuilder jsonContent = new StringBuilder();
String line;
while ((line = reader.readLine()) != null) {
jsonContent.append(line);
}

// Parse JSON data
JSONArray jsonArray = new JSONArray(jsonContent.toString());
storedMessages.clear(); // avoid duplicates

for (int i = 0; i < jsonArray.length(); i++) {
JSONObject obj = jsonArray.getJSONObject(i);
String msg = obj.getString("message");
storedMessages.add(msg);
}

return "Stored messages loaded successfully from file.";
} catch (IOException e) {
return "Error reading file: " + e.getMessage();
} catch (Exception e) {
return "Invalid JSON format: " + e.getMessage();
}
}
}
    
    

