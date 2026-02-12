package com.jsp.model;

import org.springframework.stereotype.Component;

@Component
public class Movie {

    private String movieName = "Inception";
    private int availableSeats = 50;

    public String getMovieName() {
        return movieName;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void bookTicket(int seats) {
        if (seats <= availableSeats) {
            availableSeats -= seats;
            System.out.println("Tickets Booked Successfully");
        } else {
            System.out.println("Not Enough Seats");
        }
    }
}
