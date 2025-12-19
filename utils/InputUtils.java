package utils;

import controllers.exceptions.ExitToUserMenu;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputUtils {

    private static final Scanner scanner = new Scanner(System.in);

    public static String readString(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        if (input.equals("-1")) {
            throw new ExitToUserMenu();
        }
        while (input.isEmpty()) {
            System.out.print("Input cannot be empty. Try again: ");
            input = scanner.nextLine().trim();
        }
        return input;
    }

    public static int readInt(String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(scanner.nextLine().trim());
                if (value == -1) {
                    throw new ExitToUserMenu();
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid integer.");
            }
        }
        return value;
    }

    public static String readPasswordForSignUp(String prompt) {
        String password, rePassword;

        while (true) {
            System.out.print(prompt);
            password = scanner.nextLine().trim();

            if (password.isEmpty()) {
                System.out.println("Password cannot be empty. Try again.");
                continue;
            }

            System.out.print("Re-enter password: ");
            rePassword = scanner.nextLine().trim();

            if (!password.equals(rePassword)) {
                System.out.println("Passwords do not match. Please try again.");
                continue;
            }

            break;
        }

        return password;
    }

    public static String readPasswordForLogin(String prompt) {
        String password;
        while (true) {
            System.out.print(prompt);
            password = scanner.nextLine().trim();
            if (password.isEmpty()) {
                System.out.println("Password cannot be empty. Try again.");
                continue;
            }
            break;
        }
        return password;
    }
}
