package services.interfaces;

import models.*;

import java.util.List;
import java.util.Set;

public interface ShowService {
    List<Show> getShowsForScreenWithMovie(String movieId, String theaterId, String screenId);

    Set<String> parseSeatInput(String seatLine);

    Set<String> getInvalidSeats(Set<String> requestedSeats, Screen screen);

    Set<String> getAlreadyBookedSeats(Set<String> requestedSeats, ShowTime showTime);
}
