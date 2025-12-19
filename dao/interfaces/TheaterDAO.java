package dao.interfaces;

import models.Screen;
import models.Show;
import models.Theater;

import java.util.List;

public interface TheaterDAO {
    Theater getTheaterById(String theaterId);
    List<Theater> getAllTheaters();
    List<Screen> getScreensForTheaterId(String theaterId);
    List<Show> getShowsForScreen(String theaterId, String screenId);
}
