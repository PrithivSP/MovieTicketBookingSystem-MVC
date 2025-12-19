package controllers;

import models.*;
import services.TheaterServiceImp;
import services.interfaces.TheaterService;
import views.ConsoleView;
import views.TheaterView;

import java.util.List;
import java.util.Set;

public class TheaterController {
    private final TheaterService theaterService;

    private final ShowController showController;

    private final TheaterView theaterView;

    public TheaterController(TheaterService theaterService, ShowController showController, TheaterView theaterView) {
        this.theaterService = theaterService;
        this.showController = showController;
        this.theaterView = theaterView;
    }

    Theater chooseTheaterForMovie(Movie movie, User user) {
       List<Theater> theaters = theaterService.getTheatersByMovieId(movie.getMovieId(), user.getUserLocation());
       if(theaters == null || theaters.isEmpty()) {
           theaterView.showNoTheaterForMovie(movie.getMovieName());
           return null;
       }
        return chooseTheaterFromList(theaters);
   }

   Theater chooseTheaterNearBy() {
       List<Theater> theaterList = theaterService.getTheatersNearBy(Session.getInstance().getCurrentUser().getUserLocation());
       return chooseTheaterFromList(theaterList);
   }

    void proceedWithScreenAndShowSelection(Movie chosenMovie, Theater chosenTheater) {
        Screen chosenScreen = chooseScreenForTheater(chosenMovie, chosenTheater);
        if (chosenScreen == null) {
            return;
        }
        Show show = showController.chooseShow(chosenMovie, chosenTheater, chosenScreen);
        if(show == null) {
            return;
        }

        ShowDate chosenShowDate = showController.chooseShowDate(show);
        if(chosenShowDate == null) {
            return;
        }

        ShowTime chosenShowTime = showController.chooseShowTime(chosenShowDate);
        showController.handleSeatSelectionAndBooking(chosenTheater,
                chosenScreen,
                show,
                chosenShowDate,
                chosenShowTime);
    }

    Screen chooseScreenForTheater(Movie chosenMovie, Theater theater) {
        List<Screen> screens = theaterService.getScreensForTheaterId(chosenMovie.getMovieId(), theater.getTheaterId());
        if(screens == null || screens.isEmpty()) {
            theaterView.showNoScreenForTheater(theater.getTheaterName());
            return null;
        }
        while (true) {
            ConsoleView.printHeader("Choose Screen");
            theaterView.showScreens(screens);
            int screenChoice = theaterView.getScreenChoice();
            if(screenChoice == 0) return null;
            if(screenChoice < 0 || screenChoice > screens.size()) {
                ConsoleView.printInvalidOption();
                continue;
            }

            return screens.get(screenChoice - 1);
        }
    }

    private Theater chooseTheaterFromList(List<Theater> theaters) {
        while (true) {
            ConsoleView.printHeader("Choose Theater");
            theaterView.showTheaters(theaters);

            int choice = theaterView.getTheaterChoice();
            if (choice == 0) return null;

            if (choice < 1 || choice > theaters.size()) {
                ConsoleView.printInvalidOption();
                continue;
            }

            return theaters.get(choice - 1);
        }
    }

}
