package services;

import dao.TheaterDAOImp;
import dao.interfaces.TheaterDAO;
import models.*;
import services.interfaces.ShowService;

import java.util.*;

public class ShowServiceImp implements ShowService {
    private final TheaterDAO theaterDAO = new TheaterDAOImp();

    @Override
    public List<Show> getShowsForScreenWithMovie(String movieId, String theaterId, String screenId) {
        List<Show> shows = theaterDAO.getShowsForScreen(theaterId, screenId);
        return shows.stream().filter(show -> movieId.equals(show.getMovieId())).toList();
    }

    @Override
    public Set<String> parseSeatInput(String seatLine) {
        String[] seatArray = seatLine.split(",");
        Set<String> requestedSeats = new HashSet<>();
        for (String seat : seatArray) {
            String trimmed = seat.trim().toUpperCase();
            if (!trimmed.isEmpty()) {
                requestedSeats.add(trimmed);
            }
        }

        return requestedSeats;
    }

    @Override
    public Set<String> getInvalidSeats(Set<String> requestedSeats, Screen screen) {
        Set<String> invalidSeats = new HashSet<>();
        for(String seat: requestedSeats) {
            if(!screen.getSeatTypeMap().containsKey(seat)) {
                invalidSeats.add(seat);
            }
        }
        return invalidSeats;
    }

    @Override
    public Set<String> getAlreadyBookedSeats(Set<String> requestedSeats, ShowTime showTime) {
        Set<String> alreadyBookedSeats = new HashSet<>();
        for(String seat: requestedSeats) {
            String mapped = showTime.getSeats().get(seat);
            if(mapped != null) {
                alreadyBookedSeats.add(seat);
            }
        }
        return alreadyBookedSeats;
    }
}
