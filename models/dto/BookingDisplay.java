package models.dto;

import models.*;

public record BookingDisplay(
        Booking booking,
        Theater theater,
        Screen screen,
        Movie movie,
        Show show,
        ShowDate showDate,
        ShowTime showTime
) {}
