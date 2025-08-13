package com.example.demo.controller;

import com.example.demo.model.MovieDto;
import com.example.demo.service.FavoriteService;
import com.example.demo.service.MovieService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class MovieController {

    private static final Logger logger = LoggerFactory.getLogger(MovieController.class);

    private final MovieService movieService;
    private final FavoriteService favoriteService;

    public MovieController(MovieService movieService, FavoriteService favoriteService) {
        this.movieService = movieService;
        this.favoriteService = favoriteService;
    }

    @GetMapping("/")
    public String home(@RequestParam(value = "query", required = false) String query, Model model) {
        List<MovieDto> movies;
        if (query != null && !query.trim().isEmpty()) {
            logger.info("Searching movies with query: {}", query);
            movies = movieService.searchMovies(query.trim());
        } else {
            logger.info("Loading trending movies for homepage...");
            movies = movieService.getTrendingMovies();
        }

        movies.forEach(movie -> movie.setIsFavorite(favoriteService.isFavorite(movie.getId())));

        model.addAttribute("movies", movies);
        model.addAttribute("query", query != null ? query : "");
        return "index";
    }

    @GetMapping("/movie/{id}")
    public String movieDetails(@PathVariable("id") Long id, Model model){
        MovieDto movie = movieService.getMovieDetails(id);
        if (movie == null) {
            return "redirect:/";
        }
        model.addAttribute("movie", movie);
        boolean isFav = favoriteService.isFavorite(id);
        model.addAttribute("isFavorite", isFav);
        return "detail";
    }

    // REMOVE these methods to avoid conflict:
    // @PostMapping("/favorites/add/{id}")
    // @ResponseBody
    // public String addFavorite(@PathVariable("id") Long id) {...}

    // @PostMapping("/favorites/remove/{id}")
    // @ResponseBody
    // public String removeFavorite(@PathVariable("id") Long id) {...}
}
