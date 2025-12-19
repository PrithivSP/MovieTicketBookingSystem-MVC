package services.interfaces;

import models.Movie;
import models.Screen;
import models.Theater;

import java.util.List;
import java.util.Map;

public interface TheaterService {
    List<Theater> getTheatersByMovieId(String movieId, String userLocation);

    List<Screen> getScreensForTheaterId(String movieId ,String theaterId);

    Theater getTheaterById(String theaterId);

    Screen getScreenById(String theaterId, String screenId);

    List<Theater> getTheatersNearBy(String userLocation);
}
