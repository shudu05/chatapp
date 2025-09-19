/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatapp;
import java.util.Scanner;
/**
 *
 * @author RC_Student_Lab
 */
public class Chatapp {
 public static void main(String [] args) {
     String newUsername = "";
     String newPassword = "";
     Login objLogin = new Login();
     Scanner input = new Scanner(System.in);
     
     //Login details
     System.out.println("Enter your name");
     String name = input.nextLine();
     System.out.println("Enter your surname");
     String surname = input.nextLine();
     
     System.out.println("Enter your username");
     String username = input.nextLine();
     System.out.println("Enter your password");
     String password = input.nextLine();
     System.out.println("Enter your cellphone number");
     String cellNumber = input.nextLine();
     
     if (objLogin.checkUsername(username) && objLogin.checkPasswordComplexity(password)){
         System.out.println("Enter the username you logged in with: ");
         newUsername = input.nextLine();
          System.out.println("Enter the password you logged in with: ");
         newPassword = input.nextLine();
         
         System.out.println(objLogin.returnLoginStatus(username, password, newUsername, newPassword));
         System.out.println("Hello, Welcome back, " + name + " " + surname);
     }else{
         System.out.println(objLogin.registerUSER(username, password,  cellNumber));
     }
 }
                   
   
}
