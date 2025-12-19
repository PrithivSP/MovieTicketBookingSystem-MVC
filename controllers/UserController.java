package controllers;

import controllers.exceptions.ExitApp;
import controllers.exceptions.ExitToUserMenu;
import models.User;
import services.interfaces.UserService;
import utils.ValidationUtils;
import views.ConsoleView;
import views.UserView;

public class UserController {

    private final UserService userService;
    private final UserView userView;

    public UserController(UserService userService, UserView userView) {
        this.userService = userService;
        this.userView = userView;
    }

    public User authentication() {
        while (true) {
            ConsoleView.printHeader("Movie Ticketing App");
            int authChoice = userView.getAuthChoiceView();
            try {
                switch (authChoice) {
                        case 1 -> {
                            return login();
                        }
                        case 2 -> signUp();
                        case 0 -> throw new ExitApp();
                        default -> ConsoleView.printInvalidOption();

                }
            } catch (ExitToUserMenu e) {
                continue;
            }
        }
    }

    private User login() {

        while (true) {
            ConsoleView.printHeader("Login");
            int loginChoice = userView.getLoginChoice();
            User user;
            switch (loginChoice) {
                case 1 -> user = loginWithPhoneNumber();
                case 2 -> user = loginWithEmail();
                case 0 -> {
                    return null;
                }
                default -> {
                    ConsoleView.printInvalidOption();
                    continue;
                }
            }
            if(user != null) {
                userView.showLoginSuccess(user.getUserName());
                return user;
            }
        }
    }
    private User loginWithPhoneNumber() {
        while (true) {
            ConsoleView.printHeader("Login with phone number");
            ConsoleView.printGoBackMessage();
            String phoneNumber = userView.getPhoneNumber();
            if(phoneNumber.equals("0")) return null;
            String password = userView.getPasswordForLogin();
            if(password.equals("0")) return null;
            try {
                return userService.loginWithPhoneNumber(phoneNumber, password);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
    private User loginWithEmail() {
        while (true) {
            ConsoleView.printHeader("Login with phone number");
            ConsoleView.printGoBackMessage();
            String email = userView.getEmail();
            if(email.equals("0")) return null;
            String password = userView.getPasswordForLogin();
            if (password.equals("0")) return null;
            try {
                return userService.loginWithEmail(email, password);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                return null;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
    private void signUp() {
        while (true) {
            ConsoleView.printHeader("Sign Up");
            ConsoleView.printGoBackMessage();
            String name = userView.getName();
            if(name.equals("0")) return;
            int age = userView.getAge();
            if(age == 0) return;
            String email = userView.getEmail();
            if(email.equals("0")) return;
            String phoneNumber = userView.getPhoneNumber();
            if(phoneNumber.equals("0")) return;
            String location = userView.getLocation();
            if(location.equals("0")) return;
            String password = userView.getPasswordForSignUp();
            if(password.equals("0")) return;

            try {
                userService.createUser(name, age, email, phoneNumber, location, password);
                userView.showSignUpSuccess();
                return;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
    public void changeUserLocation() {
        String newLocation = userView.getLocation();
        if(newLocation.isEmpty()) {
            ConsoleView.printEmptyInput();
        }
        userService.updateUserLocation(Session.getInstance().getCurrentUser().getUserId(), newLocation);
    }
    public void updateUserProfile() {
        User currentUser = Session.getInstance().getCurrentUser();
        while (true) {
            ConsoleView.printHeader("Update Profile");
            String name = currentUser.getUserName();
            String phoneNumber = currentUser.getUserPhoneNumber();
            String email = currentUser.getUserEmail();
            String location = currentUser.getUserLocation();

            userView.showUpdateMenu(name, phoneNumber, email, location);

            int updateMenuChoice = userView.getUpdateMenuChoice();

            switch (updateMenuChoice) {
                case 1 -> {
                    String newName = userView.getName();
                    if(newName.isEmpty()) {
                        ConsoleView.printEmptyInput();
                        break;
                    }
                    userService.updateUserName(currentUser.getUserId(), newName);
                }
                case 2 -> {
                    String newPhoneNumber = userView.getPhoneNumber();
                    if(newPhoneNumber.isEmpty()) {
                        ConsoleView.printEmptyInput();
                        break;
                    }
                    if(!ValidationUtils.isValidPhone(newPhoneNumber)) {
                        ConsoleView.printInputNotValid("Phone");
                        break;
                    }
                    userService.updateUserPhoneNumber(currentUser.getUserId(), newPhoneNumber);
                }
                case 3 -> {
                    String newEmail = userView.getEmail();
                    if(newEmail.isEmpty()) {
                        ConsoleView.printEmptyInput();
                        break;
                    }
                    if(!ValidationUtils.isValidEmail(newEmail)) {
                        ConsoleView.printInputNotValid("Email");
                        break;
                    }
                    userService.updateUserEmail(currentUser.getUserId(), newEmail);
                }
                case 4 -> changeUserLocation();
                case 5 -> {
                    String oldPassword = userView.getPasswordForLogin();
                    if(!currentUser.getUserPasswordHash().equals(oldPassword)) {
                        userView.showPasswordDoNotMatch();
                        break;
                    }
                    String newPassword = userView.getPasswordForSignUp();
                    if(newPassword.isEmpty()) {
                        ConsoleView.printEmptyInput();
                        break;
                    }
                    userService.updateUserPassword(currentUser.getUserId(), newPassword);
                }
                case 0 -> {
                    return;
                }
                default -> ConsoleView.printInvalidOption();
            }
        }
    }

}
