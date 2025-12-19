package dao;

import models.*;
import models.enumerations.Genre;
import models.enumerations.Languages;
import models.enumerations.MovieCertificate;
import models.enumerations.SeatTypes;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

class DataStore {
    private static DataStore instance = new DataStore();

    HashMap<String, User> users;
    HashMap<String, Theater> theaters;
    HashMap<String, Booking> bookings;
    HashMap<String, Movie> movies;

    private DataStore() {
        users = new HashMap<>();
        theaters = new HashMap<>();
        bookings = new HashMap<>();
        movies = new HashMap<>();
        addSampleData();
    }

    public static DataStore getInstance() {
        if(instance == null) {
            instance = new DataStore();
        }

        return instance;
    }

    // seeding sample data
    private void addSampleData() {

        System.out.println("Loading sample data...");

        User u1 = new User(UUID.randomUUID().toString(), "Max", "9786337697",
                25, "max@zoho.com", "chennai", "max12345", new ArrayList<>());

        User u2 = new User(UUID.randomUUID().toString(), "Holly", "0987654321",
                18, "holly@zoho.com", "chennai", "holly1234", new ArrayList<>());

        users.put(u1.getUserId(), u1);
        users.put(u2.getUserId(), u2);

        Movie m1 = new ThreeDMovie(
                "M1", "Inception", MovieCertificate.S,
                "A thief enters dreams to steal secrets.",
                Genre.SCI_FI, Languages.ENGLISH, "2h 28m",
                50, true, true
        );

        Movie m2 = new RegularMovie(
                "M2", "Vikram", MovieCertificate.UA,
                "A special agent on a dangerous mission.",
                Genre.ACTION, Languages.TAMIL, "2h 55m"
        );

        movies.put(m1.getMovieId(), m1);
        movies.put(m2.getMovieId(), m2);

        LocalDate today = LocalDate.now();
        LocalDate tomorrow = today.plusDays(1);

        HashSet<String> theaterMovies = new HashSet<>();
        theaterMovies.add("M1");

        for (int t = 1; t <= 3; t++) {

            HashMap<String, SeatTypes> seatTypeMap1 = new HashMap<>();
            HashMap<String, SeatTypes> seatTypeMap2 = new HashMap<>();

            for (int i = 1; i <= 5; i++) {
                seatTypeMap1.put("A" + i, SeatTypes.PREMIUM);
                seatTypeMap1.put("B" + i, SeatTypes.CLASSIC);
                seatTypeMap1.put("C" + i, SeatTypes.ECONOMY);

                seatTypeMap2.put("A" + i, SeatTypes.PREMIUM);
                seatTypeMap2.put("B" + i, SeatTypes.CLASSIC);
                seatTypeMap2.put("C" + i, SeatTypes.ECONOMY);
            }

            HashMap<String, ShowTime> s1Day1Times = new HashMap<>();
            s1Day1Times.put("ST1", new ShowTime("ST1", LocalTime.of(10, 0), 250, 200, 150, new HashMap<>()));
            s1Day1Times.put("ST2", new ShowTime("ST2", LocalTime.of(18, 30), 300, 250, 180, new HashMap<>()));

            HashMap<String, ShowTime> s1Day2Times = new HashMap<>();
            s1Day2Times.put("ST1", new ShowTime("ST1", LocalTime.of(10, 0), 250, 200, 150, new HashMap<>()));
            s1Day2Times.put("ST2", new ShowTime("ST2", LocalTime.of(18, 30), 300, 250, 180, new HashMap<>()));

            HashMap<String, ShowDate> s1ShowDates = new HashMap<>();
            s1ShowDates.put("D1", new ShowDate("D1", today, s1Day1Times));
            s1ShowDates.put("D2", new ShowDate("D2", tomorrow, s1Day2Times));

            Show screen1Show = new Show("SH1_S1", "M1", s1ShowDates);

            HashMap<String, ShowTime> s2Day1Times = new HashMap<>();
            s2Day1Times.put("ST1", new ShowTime("ST1", LocalTime.of(10, 0), 250, 200, 150, new HashMap<>()));
            s2Day1Times.put("ST2", new ShowTime("ST2", LocalTime.of(18, 30), 300, 250, 180, new HashMap<>()));

            HashMap<String, ShowTime> s2Day2Times = new HashMap<>();
            s2Day2Times.put("ST1", new ShowTime("ST1", LocalTime.of(10, 0), 250, 200, 150, new HashMap<>()));
            s2Day2Times.put("ST2", new ShowTime("ST2", LocalTime.of(18, 30), 300, 250, 180, new HashMap<>()));

            HashMap<String, ShowDate> s2ShowDates = new HashMap<>();
            s2ShowDates.put("D1", new ShowDate("D1", today, s2Day1Times));
            s2ShowDates.put("D2", new ShowDate("D2", tomorrow, s2Day2Times));

            Show screen2Show = new Show("SH1_S2", "M1", s2ShowDates);

            Screen screen1 = new Screen(
                    "S1", "Screen 1",
                    5, 5, 5, 5,
                    seatTypeMap1,
                    new ArrayList<>(List.of(screen1Show))
            );

            Screen screen2 = new Screen(
                    "S2", "Screen 2",
                    5, 5, 5, 5,
                    seatTypeMap2,
                    new ArrayList<>(List.of(screen2Show))
            );

            HashMap<String, Screen> screens = new HashMap<>();
            screens.put(screen1.getScreenId(), screen1);
            screens.put(screen2.getScreenId(), screen2);

            Theater theater = new Theater(
                    "T" + t,
                    t == 1 ? "PVR Cinemas" : t == 2 ? "Rohini Cinemas" : "Thinnapa Cinemas",
                    t == 1 ? "Anna Nagar" : t == 2 ? "Koyambedu" : "Karur",
                    t <= 2 ? "chennai" : "karur",
                    screens,
                    theaterMovies,
                    new ArrayList<>()
            );

            theaters.put(theater.getTheaterId(), theater);
        }

        System.out.println("Sample Data loaded");
    }
}
