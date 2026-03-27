package com.example.movie_booking_system.repository;


import com.example.movie_booking_system.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking,Integer>{

    public Object findById(Long bookingId);
}