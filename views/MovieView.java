package views;

import models.Movie;
import models.ThreeDMovie;
import utils.InputUtils;

import java.util.ArrayList;
import java.util.List;

public class MovieView {
    public void showMovies(List<Movie> movies) {
        int index = 1;
        for (Movie movie : movies) {
            System.out.printf("%d) %s | %s | %s | %s %n", index, movie.getMovieName(), movie.getMovieGenre(), movie.getMovieDuration(), movie.getMovieLanguage());
            index++;
        }
    }

    public void showNoMovie() {
        System.out.println("No Movies available for given inputs.");
    }

    public int getMovieChoice() {
        return InputUtils.readInt("Enter your movie choice (or 0 to go back): ");
    }

    public void showMovieDetails(Movie movie) {
        System.out.println("\n\n-------------------------------------------");
        System.out.println("Movie name       : " + movie.getMovieName());
        System.out.println("Certificate      : " + movie.getMovieEligibility());
        System.out.println("Description      : " + movie.getMovieDescription());
        System.out.println("Genre            : " + movie.getMovieGenre());
        System.out.println("Language         : " + movie.getMovieLanguage());
        System.out.println("Duration         : " + movie.getMovieDuration());
        System.out.println("Movie Type       : " + movie.getMovieType());

        if (movie instanceof ThreeDMovie) {
            ThreeDMovie threeDMovie = (ThreeDMovie) movie;
            System.out.println("3D Glass Info    : " + threeDMovie.getGlassInfo());
        }

        System.out.println("-------------------------------------------\n\n");

    }

    public String getMovieNameForSearch() {
        return InputUtils.readString("Enter movie name to search (or 0 to go back): ");
    }

    public String getMovieConfirmationSelection(String movieName) {
        return InputUtils.readString("Confirm your selection \"" + movieName + "\" (y/ n): ");
    }
}
