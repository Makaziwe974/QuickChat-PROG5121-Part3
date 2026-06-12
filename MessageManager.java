/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.quickchat.quickchat1_part3;

/**
 *
 * @author Makaziwe Mtsweni
 */
public class MessageManager {
    
   

public class MessageManager {

    
    // THE 5 PARALLEL ARRAYLISTS
    
    private ArrayList<String>  sentMessages      = new ArrayList<>();
    private ArrayList<String>  disregardMessages = new ArrayList<>();
    private ArrayList<String>  storedMessages    = new ArrayList<>();
    private ArrayList<String>  messageHashes     = new ArrayList<>();
    private ArrayList<String>  messageIDs        = new ArrayList<>();

    // Full Message objects - used for searching and reports
    private ArrayList<Message> allMessages       = new ArrayList<>();

    // Name of the JSON file for storing messages
    private static final String JSON_FILE = "messages.json";

    
    // ADD A MESSAGE
    
    public String addMessage(Message msg) {
        String status = msg.sentMessage();

        // Add to ALL messages and shared arrays
        allMessages.add(msg);
        messageHashes.add(msg.getMessageHash());
        messageIDs.add(msg.getMessageID());

        String flag = msg.getMessageFlag().toLowerCase();

        if (flag.equals("sent")) {
            sentMessages.add(msg.getMessagePayload());

        } else if (flag.equals("stored")) {
            storedMessages.add(msg.getMessagePayload());
            saveToJSON(msg); // stored messages also go to a file

        } else if (flag.equals("disregard")) {
            disregardMessages.add(msg.getMessagePayload());
        }

        return status;
    }

    
    // SAVE A STORED MESSAGE TO JSON FILE
   
    public void saveToJSON(Message msg) {
        // Read what is already in the file
        String existing = readFileContent();

        // Build new JSON entry
        String entry = "  {\n"
            + "    \"messageID\": \""      + esc(msg.getMessageID())      + "\",\n"
            + "    \"messageHash\": \""    + esc(msg.getMessageHash())    + "\",\n"
            + "    \"recipient\": \""      + esc(msg.getRecipient())      + "\",\n"
            + "    \"messagePayload\": \"" + esc(msg.getMessagePayload()) + "\",\n"
            + "    \"messageFlag\": \""    + esc(msg.getMessageFlag())    + "\"\n"
            + "  }";

        String newContent;
        if (existing.trim().equals("[]") || existing.trim().isEmpty()) {
            newContent = "[\n" + entry + "\n]";
        } else {
            // Insert before the last closing bracket ]
            int lastBracket = existing.lastIndexOf("]");
            newContent = existing.substring(0, lastBracket)
                       + ",\n" + entry + "\n]";
        }

        writeFileContent(newContent);
    }

    // Helper: escape special chars in JSON strings
    private String esc(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    // Helper: read the entire JSON file as a String
    private String readFileContent() {
        File f = new File(JSON_FILE);
        if (!f.exists()) return "[]";
        try {
            return new String(Files.readAllBytes(f.toPath()));
        } catch (IOException e) {
            return "[]";
        }
    }

    // Helper: write a String to the JSON file
    private void writeFileContent(String content) {
        try (FileWriter fw = new FileWriter(JSON_FILE)) {
            fw.write(content);
        } catch (IOException e) {
            System.out.println("Error writing JSON: " + e.getMessage());
        }
    }

   
    // LOAD FROM JSON FILE into storedMessages ArrayList
    
    public void loadFromJSON() {
        String content = readFileContent();
        if (content.trim().equals("[]") || content.trim().isEmpty()) {
            System.out.println("No stored messages in file.");
            return;
        }

        // Simple manual JSON parsing - split on entries
       
        String[] parts = content.split("\\}");
        int count = 0;

        for (String part : parts) {
            String id      = extractValue(part, "messageID");
            String hash    = extractValue(part, "messageHash");
            String recip   = extractValue(part, "recipient");
            String payload = extractValue(part, "messagePayload");
            String flag    = extractValue(part, "messageFlag");

            // Skip if the entry is incomplete
            if (payload == null || payload.isEmpty()) continue;

            // Avoid adding duplicates
            if (storedMessages.contains(payload)) continue;

            Message m = new Message(recip, payload, flag);
            m.setMessageID(id);
            m.setMessageHash(hash);

            storedMessages.add(payload);
            allMessages.add(m);
            messageHashes.add(hash);
            messageIDs.add(id);
            count++;
        }
        System.out.println("Loaded " + count 
                         + " stored message(s) from file.");
    }

    // Helper: extract a value from a JSON string fragment
   
    private String extractValue(String block, String key) {
        String search = "\"" + key + "\": \"";
        int start = block.indexOf(search);
        if (start == -1) return "";
        start += search.length();
        int end = block.indexOf("\"", start);
        if (end == -1) return "";
        return block.substring(start, end);
    }

    
    // THE 6 STORED MESSAGES MENU FEATURES (a through f)
    
    
    public void displayAllSendersAndRecipients() {
        System.out.println(
            "\n===== Stored Messages: Recipients =====");
        boolean found = false;
        for (Message m : allMessages) {
            if (m.getMessageFlag().equalsIgnoreCase("stored")) {
                System.out.println("Recipient : " 
                                 + m.getRecipient());
                System.out.println("Message   : " 
                                 + m.getMessagePayload());
                System.out.println("---");
                found = true;
            }
        }
        if (!found) System.out.println("No stored messages.");
    }

    // FEATURE b: Display the LONGEST message (all messages)
    
    public String displayLongestMessage() {
        if (allMessages.isEmpty()) {
            System.out.println("No messages available.");
            return "";
        }
        String longest = "";
        for (Message m : allMessages) {
            if (m.getMessagePayload().length() > longest.length()){
                longest = m.getMessagePayload();
            }
        }
        System.out.println("\n===== Longest Message =====");
        System.out.println(longest);
        return longest;
    }

    
    // FEATURE c: Search by MESSAGE ID → show recipient + message
    
    public String searchByMessageID(String searchID) {
        System.out.println(
            "\n===== Search by ID: " + searchID + " =====");
        for (Message m : allMessages) {
            if (m.getMessageID().equals(searchID)) {
                System.out.println("Recipient : " 
                                 + m.getRecipient());
                System.out.println("Message   : " 
                                 + m.getMessagePayload());
                return m.getMessagePayload();
            }
        }
        System.out.println("No message found with ID: " + searchID);
        return "Message not found.";
    }

  
    // FEATURE d: Search ALL messages for a particular RECIPIENT
    
    public ArrayList<String> searchByRecipient(String number) {
        System.out.println(
            "\n===== Messages for: " + number + " =====");
        ArrayList<String> results = new ArrayList<>();

        for (Message m : allMessages) {
            if (m.getRecipient().equals(number)) {
                System.out.println("- " + m.getMessagePayload()
                    + "  [" + m.getMessageFlag() + "]");
                results.add(m.getMessagePayload());
            }
        }
        if (results.isEmpty()) {
            System.out.println("No messages found for: " + number);
        }
        return results;
    }

   
    // FEATURE e: DELETE a message using its MESSAGE HASH
   
    public String deleteByHash(String hash) {
        System.out.println(
            "\n===== Delete Hash: " + hash + " =====");

        for (int i = 0; i < allMessages.size(); i++) {
            Message m = allMessages.get(i);
            if (m.getMessageHash().equals(hash)) {
                String payload = m.getMessagePayload();

                // Remove from all lists
                allMessages.remove(i);
                messageHashes.remove(hash);
                sentMessages.remove(payload);
                storedMessages.remove(payload);
                disregardMessages.remove(payload);

                // Remove from JSON file too
                removeFromJSON(hash);

                String result = "Message: \"" + payload 
                              + "\" successfully deleted.";
                System.out.println(result);
                return result;
            }
        }
        String notFound = "Hash \"" + hash + "\" not found.";
        System.out.println(notFound);
        return notFound;
    }

    // Helper: rewrite JSON file without the deleted message
    private void removeFromJSON(String hashToRemove) {
        String content = readFileContent();
        if (content.trim().equals("[]")) return;

        // Split into individual entries and rebuild without deleted
        String[] entries = content.split("\\},");
        StringBuilder newContent = new StringBuilder("[\n");
        boolean first = true;

        for (String entry : entries) {
            
            if (entry.contains("\"" + hashToRemove + "\"")) continue;
            if (!entry.contains("messageID")) continue;

            String cleaned = entry.trim()
                .replace("[", "").replace("]", "").trim();
            if (cleaned.isEmpty()) continue;
            if (!cleaned.endsWith("}")) cleaned += "}";

            if (!first) newContent.append(",\n");
            newContent.append("  ").append(cleaned);
            first = false;
        }
        newContent.append("\n]");
        writeFileContent(newContent.toString());
    }

    
    // FEATURE f: Display FULL REPORT of all messages
   
    public void displayReport() {
        System.out.println(
            "\n========== FULL MESSAGE REPORT ==========");
        System.out.printf("%-25s %-16s %s%n",
            "Message Hash", "Recipient", "Message");
        System.out.println("-".repeat(70));

        for (Message m : allMessages) {
            System.out.printf("%-25s %-16s %s%n",
                m.getMessageHash(),
                m.getRecipient(),
                m.getMessagePayload());
        }
        System.out.println("==========================================");
        System.out.println("Total: " + allMessages.size() 
                         + " message(s)");
    }

   
    // GETTERS - used by tests and Main.java
   
    public ArrayList<String>  getSentMessages()      
        { return sentMessages; }
    public ArrayList<String>  getDisregardMessages() 
        { return disregardMessages; }
    public ArrayList<String>  getStoredMessages()    
        { return storedMessages; }
    public ArrayList<String>  getMessageHashes()     
        { return messageHashes; }
    public ArrayList<String>  getMessageIDs()        
        { return messageIDs; }
    public ArrayList<Message> getAllMessages()        
        { return allMessages; }
}
    
}
