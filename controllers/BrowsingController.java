package controllers;

import controllers.exceptions.ExitToUserMenu;
import models.*;
import services.TheaterServiceImp;
import services.interfaces.MovieService;
import services.interfaces.TheaterService;
import views.*;

import java.util.List;
import java.util.Set;

public class BrowsingController {

    private final MovieController movieController;
    private final TheaterController theaterController;
    private final BookingController bookingController;
    private final UserController userController;

    private final BrowsingView browsingView;

    public BrowsingController(MovieController movieController, UserController userController, TheaterController theaterController, BookingController bookingController, BrowsingView browsingView) {
        this.movieController = movieController;
        this.userController = userController;
        this.theaterController = theaterController;
        this.bookingController = bookingController;
        this.browsingView = browsingView;
    }

    void userMenu() {
        while (true) {
            try {
                ConsoleView.printHeader("User Menu");
                int userMenuChoice = browsingView.getUserMenuChoice();
                switch (userMenuChoice) {
                    case 1 -> handleBrowseMovieFlow();
                    case 2 ->handleSearchMovieFlow();
                    case 3 -> handleBrowseTheatersFlow();
                    case 4 -> userController.changeUserLocation();
                    case 5 -> handleShowHistory();
                    case 6 -> cancelBooking();
                    case 7 -> userController.updateUserProfile();
                    case 0 -> {
                        return;
                    }
                    default -> {
                        ConsoleView.printInvalidOption();
                    }
                }
            } catch (ExitToUserMenu e) {
                continue;
            }

        }
    }

    private void handleBrowseMovieFlow() {
        Movie chosenMovie = movieController.chooseMovieFromAll();
        if(chosenMovie == null) {
            return;
        }
        movieController.bookingWithMovieFirstFlow(chosenMovie);
    }

    private void handleSearchMovieFlow() {
        ConsoleView.printHeader("Search Movie");
        Movie chosenMovie = movieController.searchMovie();
        if(chosenMovie == null) {
            return;
        }
        movieController.bookingWithMovieFirstFlow(chosenMovie);
    }

    private void handleBrowseTheatersFlow() {
        Theater chosenTheater = theaterController.chooseTheaterNearBy();
        if(chosenTheater == null) {
            return;
        }
        Movie chosenMovie =  movieController.chooseMovieFromTheater(chosenTheater);
        if(chosenMovie == null) {
            return;
        }
        theaterController.proceedWithScreenAndShowSelection(chosenMovie, chosenTheater);
    }
    private void handleShowHistory() {
        bookingController.showHistory(Session.getInstance().getCurrentUser().getUserId());
    }

    private void cancelBooking() {
        bookingController.cancelBookingForUserId(Session.getInstance().getCurrentUser().getUserId());
    }

}
