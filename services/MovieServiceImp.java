package services;


import dao.MovieDAOImp;
import dao.interfaces.MovieDAO;
import models.Movie;
import services.interfaces.MovieService;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MovieServiceImp implements MovieService {
    private final MovieDAO movieDAO = new MovieDAOImp();
    public List<Movie> getAllMovies() {
        return movieDAO.getAllMovies();
    }

    @Override
    public Movie getMovieById(String movieId) {
        return movieDAO.getMovieById(movieId);
    }

    @Override
    public List<Movie> searchMovieByName(String movieName) {
        List<Movie> movieList = new ArrayList<>();
        for(Movie movie: movieDAO.getAllMovies()) {
            if(movie.getMovieName().contains(movieName)) {
                movieList.add(movie);
            }
        }
        return movieList;
    }

    @Override
    public List<Movie> getMoviesForTheater(Set<String> movieIds) {
        List<Movie> movieList = new ArrayList<>();
        for(String movieId: movieIds) {
            movieList.add(movieDAO.getMovieById(movieId));
        }
        return movieList;
    }
}
