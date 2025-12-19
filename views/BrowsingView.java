package views;

import utils.InputUtils;

public class BrowsingView {
    public int getUserMenuChoice() {
        System.out.println("1. Browse movies");
        System.out.println("2. Browse Movie by name");
        System.out.println("3. Browse near by theaters");
        System.out.println("4. Change location");
        System.out.println("5. Show Booking History");
        System.out.println("6. Cancel a Booking");
        System.out.println("7. Update Profile");
        System.out.println("0. Back");
        return InputUtils.readInt("Enter your choice (or 0 to go back): ");
    }
}