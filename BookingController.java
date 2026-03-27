package com.example.movie_booking_system.controller;

import com.example.movie_booking_system.model.Movie;
import com.example.movie_booking_system.repository.MovieRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookingController {

    @Autowired
    private MovieRepository movieRepo;

    @GetMapping("/book/{id}")
    public String bookingPage(@PathVariable Long id, Model model){

        Movie movie = movieRepo.findById(id).orElse(null);

        model.addAttribute("movie", movie);

        return "booking";
    }
    
 

}