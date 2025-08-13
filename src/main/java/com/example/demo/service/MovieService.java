package com.example.demo.service;

import com.example.demo.model.MovieDto;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieService {

    @Value("${tmdb.api.key}")
    private String apiKey;

    private final String BASE_URL = "https://api.themoviedb.org/3";

    private final RestTemplate restTemplate = new RestTemplate();

    public List<MovieDto> getTrendingMovies() {
        String url = BASE_URL + "/trending/movie/day?api_key=" + apiKey;
        return fetchMoviesFromUrl(url);
    }

    public List<MovieDto> searchMovies(String query) {
        String url = BASE_URL + "/search/movie?api_key=" + apiKey + "&query=" + query;
        return fetchMoviesFromUrl(url);
    }

    public MovieDto getMovieDetails(Long id) {
        try {
            String url = UriComponentsBuilder.fromHttpUrl(BASE_URL + "/movie/" + id)
                    .queryParam("api_key", apiKey)
                    .queryParam("language", "en-US")
                    .toUriString();

            return restTemplate.getForObject(url, MovieDto.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null; // Or throw a custom exception
        }
    }

    private List<MovieDto> fetchMoviesFromUrl(String url) {
        List<MovieDto> movies = new ArrayList<>();
        try {
            System.out.println("Fetching from URL: " + url); // Debug log for URL
            String response = restTemplate.getForObject(url, String.class);
            System.out.println("API Response: " + response); // Debug log for raw JSON

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response);
            JsonNode results = root.path("results");

            for (JsonNode node : results) {
                MovieDto movie = mapper.treeToValue(node, MovieDto.class);
                movies.add(movie);
            }

            System.out.println("Total movies fetched: " + movies.size()); // Debug log for count

        } catch (Exception e) {
            System.err.println("Error fetching movies from URL: " + url);
            e.printStackTrace();
        }
        return movies;
    }
}
