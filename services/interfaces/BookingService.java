package services.interfaces;

import models.*;
import models.dto.BookingDisplay;
import models.enumerations.BookingStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

public interface BookingService {
    Booking createBooking(String userId, String theaterId, String screenId, String showId, String showDateId, String showTimeId, List<SeatSnapShot> seatSnapShots, List<SeatSnapShot> cancelSeat, BookingStatus bookingStatus, double bookingPrice, LocalDateTime bookingCreatedAt, LocalDateTime bookingCancelledAt);

    List<Booking> getUserBookings(String userId);

    List<Booking> getCancellableBookings(String userId);

    BookingDisplay getBookingDisplaySummary(Booking booking);

    Booking releaseSeatAndUpdateBooking(Booking booking, Set<String> requestedSeats);

    void markSeatAsBooked(Booking booked, ShowTime chosenShowTime, List<SeatSnapShot> seatSnapShots);
}
