package dao;

import dao.interfaces.TheaterDAO;
import models.Screen;
import models.Show;
import models.Theater;

import java.util.List;

public class TheaterDAOImp implements TheaterDAO {
    DataStore dataStore = DataStore.getInstance();

    @Override
    public Theater getTheaterById(String theaterId) {
        return dataStore.theaters.get(theaterId);
    }

    @Override
    public List<Theater> getAllTheaters() {
        return dataStore.theaters.values().stream().toList();
    }

    @Override
    public List<Screen> getScreensForTheaterId(String theaterId) {
        return dataStore.theaters.get(theaterId).getScreens().values().stream().toList();
    }

    @Override
    public List<Show> getShowsForScreen(String theaterId, String screenId) {
        return dataStore.theaters.get(theaterId).getScreens().get(screenId).getShows();
    }
}
