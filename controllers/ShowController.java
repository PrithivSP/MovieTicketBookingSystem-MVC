package controllers;

import models.*;
import models.enumerations.SeatTypes;
import services.ShowServiceImp;
import services.interfaces.BookingService;
import services.interfaces.ShowService;
import utils.InputUtils;
import views.ConsoleView;
import views.ShowView;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ShowController {
    private final ShowService showService;
    private final BookingService bookingService;
    private final BookingController bookingController;
    private final ShowView showView;

    public ShowController(ShowService showService, BookingService bookingService, BookingController bookingController, ShowView showView) {
        this.showService = showService;
        this.bookingService = bookingService;
        this.bookingController = bookingController;
        this.showView = showView;
    }

    public Show chooseShow(Movie chosenMovie, Theater chosenTheater, Screen screen) {
        List<Show> shows = showService.getShowsForScreenWithMovie(
                chosenMovie.getMovieId(),
                chosenTheater.getTheaterId(),
                screen.getScreenId()
        );
        if(shows == null || shows.isEmpty()) {
            showView.showNoShow();
            return null;
        }
        return shows.getFirst();
    }

    public ShowDate chooseShowDate(Show show) {
        List<ShowDate> showDates = show.getDates().values().stream().toList();

        if(showDates.isEmpty()) {
            showView.showNoDates();
            return null;
        }

        while (true) {
            ConsoleView.printHeader("Choose Date");
            showView.showDates(showDates);

            int dateChoice = showView.getShowDateChoice();
            if(dateChoice == 0) return null;

            if(dateChoice < 0 || dateChoice > showDates.size()) {
                ConsoleView.printInvalidOption();
                continue;
            }
            return showDates.get(dateChoice - 1);
        }
    }

    public ShowTime chooseShowTime(ShowDate showDate) {
        List<ShowTime> showTimes = showDate.getShowTimes().values().stream().toList();
        if(showTimes.isEmpty()) {
            showView.showNoShowTime();
        }
        while (true) {
            ConsoleView.printHeader("Choose Time");
            showView.showTimes(showTimes);

            int showTimeChoice = showView.getShowTimeChoice();
            if(showTimeChoice == 0) return null;

            if(showTimeChoice < 0 || showTimeChoice > showTimes.size()) {
                ConsoleView.printInvalidOption();
                continue;
            }
            return showTimes.get(showTimeChoice - 1);
        }
    }

    public Set<String> chooseSeat(Screen screen, ShowTime showTime) {
        ConsoleView.printHeader("Select Seats");
        showView.displaySeats(screen, showTime);
        while (true) {
            Set<String> requestedSeats = getSeatInput();
            if(requestedSeats == null) return null;
            Set<String> invalidSeats = showService.getInvalidSeats(requestedSeats, screen);
            if(!invalidSeats.isEmpty()) {
                showView.showInvalidSeats(invalidSeats);
                continue;
            }
            Set<String> alreadyBookedSeats = showService.getAlreadyBookedSeats(requestedSeats, showTime);
            if(!alreadyBookedSeats.isEmpty()) {
                showView.showAlreadyBookedSeats(alreadyBookedSeats);
                continue;
            }
            return requestedSeats;
        }
    }

    public Set<String> getSeatInput(){
        String seatLine = showView.getSeatsInput().toUpperCase();
        if(seatLine.equals("0")) return null;
       return showService.parseSeatInput(seatLine);
    }

    public List<SeatSnapShot> createSeatSnapShot(Set<String> requestedSeats,Screen screen,ShowTime showTime) {
        List<SeatSnapShot> snapshots = new ArrayList<>();
        for (String label : requestedSeats) {
            SeatTypes type = screen.getSeatTypeMap().get(label);

            double price = (type == SeatTypes.PREMIUM) ? showTime.getPriceOfPremiumSeat()
                    : (type == SeatTypes.CLASSIC) ? showTime.getPriceOfClassicSeat()
                    : showTime.getPriceOfEconomySeat();
            snapshots.add(new SeatSnapShot(label, type, price));

        }
        return snapshots;
    }

    public double getTotalPrice(Set<String> requestedSeats, Screen screen, ShowTime showTime) {
        double total = 0.0;
        for (String label : requestedSeats) {
            SeatTypes type = screen.getSeatTypeMap().get(label);
            if (type == SeatTypes.PREMIUM) total += showTime.getPriceOfPremiumSeat();
            else if (type == SeatTypes.CLASSIC) total += showTime.getPriceOfClassicSeat();
            else total += showTime.getPriceOfEconomySeat();
        }
        return total;
    }

    private String confirmSeatSelection(List<SeatSnapShot> seatSnapShots, double price) {
        return showView.confirmSeatSelection(seatSnapShots, price);
    }

    public void handleSeatSelectionAndBooking(Theater chosenTheater, Screen chosenScreen, Show show, ShowDate chosenShowDate, ShowTime chosenShowTime) {
        Set<String> requestedSeats = chooseSeat(chosenScreen, chosenShowTime);

        if (requestedSeats == null) return;
        List<SeatSnapShot> seatSnapShots = createSeatSnapShot(requestedSeats, chosenScreen, chosenShowTime);
        double totalPrice = getTotalPrice(requestedSeats, chosenScreen, chosenShowTime);
        String confirmSelection = confirmSeatSelection(seatSnapShots, totalPrice);

        if(!confirmSelection.equalsIgnoreCase("y")
                && !confirmSelection.equalsIgnoreCase("yes")) {
            return;
        }
        Booking booked = bookingController.proceedBooking(
                Session.getInstance().getCurrentUser().getUserId(),
                chosenTheater.getTheaterId(),
                chosenScreen.getScreenId(),
                show.getShowId(),
                chosenShowDate.getShowDateId(),
                chosenShowTime.getShowTimeId(),
                seatSnapShots,
                totalPrice
        );
        bookingService.markSeatAsBooked(booked, chosenShowTime, seatSnapShots);
    }
}
