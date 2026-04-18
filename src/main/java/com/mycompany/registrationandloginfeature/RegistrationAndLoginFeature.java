/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationandloginfeature;

/**
 *
 * @author Student
 */
import java.util.Scanner;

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
            message = "Welcome " + firstName + ""  +  lastName + ", " + "it is great to see you again.";
    }else{ 
        message = "Username or password incorrect, please try again";
    }
        
        System.out.println("--LOGIN--");
        System.out.println("Login username : " + loginUsername);
        System.out.println("Login password : " + loginPassword);
        System.out.println("Message : " + message);
        
input.close();
    }
}