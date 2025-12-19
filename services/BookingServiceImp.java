package services;

import dao.BookingDAOImp;
import dao.TheaterDAOImp;
import dao.UserDAOImp;
import dao.interfaces.BookingDAO;
import dao.interfaces.TheaterDAO;
import dao.interfaces.UserDAO;
import models.*;
import models.dto.BookingDisplay;
import models.enumerations.BookingStatus;
import services.interfaces.BookingService;
import services.interfaces.MovieService;
import services.interfaces.TheaterService;

import java.time.LocalDateTime;
import java.util.*;

public class BookingServiceImp implements BookingService{
    private final BookingDAO bookingDAO = new BookingDAOImp();
    private final UserDAO userDAO = new UserDAOImp();
    private final TheaterDAO theaterDAO = new TheaterDAOImp();

    private final TheaterService theaterService = new TheaterServiceImp();
    private final MovieService movieService = new MovieServiceImp();


    @Override
    public Booking createBooking(String userId, String theaterId, String screenId, String showId, String showDateId, String showTimeId, List<SeatSnapShot> seatSnapShots, List<SeatSnapShot> cancelSeat, BookingStatus bookingStatus, double bookingPrice, LocalDateTime bookingCreatedAt, LocalDateTime bookingCancelledAt) {
        String bookingId = UUID.randomUUID().toString();

        Booking book = new Booking(
                bookingId,
                userId,
                theaterId,
                screenId,
                showId,
                showDateId,
                showTimeId,
                seatSnapShots,
                cancelSeat,
                bookingStatus,
                bookingPrice,
                bookingCreatedAt,
                bookingCancelledAt);

        return bookingDAO.addBooking(book);
    }

    @Override
    public List<Booking> getUserBookings(String userId) {
        User user = userDAO.getUserById(userId);
        if (user == null || user.getUserBookingHistory() == null) return new ArrayList<>();
        return user.getUserBookingHistory();
    }

    @Override
    public List<Booking> getCancellableBookings(String userId) {
        List<Booking> result = new ArrayList<>();
        for (Booking b : getUserBookings(userId)) {
            if (b.getBookingStatus() == BookingStatus.BOOKED) {
                result.add(b);
            }
        }
        return result;
    }

    @Override
    public Booking releaseSeatAndUpdateBooking(Booking booking, Set<String> requestedSeats) {
        Show show = theaterDAO.getShowsForScreen(booking.getTheaterId(), booking.getScreenId()).stream().filter(s -> booking.getShowId().equalsIgnoreCase(s.getShowId())).findFirst().orElse(null);
        if (show == null || show.getDates() == null) {
            return null;
        }
        ShowDate showDate = show.getDates().get(booking.getShowDateId());
        if (showDate == null || showDate.getShowTimes() == null) return null;

        ShowTime showTime = showDate.getShowTimes().get(booking.getShowTimeId());
        if (showTime == null) return null;

        for (String seatLabel : requestedSeats) {
            seatLabel = seatLabel.toUpperCase();

            String bookedBy = showTime.getSeats().get(seatLabel);

            if (booking.getBookingId().equals(bookedBy)) {
                showTime.getSeats().put(seatLabel, null);
            }
        }

        List<SeatSnapShot> currentSeats = booking.getBookingSeat();
        if (currentSeats == null) {
            currentSeats = new ArrayList<>();
            booking.setBookingSeat(currentSeats);
        }
        if (booking.getCancelSeat() == null) {
            booking.setCancelSeat(new ArrayList<>());
        }
        double newPrice = booking.getBookingPrice();
        Iterator<SeatSnapShot> it = currentSeats.iterator();
        while (it.hasNext()) {
            SeatSnapShot snap = it.next();
            if (snap == null) continue;
            if (requestedSeats.contains(snap.getSeatLabel())) {
                newPrice -= snap.getSeatPrice();
                booking.getCancelSeat().add(snap);
                it.remove();
            }
        }
        booking.setBookingPrice(newPrice);

        if(currentSeats.isEmpty()) {
            booking.setBookingCancelledAt(LocalDateTime.now());
            booking.setBookingStatus(BookingStatus.CANCELLED);
        }
        return booking;
    }

    @Override
    public void markSeatAsBooked(Booking booked, ShowTime chosenShowTime, List<SeatSnapShot> seatSnapShots) {
        for (SeatSnapShot seatSnapShot: seatSnapShots) {
            String label = seatSnapShot.getSeatLabel().toUpperCase();
            chosenShowTime.getSeats().put(label, booked.getBookingId());
        }
    }

    @Override
    public BookingDisplay getBookingDisplaySummary(Booking booking) {
        Theater theater = theaterService.getTheaterById(booking.getTheaterId());
        Screen screen = theater != null
                ? theaterService.getScreenById(theater.getTheaterId(), booking.getScreenId())
                : null;

        Show show = screen != null
                ? screen.getShows().stream()
                .filter(s -> s.getShowId().equalsIgnoreCase(booking.getShowId()))
                .findFirst().orElse(null)
                : null;

        ShowDate showDate = show != null
                ? show.getDates().get(booking.getShowDateId())
                : null;

        ShowTime showTime = showDate != null
                ? showDate.getShowTimes().get(booking.getShowTimeId())
                : null;

        Movie movie = show != null
                ? movieService.getMovieById(show.getMovieId())
                : null;

        return new BookingDisplay(
                booking,
                theater,
                screen,
                movie,
                show,
                showDate,
                showTime
        );
    }
}
