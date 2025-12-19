package views;

import utils.InputUtils;


public class UserView {
    public int getAuthChoiceView() {
        System.out.println("1. Login");
        System.out.println("2. SignUp");
        System.out.println("0. Exit");
        return InputUtils.readInt("Enter your choice (or 0 to quit): ");
    }

    public int getLoginChoice() {
        System.out.println("1. Login with phone number");
        System.out.println("2. Login with email id");
        System.out.println("0. Exit");
        return InputUtils.readInt("Enter your choice (or 0 to back): ");
    }

    public String getName() {
        return InputUtils.readString("Enter your name: ");
    }

    public int getAge() {
        return InputUtils.readInt("Enter your age: ");
    }

    public String getLocation() {
        return InputUtils.readString("Enter your location: ");
    }

    public String getEmail() {
        return InputUtils.readString("Enter your email: ");
    }

    public String getPhoneNumber() {
        return InputUtils.readString("Enter your phone number: ");
    }

    public String getPasswordForSignUp() {
        return InputUtils.readPasswordForSignUp("Enter your password: ");
    }

    public String getPasswordForLogin() {
        return InputUtils.readPasswordForLogin("Enter your password: ");
    }

    public void showSignUpSuccess() {
        System.out.println("Signed up successful. Please proceed with login");
    }

    public void showUpdateMenu(String name, String phoneNumber, String email, String location) {
        System.out.println("Current details:");
        System.out.println("1) Name     : " + name);
        System.out.println("2) Phone    : " + phoneNumber);
        System.out.println("3) Email    : " + email);
        System.out.println("4) Location : " + location);
        System.out.println("5) Change Password");
        System.out.println("0) Back");
    }

    public int getUpdateMenuChoice() {
        return InputUtils.readInt("Enter your choice (or 0 to go back): ");
    }

    public void showPasswordDoNotMatch() {
        System.out.println("Password do not match. Try again");
    }

    public void showLoginSuccess(String userName) {
        System.out.println("Logged in. Welcome " + userName + "!");
    }
}
