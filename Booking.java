package com.example.movie_booking_system.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private int seats;
    private LocalDate date = LocalDate.now();

    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movie movie;

    // Getters

    public String getCustomerName() { return customerName; }
    public int getSeats() { return seats; }
    public LocalDate getDate() { return date; }
    public Movie getMovie() { return movie; }
}