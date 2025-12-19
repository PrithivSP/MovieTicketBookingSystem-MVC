package dao;

import dao.interfaces.BookingDAO;
import models.Booking;
import java.util.List;

public class BookingDAOImp implements BookingDAO {
    private final DataStore dataStore = DataStore.getInstance();

    @Override
    public Booking addBooking(Booking booking) {
        dataStore.bookings.put(booking.getBookingId(), booking);
        return booking;
    }

    @Override
    public List<Booking> getBookingsForUserId(String userId) {
        return dataStore.bookings.values().stream().filter(booking -> userId.equals(booking.getUserId())).toList();
    }

    @Override
    public Booking getBookingById(String bookingId) {
        return dataStore.bookings.get(bookingId);
    }

    @Override
    public List<Booking> getAllBooking() {
        return dataStore.bookings.values().stream().toList();
    }
}
