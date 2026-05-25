/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poeppart2;

import java.util.Scanner;

/**
 *
 * @author Huggies
 */
public class POEPPart2 {

    public static void main(String[] args) {
     
          //object calling
        Login log = new Login();
        //Scanner object
        Scanner scan = new Scanner(System.in);
        //displaying the message
        System.out.println("====WELCOME USER KINDLY ENTER THE FOLLOWING DETAILS TO REGISTER====");
        
        //asking the user for the input
        System.out.print("ENTER YOUR FIRSTNAME:");
        String firstName = scan.nextLine();
        log.setName(firstName);
        
        
        System.out.print("ENTER YOUR LASTNAME:");
        String LastName = scan.nextLine();
        log.setLastname(LastName);
        
        System.out.print("ENTER YOUR USERNAME:");
        String UserName = scan.nextLine();
        log.setUsername(UserName);
        //using conditional statements to check if the username meets the conditions
        if(log.checkUsernameComplexity(UserName)){
            System.out.println("USERNAME SUCCESSFULLY CAPTURED");
        }else{
            System.out.println("USERNAME IS NOT CORRECTLY FORMATTED ,ENSURE USERNAME CONTAINS AN UNDERSCORE IS NOT LONGER THAN FIVE CHARACTERS IN LENGTH");
        }
        
        System.out.print("ENTER YOUR PASSWORD:");
        String Password = scan.nextLine();
        log.setPassword(Password);
         //using conditional statements to check if the password meets the conditions
        if(log.CheckPasswordComplexity(Password)){
            System.out.println("PASSWORD SUCCESSFULLY CAPTURED"); 
        }else{
            System.out.println("PASSWORD IS NOT COTTECTLY FORMATTED,ENSURE PASSWORD CONTAINS AT LEAST EIGHT CHARCTERS,A CAPITAL LETTER,A NUMBER AND A SPECIAL CHARACTER");
        }
        
        System.out.print("ENTER YOUR PHONE NUMBER:");
        String phoneNumber = scan.nextLine();
        log.setPhoneNumber(phoneNumber);
        //using conditional statements to check if the phonenumber meets the conditions
        if(log.CheckPhoneNumberComplexity(phoneNumber)){
            System.out.println("CELL PHONE NUMBER SUCCESSFULLY ADDED");
        }else{
            System.out.println("CELL PHONE NUMBER INCORRECTLY FORMATTED OR DOES NOT CONTAIN INTERNATIONAL CODE");
        }
        
       
        //register the user
        String registration= log.RegisterUser(UserName,Password);
        System.out.println("REGISTRATION: "+ registration);
        
        System.out.println("====LOGIN====");
        //login user
        System.out.print("ENTER USERNAME TO LOGIN:");
        String Secondusername=scan.next();
        System.out.print("ENTER PASSWORD TO LOGIN:");
        String Secondpassword=scan.next();
         //dispaly  login Status
        boolean loginSuccessful= log.LoginUser(Secondusername,Secondpassword);
        String loginMessage=log.ReturnLoginStatus(loginSuccessful);
       
       
      
       //checking if the user has logged in successfully
       if(loginSuccessful){
           System.out.println("Login successful");
       } else{
           System.out.println("PASSWORD OR USERNAME IS NOT CORRECT,PLEASE TRY AGAIN");
       }
       //Part2
        //declaring and initializing the menu option
        int menuOption = 0;

        while (menuOption != 3) {
            System.out.println("\n=============WELCOME TO QUICKCHAT===========\n");
            System.out.println("""
                               Select an option:
                               Option 1. Send Messages
                               Option 2. View Sent Messages
                               Option 3. Quit""");

            System.out.print("Input Option: ");
            menuOption = scan.nextInt();
            scan.nextLine(); // clear buffer

            //using switch for the menu options
            switch (menuOption) {
                case 1: sendMessages();
                break;

                case 2: System.out.println("\nComing Soon...\n");
                 System.out.println("Press Enter to return to the menu...");
    scan.nextLine();
    break;
               

                case 3:
                    System.out.println("Thank you for using the system.\nGoodbye!");
                    System.exit(0);
                    break;
                

            default: 
                System.out.println("Invalid option. Please select between 1 and 3.");
                break;
            }
        }
    }

    /**
     * A method that Captures and processes user messages
     */
 public static void sendMessages() {

    Scanner scan = new Scanner(System.in);

    Message messageService = new Message();

    System.out.print("How many messages do you want to process? ");
    int messageCount = scan.nextInt();
    scan.nextLine();

    // Arrays for storing message data
    String[] recipients = new String[messageCount];
    String[] messageIds = new String[messageCount];
    String[] messages = new String[messageCount];
    String[] messageHashes = new String[messageCount];
    String[] messageStatuses = new String[messageCount];

    int totalSentMessages = 0;

    for (int i = 0; i < messageCount; i++) {

        // Validate recipient number
        do {
            System.out.print("Enter recipient cell number for message " + (i + 1) + ": ");
            recipients[i] = scan.nextLine();

        } while (!messageService.checkCellNumber(recipients[i]).equals("Valid"));

        // Validate message content
        do {
            System.out.print("Enter message content for message " + (i + 1) + ": ");
            messages[i] = scan.nextLine();

        } while (!messageService.checkMessageLength(messages[i]));

        // Generate Message ID
        messageIds[i] = messageService.generateMessageId();
        System.out.println("Generated Message ID: " + messageIds[i]);

        // Generate Message Hash
        messageHashes[i] = messageService.generateMessageHash(
                messageIds[i], i, messages[i]);

        System.out.println("Generated Message Hash: " + messageHashes[i]);

        // Display message action menu
        System.out.println("""
                           
                           Select Message Action:
                           1. Send Message
                           2. Store Message
                           0. Disregard Message
                           """);

        System.out.print("Choose option: ");
        int messageOption = scan.nextInt();
        scan.nextLine();

        switch (messageOption) {

            case 1:
                messageStatuses[i] = "Sent";
                System.out.println("Message successfully sent.");
                System.out.println("Message Status: " + messageStatuses[i]);
                totalSentMessages++;
                break;

            case 2:
                messageStatuses[i] = "Stored";
                System.out.println("\nComing Soon...\n");
                
                break;

            case 0:
                messageStatuses[i] = "Disregarded";
                System.out.println("Message Status: " + messageStatuses[i]);
                break;

            default:
                System.out.println("Invalid option.");
                messageStatuses[i] = "Unknown";
                break;
        }
    }

    System.out.println("Total messages sent: " + totalSentMessages);
}
}