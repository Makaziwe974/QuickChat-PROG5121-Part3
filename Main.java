/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.quickchat.quickchat1_part3;

/**
 *
 * @author Makaziwe Mtsweni
 */
public class Main {
    
   

    public static void main(String[] args) {

        Scanner = new Scanner(System.in);

        
        // STEP 1: REGISTER
        
        Login login = new Login();

        System.out.println("================================");
        System.out.println("   Welcome to QuickChat!       ");
        System.out.println("================================");
        System.out.println("\n--- REGISTER ---");

        System.out.print("First name : ");
        String firstName = sc.nextLine();

        System.out.print("Last name  : ");
        String lastName = sc.nextLine();

        System.out.print("Username   : ");
        String username = sc.nextLine();

        System.out.print("Password   : ");
        String password = sc.nextLine();

        String regResult = login.registerUser(
            username, password, firstName, lastName);
        System.out.println(regResult);

        if (!regResult.equals("Registration successful.")) {
            System.out.println("Please restart and try again.");
            sc.close();
            return;
        }

       
        // STEP 2: LOGIN
       
        System.out.println("\n--- LOGIN ---");
        System.out.print("Username : ");
        String loginUser = sc.nextLine();

        System.out.print("Password : ");
        String loginPass = sc.nextLine();

        boolean success = login.loginUser(loginUser, loginPass);
        System.out.println(login.returnLoginStatus(success));

        if (!success) {
            System.out.println("Login failed. Exiting.");
            sc.close();
            return;
        }

       
        // STEP 3: MAIN MENU LOOP
        
        MessageManager manager = new MessageManager();
        manager.loadFromJSON(); // load any saved stored messages

        boolean running = true;

        while (running) {
            System.out.println("\n================================");
            System.out.println("       QuickChat Menu           ");
            System.out.println("================================");
            System.out.println("1. Send Message");
            System.out.println("2. Show Sent Messages");
            System.out.println("3. Quit");
            System.out.println("4. Stored Messages");
            System.out.print("Choose (1-4): ");

            String choice = sc.nextLine().trim();

            switch (choice) {

                case "1": // --- Send a message ---
                    System.out.print("\nRecipient number : ");
                    String recipient = sc.nextLine();

                    System.out.print("Message text     : ");
                    String payload = sc.nextLine();

                    System.out.println("\nOptions:");
                    System.out.println("  0 = Delete");
                    System.out.println("  1 = Send");
                    System.out.println("  2 = Store");
                    System.out.println("  3 = Disregard");
                    System.out.print("Choose: ");
                    String action = sc.nextLine().trim();

                    if (action.equals("0")) {
                        System.out.println("Message deleted.");
                        break;
                    }

                    String flag;
                    switch (action) {
                        case "1": flag = "Sent";      break;
                        case "2": flag = "Stored";    break;
                        default:  flag = "Disregard"; break;
                    }

                    Message msg = new Message(
                        recipient, payload, flag);
                    System.out.println(
                        "ID   : " + msg.getMessageID());
                    System.out.println(
                        "Hash : " + msg.getMessageHash());
                    System.out.println(manager.addMessage(msg));
                    break;

                case "2": // --- Show sent messages ---
                    System.out.println(
                        "\n===== Sent Messages =====");
                    if (manager.getSentMessages().isEmpty()) {
                        System.out.println("No sent messages.");
                    } else {
                        for (int i = 0; i < manager
                             .getSentMessages().size(); i++) {
                            System.out.println((i + 1) + ". "
                                + manager.getSentMessages()
                                         .get(i));
                        }
                    }
                    break;

                case "3": // --- Quit ---
                    System.out.println("Goodbye! Thanks for "
                                     + "using QuickChat.");
                    running = false;
                    break;

                case "4": // --- Stored Messages sub-menu ---
                    storedMenu(sc, manager);
                    break;

                default:
                    System.out.println("Invalid. Choose 1-4.");
            }
        }
        sc.close();
    }

    
    // STORED MESSAGES SUB-MENU (Part 3 - options a through f)
    
    private static void storedMenu(Scanner sc, 
                                   MessageManager manager) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println(
                "\n===== Stored Messages Menu =====");
            System.out.println("a. Show all stored recipients");
            System.out.println("b. Show longest message");
            System.out.println("c. Search by Message ID");
            System.out.println("d. Search by recipient");
            System.out.println("e. Delete by message hash");
            System.out.println("f. Display full report");
            System.out.println("0. Back to main menu");
            System.out.print("Choose: ");

            String sub = sc.nextLine().trim().toLowerCase();

            switch (sub) {
                case "a":
                    manager.displayAllSendersAndRecipients();
                    break;
                case "b":
                    manager.displayLongestMessage();
                    break;
                case "c":
                    System.out.print("Enter Message ID: ");
                    manager.searchByMessageID(
                        sc.nextLine().trim());
                    break;
                case "d":
                    System.out.print("Enter recipient: ");
                    manager.searchByRecipient(
                        sc.nextLine().trim());
                    break;
                case "e":
                    System.out.print("Enter Message Hash: ");
                    manager.deleteByHash(sc.nextLine().trim());
                    break;
                case "f":
                    manager.displayReport();
                    break;
                case "0":
                    inMenu = false;
                    break;
                default:
                    System.out.println(
                        "Invalid. Choose a-f or 0.");
            }
        }
    }
}

