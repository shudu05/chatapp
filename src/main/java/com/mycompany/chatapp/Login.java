/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapp;

/**
 *
 * @author RC_Student_Lab
 */
class Login {
    //Method to check username
    public boolean checkUsername(String username){
        if (username.length() <= 5 && username.contains("_")) {
            return true;
        }else{
            return false;
        }
    }
        //Method to check password
           public boolean checkPasswordComplexity(String password){
            boolean hasLength = password.length() >= 8;
            boolean hasUppercase = password.matches(".*[A-Z].*");
            boolean hasNumbers = password.matches(".*[0-9].*");
            boolean hasSpecialCharacters = password.chars().anyMatch(c-> !Character.isLetterOrDigit(c));
            return hasLength && hasUppercase && hasNumbers && hasSpecialCharacters;
        }
    //Method to check Cellphone number
           public boolean checkCellphonenumber(String number){
           boolean hasDigits = number.length()==12;
           boolean hasInternationalCode = number.startsWith("+27");
           boolean hasNumber = number.matches((".*[0-9].*"));
           return hasDigits && hasInternationalCode && hasNumber;
           }
           
           //Method to check if username, the password and the cellphone number are correct
           public String registerUSER(String username, String password, String number){
               boolean correctUsername = checkUsername (username);
               boolean correctPassword = checkPasswordComplexity(password);
               boolean correctNumber = checkCellphonenumber(number);
               
               if (!correctUsername){
                   return "Incorrect username";
               }
               if (!correctPassword){
                   return "Incorrect password";
               }
               if (!correctNumber){
                   return "Incorrect number";
               }
               return "Username, password and cellphonenumber is correct";
           }
           //logging in the user if the username and password match
           public boolean loginUser(String username, String password, String newUsername, String newPassword){
              boolean correctLogin = newUsername.equals(username) && newPassword.equals(password);
               return correctLogin;
           
            }    
    
           public String returnLoginStatus(String username, String password, String newUsername, String newPassword){
               if (loginUser(username, password, newUsername, newPassword)){
                   return "Correct login";
               } else {
                   return "Incorrect username or password";
               }
           }
           
}
