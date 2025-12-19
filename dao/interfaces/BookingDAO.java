package dao.interfaces;

import models.Booking;

import java.util.List;

public interface BookingDAO {
    Booking addBooking(Booking booking);
    List<Booking> getBookingsForUserId(String userId);
    Booking getBookingById(String bookingId);
    List<Booking> getAllBooking();
}
