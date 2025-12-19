package views;

import models.*;
import models.dto.BookingDisplay;
import utils.InputUtils;

import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BookingView {
    public void showBookingError(String error) {
        System.out.println("Failed to create booking: " + error);
    }

    public void showBookingSuccess() {
        System.out.println("Booking successful!");
    }

    public void showHistoryItem(BookingDisplay bookingDisplay) {
        Booking booking = bookingDisplay.booking();
        Theater theater = bookingDisplay.theater();
        Screen screen = bookingDisplay.screen();
        Movie movie = bookingDisplay.movie();
        Show foundShow = bookingDisplay.show();
        ShowDate showDate = bookingDisplay.showDate();
        ShowTime showTime = bookingDisplay.showTime();
        if (theater != null) {
            System.out.println("Theater         : " + theater.getTheaterName());
        } else {
            System.out.println("Theater ID        : " + booking.getTheaterId() + " (not found)");
        }

        if (screen != null) {
            System.out.println("Screen            : " + screen.getScreenName());
        } else {
            System.out.println("Screen            : (not found)");
        }

        if (foundShow != null) {
            String movieName = null;
            if (foundShow.getMovieId() != null) {
                movieName = (movie != null ? movie.getMovieName() : null);
            }

            System.out.println("Movie             : " + (movieName != null ? movieName : "ID: " + foundShow.getMovieId()));
        } else {
            System.out.println("Show ID           : " + booking.getShowId() + " (not found)");
        }
        if (foundShow != null && foundShow.getDates() != null) {
            showDate = foundShow.getDates().get(booking.getShowDateId());
            if (showDate != null && showDate.getShowTimes() != null) {
                showTime = showDate.getShowTimes().get(booking.getShowTimeId());
            }
        }

        System.out.println("Show Date         : " + (showDate != null ? showDate.getShowDateDate().format(DateTimeFormatter.ofPattern("dd MMM yyyy")) : booking.getShowDateId() + " (not found)"));
        System.out.println("Show Time         : " + (showTime != null ? showTime.getStartTime().format(DateTimeFormatter.ofPattern("hh : mm a")) : booking.getShowTimeId() + " (not found)"));

        if (booking.getBookingSeat() != null && !booking.getBookingSeat().isEmpty()) {
            StringBuilder seats = new StringBuilder();
            for (SeatSnapShot seat : booking.getBookingSeat()) {
                seats.append(seat.getSeatLabel()).append(" ");
            }
            System.out.println("Booked seats      : " + seats.toString().trim());
        }

        if (booking.getCancelSeat() != null && !booking.getCancelSeat().isEmpty()) {
            StringBuilder seats = new StringBuilder();
            for (SeatSnapShot seat : booking.getCancelSeat()) {
                seats.append(seat.getSeatLabel()).append(" ");
            }
            System.out.println("Cancelled seats   : " + seats.toString().trim());
        }

        System.out.println("Booking Status    : " + (booking.getBookingStatus() != null ? booking.getBookingStatus() : "N/A"));
        if (booking.getBookingPrice() != 0.0) {
            System.out.printf("Total Price       : ₹%.2f%n", booking.getBookingPrice());
        }
        System.out.println("Booked At         : " + (booking.getBookingCreatedAt() != null ? booking.getBookingCreatedAt().format(DateTimeFormatter.ofPattern("dd MMM yyyy | hh : mm a")) : "N/A"));

        if (booking.getBookingCancelledAt() != null) {
            System.out.println("Cancelled At      : " + booking.getBookingCancelledAt().format(DateTimeFormatter.ofPattern("dd MMM yyyy | hh : mm a")));
        }
        System.out.println("-----------------------------");
    }

    public void showNoCancellableBookings() {
        System.out.println("No cancellable tickets.");
    }

    public void showCancellableBookings(List<BookingDisplay> cancellableBookings) {
        for (int i = 0; i < cancellableBookings.size(); i++) {
            System.out.printf("%d) ", i + 1);
            showHistoryItem(cancellableBookings.get(i));
        }
    }

    public int getCancelBookingChoice() {
        return InputUtils.readInt("Select booking (or 0 to go back): ");
    }

    public void showSeatValidationError(String message) {
        System.out.println("Invalid Seats: " + message);
    }

    public void showAllTicketsCancelled() {
        System.out.println("All seats cancelled. Booking marked as CANCELLED.");
    }

    public void showPartialCancellationCompleted() {
        System.out.println("Partial cancellation done.");
    }

    public Set<String> getSeatCancellationInput() {
        String input = InputUtils.readString(
                "Enter seats to cancel (e.g. A1 A2) or 0 to go back: "
        );
        if ("0".equals(input)) {
            return null;
        }
        String[] seatArray = input.split(",");
        Set<String> requestedSeats = new HashSet<>();
        for (String seat : seatArray) {
            String trimmed = seat.trim().toUpperCase();
            if (!trimmed.isEmpty()) {
                requestedSeats.add(trimmed);
            }
        }

        return requestedSeats;
    }

    public void showCancellationError() {
        System.out.println("There is a error during cancellation.");
    }
}
