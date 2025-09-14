package com.example.houserentappproject;
public class userInfo {
    private int id;
    private String userFullName;
    private String userEmail;
    private String userPassword;
    private String userContact;
    private String userType;
    private String createdAt;

    // Default constructor
    public userInfo() {
    }
    // Constructor with all parameters
    public userInfo(int id, String userFullName, String userEmail, String userPassword, 
                   String userContact, String userType, String createdAt) {
        this.id = id;
        this.userFullName = userFullName;
        this.userEmail = userEmail;
        this.userPassword = userPassword;
        this.userContact = userContact;
        this.userType = userType;
        this.createdAt = createdAt;
    }
    // Constructor for backward compatibility
    public userInfo(String userFullName, String userEmail, String userPassword, String userContact) {
        this.userFullName = userFullName;
        this.userEmail = userEmail;
        this.userPassword = userPassword;
        this.userContact = userContact;
        this.userType = "user"; // default user type
    }
    // Getters
    public int getId() {
        return id;
    }

    public String getUserFullName() {
        return userFullName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public String getUserContact() {
        return userContact;
    }

    public String getUserType() {
        return userType;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setUserFullName(String userFullName) {
        this.userFullName = userFullName;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public void setUserContact(String userContact) {
        this.userContact = userContact;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    // Check if user is admin
    public boolean isAdmin() {
        return "admin".equals(userType);
    }

    // Check if user is regular user
    public boolean isUser() {
        return "user".equals(userType);
    }

    @Override
    public String toString() {
        return "userInfo{" +
                "id=" + id +
                ", userFullName='" + userFullName + '\'' +
                ", userEmail='" + userEmail + '\'' +
                ", userContact='" + userContact + '\'' +
                ", userType='" + userType + '\'' +
                ", createdAt='" + createdAt + '\'' +
                '}';
    }
}
