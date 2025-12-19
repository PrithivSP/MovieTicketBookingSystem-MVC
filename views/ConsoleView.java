package views;

public class ConsoleView {
    public static void printHeader(String header) {
        System.out.println("\n=====================================");
        System.out.println("         " + header);
        System.out.println("=====================================\n");
    }

    public static void printInvalidOption() {
        System.out.println("Invalid choice.");
    }

    public static void printGoBackMessage() {
        System.out.println("Enter 0 at any point to go back.");
    }

    public static void printEmptyInput() {
        System.out.println("Empty inputs. Try again.");
    }

    public static void printInputNotValid(String prompt) {
        System.out.println("Invalid " + prompt+ " format");
    }
}
