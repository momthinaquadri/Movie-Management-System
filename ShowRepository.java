package com.example.movie_booking_system.repository;


import com.example.movie_booking_system.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShowRepository extends JpaRepository<Show,Integer>{}