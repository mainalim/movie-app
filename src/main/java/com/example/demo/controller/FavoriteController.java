package com.example.demo.controller;

import com.example.demo.model.MovieDto;
import com.example.demo.service.FavoriteService;
import com.example.demo.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/favorites")
public class FavoriteController {

    private final FavoriteService favoriteService;
    private final MovieService movieService;

    public FavoriteController(FavoriteService favoriteService, MovieService movieService) {
        this.favoriteService = favoriteService;
        this.movieService = movieService;
    }

    @GetMapping
    public String favoritesList(Model model) {
        model.addAttribute("favorites", favoriteService.getAllFavorites());
        return "favorites";
    }

    @PostMapping("/add/{id}")
    public String addToFavorites(@PathVariable Long id) {
        MovieDto movie = movieService.getMovieDetails(id);
        if (movie != null) {
            favoriteService.addToFavorites(movie);
        }
        return "redirect:/movie/" + id;
    }

    @PostMapping("/remove/{id}")
    public String removeFromFavorites(@PathVariable Long id) {
        favoriteService.removeFromFavorites(id);
        return "redirect:/favorites";
    }
}
