package views;

import models.Screen;
import models.Theater;
import utils.InputUtils;

import java.util.List;

public class TheaterView {

    public void showNoTheaterForMovie(String movieName) {
        System.out.println("No theaters found for \"" + movieName + "\".");
    }

    public void showTheaters(List<Theater> theaters) {
        for (int i = 0; i < theaters.size(); i++) {
            Theater theater = theaters.get(i);
            System.out.printf("%d) %s | %s | %s%n", i + 1, theater.getTheaterName(), theater.getTheaterAddress(), theater.getTheaterCity());
        }
    }

    public int getTheaterChoice() {
        return InputUtils.readInt("Choose theater number (or 0 to go back): ");
    }

    public void showTheaterDetails(Theater theater) {
        System.out.println(theater.toString());
    }

    public void showNoScreenForTheater(String theaterName) {
        System.out.println("No screens found for \"" + theaterName + "\".");
    }

    public void showScreens(List<Screen> screens) {
        for (int i = 0; i < screens.size(); i++) {
            Screen screen = screens.get(i);
            System.out.printf("%d) %s%n", i + 1, screen.getScreenName());
        }
    }

    public int getScreenChoice() {
        return InputUtils.readInt("Choose screen number (or 0 to go back): ");
    }
}
