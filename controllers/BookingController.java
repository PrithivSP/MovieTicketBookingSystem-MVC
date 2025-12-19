package controllers;

import models.*;
import models.dto.BookingDisplay;
import models.enumerations.BookingStatus;
import services.interfaces.BookingService;
import services.interfaces.UserService;
import views.BookingView;
import views.ConsoleView;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class BookingController {
    private final BookingService bookingService;
    private final UserService userService;
    private final BookingView bookingView;

    public BookingController(BookingService bookingService, UserService userService, BookingView bookingView) {
        this.bookingService = bookingService;
        this.userService = userService;
        this.bookingView = bookingView;
    }

    public Booking proceedBooking(String userId,
                               String theaterId,
                               String screenId,
                               String showId,
                               String showDateId,
                               String showTimeId,
                               List<SeatSnapShot> seatSnapShots,
                               double price) {
        try {
            Booking booking = bookingService.createBooking(userId, theaterId, screenId,showId, showDateId, showTimeId, seatSnapShots, new ArrayList<>(),BookingStatus.BOOKED, price, LocalDateTime.now(), null);
            userService.addBookingToUserHistory(userId, booking);
            bookingView.showBookingSuccess();
            return booking;
        } catch (Exception e) {
            bookingView.showBookingError(e.getMessage());
        }
        return null;
    }


    public void showHistory(String userId) {
        ConsoleView.printHeader("User History");

        List<Booking> history = userService.getHistory(userId);

        if (history == null || history.isEmpty()) {
            System.out.println("No bookings found for this user.");
            return;
        }

        for (Booking booking : history) {
            BookingDisplay bookingDisplay = bookingService. getBookingDisplaySummary(booking);
            bookingView.showHistoryItem(bookingDisplay);
        }
    }

    public void cancelBookingForUserId(String userId) {
        List<Booking> cancellableBookings = bookingService.getCancellableBookings(userId);
        if(cancellableBookings == null || cancellableBookings.isEmpty()) {
            bookingView.showNoCancellableBookings();
            return;
        }
        ConsoleView.printHeader("Cancel Tickets");
        List<BookingDisplay> bookingDisplays = new ArrayList<>();
        for (Booking booking : cancellableBookings) {
            BookingDisplay bookingDisplay = bookingService.getBookingDisplaySummary(booking);
            bookingDisplays.add(bookingDisplay);
        }
        bookingView.showCancellableBookings(bookingDisplays);

        while (true) {
            int bookingChoice = bookingView.getCancelBookingChoice();
            if(bookingChoice == 0) return;
            if (bookingChoice < 1 || bookingChoice > cancellableBookings.size()) {
                System.out.println("Invalid choice.");
                continue;
            }

            Booking chosenBooking = cancellableBookings.get(bookingChoice - 1);
            Set<String> requestedSeats = bookingView.getSeatCancellationInput();
            ValidateAndCancelBooking(chosenBooking, requestedSeats);
            return;
        }
    }

    private void ValidateAndCancelBooking(Booking chosenBooking, Set<String> requestedSeats) {
        while (true) {
            Set<String> bookedSeats =
                    chosenBooking.getBookingSeat()
                            .stream()
                            .map(SeatSnapShot::getSeatLabel)
                            .map(String::toUpperCase)
                            .collect(Collectors.toSet());

            Set<String> invalidSeats =
                    requestedSeats.stream()
                            .filter(seat ->
                                    !bookedSeats.contains(
                                            seat.toUpperCase()
                                    ))
                            .collect(Collectors.toSet());

            if (!invalidSeats.isEmpty()) {
                bookingView.showSeatValidationError(invalidSeats.toString());
                requestedSeats =
                        bookingView.getSeatCancellationInput();
                if (requestedSeats == null) return;
                continue;
            }
            proceedCancellation(chosenBooking, requestedSeats);
            return;
        }
    }

    private void proceedCancellation(Booking booking, Set<String> requestedSeats) {
        Booking updated =
                bookingService.releaseSeatAndUpdateBooking(
                        booking,
                        requestedSeats
                );

        if (updated == null) {
            bookingView.showCancellationError();
            return;
        }

        if (updated.getBookingSeat().isEmpty()) {
            bookingView.showAllTicketsCancelled();
        } else {
            bookingView.showPartialCancellationCompleted();
        }
    }
}
