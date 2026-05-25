/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poeppart2;

/**
 *
 * @author Student
 */
public class Login {
    
           //getters and setters for the variables
    private String Name;
    private String Lastname;
    private String Username;
    private String Password;
    private String phoneNumber;

    public void setName(String name) {
        this.Name = name;
    }

    public void setLastname(String Lastname) {
        this.Lastname = Lastname;
    }

    public void setUsername(String Username) {
        this.Username = Username;
    }

    public void setPassword(String password) {
        this.Password = password;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return Name;
    }

    public String getLastname() {
        return Lastname;
    }

    public String getUsername() {
        return Username;
    }

    public String getPassword() {
        return Password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    //a boolean method that checks the username complexity
    public boolean checkUsernameComplexity(String username) {

        return username.contains("_") && username.length() <= 5;
    }

    //a boolean method that checks the password complexity
    public boolean CheckPasswordComplexity(String password) {

        return password.length() >= 8 && password.length() <= 25 && password.matches(".*[A-Z].*") && password.matches(".*[a-z].*") && password.matches(".*[0-9].*") && password.matches(".*[@#$ *&().]*");

    }

     //a boolean method that checks the if the usersname and password are found
    public boolean LoginUser(String Username, String password) {
        return Username.equals(this.Username) && password.equals(this.Password);
    }

    // a method that checks if the user has registered successfully
    public String RegisterUser(String username, String Password) {

        if (!checkUsernameComplexity(username) && CheckPasswordComplexity(Password)) {
            return "USERNAME IS NOT CORRECTLY FORMATED";
        } else if (checkUsernameComplexity(username) && !CheckPasswordComplexity(Password)) {
            return "PASSWORD IS NOT CORRECTLY FORMATED";
        } else {
            return "THE TWO CONDITIONS HAVE BEEN MET AND THE USER IS REGISTERED ";
        }

    }

     //a boolean method that checks the Phonenumber complexity
    public boolean CheckPhoneNumberComplexity(String phoneNumber) {
        return  phoneNumber.length() == 12 && phoneNumber.startsWith("+27") && phoneNumber.substring(3).chars().allMatch(Character::isDigit);
    }

    // a method that returns a successfull message is the user has loged in successfully
    public String ReturnLoginStatus(boolean loginSuccessful) {
        if (loginSuccessful) {
            return "WELCOME " + getName() + " " + getLastname() + " IT IS GREAT TO SEE YOU AGAIN";
        } else {
            return "USERNAME OR PASSWORD IS INCORRECT ,PLEASE TRY AGAIN";
        }
    }
    
    
}
