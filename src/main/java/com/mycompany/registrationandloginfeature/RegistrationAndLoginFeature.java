/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationandloginfeature;

/**
 *
 * @author Student
 */
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class RegistrationAndLoginFeature {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        String firstName;
        String lastName;
        
        System.out.print("Enter first name: ");
        firstName = input.nextLine();
        
        System.out.print("Enter last name: ");
        lastName = input.nextLine();
        
        
        String username;
        String password;
        String cellPhoneNumber;
        
        System.out.print("Enter username:  ");
        username = input.nextLine();
        
        System.out.print("Enter password:  ");
        password = input.nextLine();
        
        System.out.print("Enter South African cell phone number:  ");
        cellPhoneNumber = input.nextLine();
        
        String result = "";
        String messagea = "";
        String messageb = "";
        String messagec = "";
        
        if (username.length() <= 5 && username.contains("_") ) {
            messagea = "Username Successfully Captured"; 
        }else {
            messagea = "Username is not correctly formatted;please ensure that your username contains an underscore and is no more than five characters in lenghth";
        }
        
         if (password.length() >= 8 && password.matches(".*[a-z].*") && password.matches(".*[A-Z].*") && password.matches(".*[0-9].*") && password.matches(".*[^a-zA-Z0-9].*") ) {
            messageb = "Password Successfully Captured";
        }else {
            messageb = "Password is not correctly formatted,please ensure that the password contains at least eight characters,a letter,a number and a special character";
        }
        
        if (cellPhoneNumber.length() == 12 && cellPhoneNumber.matches("\\+27[0-9]{9}") ) {
            messagec = "Cell Phone Number Successfully Added";
        }else {
            messagec = "Cell phone number incorrectly formatted or does not contain international code";
        }
             
        System.out.println("-----REGISTRATION-----");
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Username : " + username);
        System.out.println("Password : " + password);
        System.out.println("Cell Phone Number : " + cellPhoneNumber);
        System.out.println("Result : " + result);
        System.out.println("Message a : " + messagea);
        System.out.println("Message b : " + messageb);
        System.out.println("Message c : " + messagec);
        
        //Login to the account using the same username and password
        System.out.println("LOGIN TO ACCOUNT");
        String loginUsername;
        String loginPassword;
        String message;
        
        System.out.print("Enter username: ");
        loginUsername = input.nextLine();
        
        System.out.print("Enter password: ");
        loginPassword = input.nextLine();
        
        if (loginUsername.equals(username) && loginPassword.equals(password) ) {
            message = "Welcome " + firstName + " "  +  lastName + ", " + "it is great to see you again.";
    }else{ 
        message = "Username or password incorrect, please try again";
    }
        
        System.out.println("--LOGIN--");
        System.out.println("Login username : " + loginUsername);
        System.out.println("Login password : " + loginPassword);
        System.out.println("Message : " + message);
        
         //After a successful login,the user should be able to send messages
        if (loginUsername.equals(username) && loginPassword.equals(password) ) {
            System.out.println("Welcome to QuickChat");
            
            int userOptions = 0;
            int numberOfMessages =0;
            int messageCount =0;
            String messageA = "" ;
            String messageB = "";
            String messageC = "";
            
            System.out.print("How many messages do you wish to send: ");
            numberOfMessages = input.nextInt();
            input.nextLine();
            
            while (userOptions != 3) {
            System.out.println("\n---MENU---");
            System.out.println("1. Send Messages");
            System.out.println("2. Coming Soon");
            System.out.println("3. Quit");
            
            System.out.print("Options :");
            userOptions = input.nextInt();
            input.nextLine();
            
            if (userOptions == 1) {
                messageA = "Send Message";
            }
            if (userOptions == 2) {
                messageB = "Coming Soon";
            }
            if (userOptions == 3) {
                messageC = "Quit";
                System.out.println("Total messages sent: " + messageCount);
            }
        
        if (userOptions == 1) {
            messageA = "Send Messages";
            
            for (int i = 0;i < numberOfMessages;i++){
        
        long messageID;
        String messageHash = "";
        String recipient;
        String messagee;
        
        messageID = (long)(Math.random() * 9000000000L) + 1000000000L;
        
         System.out.print(
        "Enter recipient number : ");
        recipient = input.nextLine();

        if(recipient.matches("\\+27[0-9]{9}")){

            System.out.print(
            "Enter message : ");
            messagee = input.nextLine();
            
               if (messagee.length() > 250) {
                   System.out.println("Please enter a message of less than 250 characters.");
        } else {
            System.out.println("Message Sent");
        }
        
        String[] words;
        words = messagee.split(" ");
        String firstWord;
        String lastWord;
        firstWord = words[0];
        lastWord = words[words.length - 1];
        messageHash = (String.valueOf(messageID).substring(0, 2) + ":" + messageCount + ":" + firstWord + lastWord).toUpperCase();
        
        int messageOption;
        
            System.out.println("\n---MESSAGE OPTIONS---");
            System.out.println("1. Send Message");
            System.out.println("2. Disregard Message");
            System.out.println("3. Store Message To Send Later");
            
            System.out.print("Choose option : ");
            messageOption = input.nextInt();
            input.nextLine();
            
            if (messageOption == 1) {
            System.out.println("Message successfully sent");
            messageCount++;
            
            System.out.println("Message ID : " + messageID);
            System.out.println("Message Hash : " + messageHash);
            System.out.println("Recipient : " + recipient);
            System.out.println("Message : " + messagee);
        
            }
            if (messageOption == 2 ) {
                System.out.println("Press 0 to delete the message");
                System.out.print("Press 0 to delete the message : ");
                int deleteMessage;
                
                deleteMessage = input.nextInt();
                input.nextLine();
                if(deleteMessage == 0){
                    System.out.println("Message deleted");
                }
            }
            if (messageOption == 3) {
                
                try {
                    FileWriter file = new FileWriter("StoredMessage.json", true);
                    String jsonMessage = "{\n" + "\"MessageID\":\"" + messageID + "\",\n" + "\"MessageHash\":\"" + messageHash + "\",\n" + "\"Recipient\":\"" + recipient + "\",\n" + "\"Message\":\"" + messagee + "\"\n" + "}\n";
                    
                     file.write(jsonMessage);
                     file.close();
                     
                     System.out.println("Message successfully stored");
                     System.out.println("Message ID : " + messageID);
                     System.out.println("Message Hash : " + messageHash);
                     System.out.println("Recipient : " + recipient);
                     System.out.println("Message : " + messagee);
                     
                } catch (IOException e) {
                     System.out.println("Error storing message");
                }
            }
        }
            }
        }
            }
        }
    }
}

