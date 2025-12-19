package views;

import models.Screen;
import models.SeatSnapShot;
import models.ShowDate;
import models.ShowTime;
import models.enumerations.SeatTypes;
import utils.InputUtils;

import java.util.*;

public class ShowView {

    public void showDates(List<ShowDate> dates) {
        System.out.println("\n Available Dates: ");
        for (int i = 0; i < dates.size(); i++) {
            System.out.printf("%d) %s \n", i + 1, dates.get(i).getShowDateDate());
        }
    }

    public int getShowDateChoice() {
        return InputUtils.readInt("Choose date (or 0 to go back): ");
    }

    public void showTimes(List<ShowTime> showTimes) {
        System.out.println("\n Available Times: ");
        for (int i = 0; i < showTimes.size(); i++) {
            ShowTime showTime = showTimes.get(i);
            System.out.printf("%d) %s  | Premium: %.2f  Classic: %.2f  Economy: %.2f\n", i + 1, showTime.getStartTime(), showTime.getPriceOfPremiumSeat(), showTime.getPriceOfClassicSeat(), showTime.getPriceOfEconomySeat());

        }
    }

    public int getShowTimeChoice() {
        return InputUtils.readInt("Choose time (or 0 to go back): ");
    }

    public void showNoShow() {
        System.out.println("Internal error: No shows found for this screen.");
    }

    public void showNoDates() {
        System.out.println("Internal error: No dates found for this show.");
    }

    public void showNoShowTime() {
        System.out.println("Internal error: No show times found for this date.");
    }

    public void displaySeats(Screen chosenScreen, ShowTime chosenShowTime) {
        System.out.println("Seat map (X = booked, O = available)");
        System.out.println("Legend: (P)=Premium (C)=Classic (E)=Economy");

        TreeMap<String, List<String>> rows = new TreeMap<>();
        List<String> labels = new ArrayList<>(chosenScreen.getSeatTypeMap().keySet());
        labels.sort(Comparator.naturalOrder());

        for (String label : labels) {
            String row = label.replaceAll("\\d+$", "");
            rows.computeIfAbsent(row, _ -> new ArrayList<>()).add(label);
        }

        for (Map.Entry<String, List<String>> entry : rows.entrySet()) {
            System.out.println(entry.getKey() + " ");
            for (String label : entry.getValue()) {

                SeatTypes seatType = chosenScreen.getSeatTypeMap().get(label);

                boolean isBooked = (chosenShowTime.getSeats().get(label) != null);
                String typeChar = seatType == SeatTypes.PREMIUM ? "P" : (seatType == SeatTypes.CLASSIC ? "C" : "E");
                String mark = isBooked ? "X" : "O";
                System.out.printf("%s(%s)%s  ", label, typeChar, mark);
            }
            System.out.println();
        }
    }

    public String getSeatsInput() {
        return InputUtils.readString("\nEnter seat labels to book (comma separated, e.g. A1,A2) or 0 to cancel: ");
    }

    public void showInvalidSeats(Set<String> invalidSeats) {
        System.out.print("Invalid Seats: ");
        for(String seat: invalidSeats) {
            System.out.print(seat + " ");
        }
    }

    public void showAlreadyBookedSeats(Set<String> invalidSeats) {
        System.out.print("Already booked Seats: ");
        for(String seat: invalidSeats) {
            System.out.print(seat + " ");
        }
    }

    public String confirmSeatSelection(List<SeatSnapShot> seatSnapShots, double price) {
        System.out.println("\nBooking Summary");
        for (SeatSnapShot seatSnapShot : seatSnapShots) {
            System.out.printf(" %s | %s | %.2f%n", seatSnapShot.getSeatLabel(), seatSnapShot.getSeatType(), seatSnapShot.getSeatPrice());
        }

        System.out.printf("\nTotal: %.2f\n", price);

        return InputUtils.readString("Confirm booking (y/n): ");
    }
}
