package controllers;

import models.*;
import services.interfaces.MovieService;
import views.ConsoleView;
import views.MovieView;

import java.util.List;

public class MovieController {
    private final MovieService movieService;

    private final TheaterController theaterController;

    private final MovieView movieView;

    public MovieController(MovieService movieService, TheaterController theaterController, MovieView movieView) {
        this.movieService = movieService;
        this.theaterController = theaterController;
        this.movieView = movieView;
    }

    public Movie chooseMovieFromAll() {
        List<Movie> movies = movieService.getAllMovies();
        return chooseMovieFromList(movies);
    }

    public Movie chooseMovieFromList(List<Movie> movies) {
        if (movies == null || movies.isEmpty()) {
            movieView.showNoMovie();
            return null;
        }
        while (true) {
            ConsoleView.printHeader("Browse Movies");
            movieView.showMovies(movies);
            int movieChoice = movieView.getMovieChoice();

            if (movieChoice == 0) return null;

            if (movieChoice < 1 || movieChoice > movies.size()) {
                ConsoleView.printInvalidOption();
                continue;
            }

            Movie selectedMovie = movies.get(movieChoice - 1);
            movieView.showMovieDetails(selectedMovie);
            return selectedMovie;
        }
    }

    public Movie searchMovie() {
        while (true) {
            String movieName = movieView.getMovieNameForSearch();
            if(movieName.equals("0")) return null;

            if(movieName.isEmpty()) {
                continue;
            }

            List<Movie>  matchedMovies = movieService.searchMovieByName(movieName);
            if (matchedMovies == null || matchedMovies.isEmpty()) {
                movieView.showNoMovie();
                continue;
            }
            movieView.showMovies(matchedMovies);

            int choice = movieView.getMovieChoice();

            if (choice == 0) {
                // back to entering search text
                continue;
            }

            if (choice < 1 || choice > matchedMovies.size()) {
                ConsoleView.printInvalidOption();
                continue;
            }

            Movie selectedMovie = matchedMovies.get(choice - 1);
            String proceed = movieView.getMovieConfirmationSelection(selectedMovie.getMovieName());

            if(proceed.equalsIgnoreCase("y") || proceed.equalsIgnoreCase("yes")) {
                return selectedMovie;
            }
        }
    }

    public void bookingWithMovieFirstFlow(Movie chosenMovie) {
        Theater chosenTheater = theaterController.chooseTheaterForMovie(
                chosenMovie,
                Session.getInstance().getCurrentUser()
        );
        if(chosenTheater == null) {
            return;
        }
        theaterController.proceedWithScreenAndShowSelection(chosenMovie, chosenTheater);
    }

    public Movie chooseMovieFromTheater(Theater chosenTheater) {
        List<Movie> movieList = movieService.getMoviesForTheater(
                chosenTheater.getMovies()
        );
        return chooseMovieFromList(movieList);
    }
}
