/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.quickchat.quickchat1_part3;

/**
 *
 * @author Makaziwe Mtsweni
 */
public class Login {
    
    private String storedUsername;
    private String storedPassword;
    private String firstName;
    private String lastName;

    
    // CHECK USERNAME
    
    public boolean checkUserName(String username) {
        return username.contains("_") 
               && username.length() <= 5;
    }

   
    // CHECK PASSWORD COMPLEXITY
    
    public boolean checkPasswordComplexity(String password) {
        if (password.length() < 8) return false;

        boolean hasCapital = false;
        boolean hasNumber  = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c))       hasCapital = true;
            if (Character.isDigit(c))           hasNumber  = true;
            if (!Character.isLetterOrDigit(c))  hasSpecial = true;
        }
        return hasCapital && hasNumber && hasSpecial;
    }

   
    // REGISTER USER - stores all user details
    
    public String registerUser(String username, String password,
                                String firstName, String lastName) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please "
                 + "ensure that your username contains an "
                 + "underscore and is no more than 5 characters "
                 + "in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted, please "
                 + "ensure that the password contains at least "
                 + "8 characters, a capital letter, a number, "
                 + "and a special character.";
        }
        this.storedUsername = username;
        this.storedPassword = password;
        this.firstName      = firstName;
        this.lastName       = lastName;
        return "Registration successful.";
    }

   
    // LOGIN USER - returns true if credentials match
   
    public boolean loginUser(String username, String password) {
        return storedUsername != null
            && storedUsername.equals(username)
            && storedPassword.equals(password);
    }

    
    // RETURN LOGIN STATUS MESSAGE
    
    public String returnLoginStatus(boolean success) {
        if (success) {
            return "Welcome " + firstName + " " + lastName
                 + "! It is great to see you again.";
        }
        return "Username or password incorrect, please try again.";
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
}
    

