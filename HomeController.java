package com.example.movie_booking_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.movie_booking_system.repository.MovieRepository;

@Controller
public class HomeController {

    @Autowired
    private MovieRepository movieRepo;

    // Landing Page
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Login Page
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Login Validation
    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          Model model) {

        if (username.equals("admin") && password.equals("admin123")) {
            return "redirect:/admin-dashboard";
        } else {
            model.addAttribute("error", "Invalid Username or Password!");
            return "login";
        }
    }

    // View Movies
    @GetMapping("/movies")
    public String viewMovies(Model model) {
        model.addAttribute("movies", movieRepo.findAll());
        return "view-movies";
    }
}