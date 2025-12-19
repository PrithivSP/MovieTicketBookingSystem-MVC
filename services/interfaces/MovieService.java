package services.interfaces;

import models.Movie;

import java.util.List;
import java.util.Set;

public interface MovieService {
    List<Movie> getAllMovies();

    Movie getMovieById(String movieId);

    List<Movie> searchMovieByName(String movieName);

    List<Movie> getMoviesForTheater(Set<String> movieIds);
}
