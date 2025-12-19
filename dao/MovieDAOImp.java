package dao;

import dao.interfaces.MovieDAO;
import models.Movie;

import java.util.List;

public class MovieDAOImp implements MovieDAO {
    DataStore dataStore = DataStore.getInstance();

    @Override
    public List<Movie> getAllMovies() {
        return dataStore.movies.values().stream().toList();
    }

    @Override
    public Movie getMovieById(String movieId) {
        return dataStore.movies.get(movieId);
    }
}
