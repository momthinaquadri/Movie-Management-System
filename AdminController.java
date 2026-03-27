package com.example.movie_booking_system.controller;

import com.example.movie_booking_system.model.Movie;
import com.example.movie_booking_system.repository.MovieRepository;
import com.example.movie_booking_system.repository.BookingRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminController {

    @Autowired
    private MovieRepository movieRepo;

    @Autowired
    private BookingRepository bookingRepo;

    // Admin Dashboard
    @GetMapping("/admin-dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalMovies", movieRepo.count());
        model.addAttribute("totalBookings", bookingRepo.count());

        return "admin-dashboard";
    }

    // OPEN ADD MOVIE PAGE
    @GetMapping("/add-movie")
    public String showAddMoviePage(Model model) {

        model.addAttribute("movie", new Movie());

        return "add-movie";
    }

    // SAVE MOVIE (NO POSTER)
    @PostMapping("/add-movie")
    public String saveMovie(@ModelAttribute Movie movie) {

        movieRepo.save(movie);

        return "redirect:/admin-dashboard";
    }
}