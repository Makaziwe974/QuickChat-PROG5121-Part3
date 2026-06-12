/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.quickchat.quickchat1_part3;

/**
 *
 * @author Makaziwe Mtsweni
 */
public class Message {
    
  
    
    // FIELDS = the information stored inside each Message
   
    private String messageID;       // e.g. "00:07"
    private String messageHash;     // e.g. "00:0:DID:CAKE?"
    private String recipient;       // e.g. "+27834557896"
    private String messagePayload;  // e.g. "Did you get the cake?"
    private String messageFlag;     // "Sent", "Stored", or "Disregard"

    // Static counter - counts ALL messages ever created
   
    private static int messageCount = 0;

  
    public Message(String recipient, String messagePayload, 
                   String messageFlag) {
        this.recipient      = recipient;
        this.messagePayload = messagePayload;
        this.messageFlag    = messageFlag;
        this.messageID      = generateMessageID();
        this.messageHash    = generateMessageHash();
        messageCount++;
    }

    
    // GENERATE MESSAGE ID
   
    public String generateMessageID() {
        int random = (int)(Math.random() * 100);
        return String.format("%02d:%02d", messageCount, random);
    }

   
    // GENERATE MESSAGE HASH
   
    public String generateMessageHash() {
        String idPrefix = String.format("%02d", messageCount);
        String[] words  = messagePayload.trim().split("\\s+");
        String firstWord = words[0].toUpperCase();
        String lastWord  = words[words.length - 1].toUpperCase();
        return idPrefix + ":" + messageCount + ":" 
               + firstWord + ":" + lastWord;
    }

  
    // CHECK MESSAGE LENGTH - max 250 characters allowed
  
    public boolean checkMessageLength() {
        return messagePayload.length() <= 250;
    }

   
    // CHECK RECIPIENT CELL FORMAT
   
    public boolean checkRecipientCell() {
        if (recipient == null || !recipient.startsWith("+")) {
            return false;
        }
        String digits = recipient.substring(1);
        return digits.matches("\\d{1,10}");
    }

   
    // SENT MESSAGE - returns a status message based on the flag
   
    public String sentMessage() {
        if (!checkMessageLength()) {
            return "Message exceeds 250 characters.";
        }
        if (!checkRecipientCell()) {
            return "Cell phone number is incorrectly formatted, "
                 + "please correct the number and try again.";
        }
        switch (messageFlag.toLowerCase()) {
            case "sent":      return "Message successfully sent.";
            case "stored":    return "Message successfully stored.";
            case "disregard": return "Message disregarded.";
            default:          return "Unknown message status.";
        }
    }

    
    // GETTERS - read-only access to private fields
    
    public String getMessageID()      { return messageID; }
    public String getMessageHash()    { return messageHash; }
    public String getRecipient()      { return recipient; }
    public String getMessagePayload() { return messagePayload; }
    public String getMessageFlag()    { return messageFlag; }

    // Static helpers
    public static int  getMessageCount() { return messageCount; }
    public static void resetCount()      { messageCount = 0; }

    // Setters needed when loading from JSON file
    public void setMessageID(String id)     { this.messageID = id; }
    public void setMessageHash(String hash) { this.messageHash = hash; }
}
    

