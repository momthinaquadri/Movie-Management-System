package com.example.movie_booking_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.movie_booking_system.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    public Object findById(int movieId);
}