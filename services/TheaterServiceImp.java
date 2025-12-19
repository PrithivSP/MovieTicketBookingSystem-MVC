package services;

import dao.TheaterDAOImp;
import dao.interfaces.TheaterDAO;
import models.Screen;
import models.Theater;
import services.interfaces.TheaterService;

import java.util.List;

public class TheaterServiceImp implements TheaterService {
    private final TheaterDAO theaterDAO = new TheaterDAOImp();

    @Override
    public List<Theater> getTheatersByMovieId(String movieId, String userLocation) {
        List<Theater> theaters = theaterDAO.getAllTheaters();
        return theaters.stream().filter(theater ->
                theater.getMovies() != null &&
                theater.getTheaterCity().equalsIgnoreCase(userLocation) &&
                theater.getMovies().contains(movieId)).toList();
    }

    @Override
    public List<Screen> getScreensForTheaterId(String movieId ,String theaterId) {
        List<Screen> screens = theaterDAO.getScreensForTheaterId(theaterId);
        return screens.stream().filter(screen ->
                screen.getShows() != null &&
                        screen.getShows().stream().anyMatch(show -> movieId.equals(show.getMovieId()))
                ).toList();
    }

    @Override
    public Theater getTheaterById(String theaterId) {
        return theaterDAO.getTheaterById(theaterId);
    }

    @Override
    public Screen getScreenById(String theaterId, String screenId) {
        return theaterDAO.getScreensForTheaterId(theaterId).stream().filter(screen -> screen != null && screenId.equalsIgnoreCase(screen.getScreenId())).findFirst().orElse(null);
    }

    @Override
    public List<Theater> getTheatersNearBy(String userLocation) {
        return theaterDAO.getAllTheaters().stream().filter(theater -> theater != null && userLocation.equalsIgnoreCase(theater.getTheaterCity())).toList();
    }

}
