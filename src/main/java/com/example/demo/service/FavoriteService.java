package com.example.demo.service;

import com.example.demo.model.FavoriteMovie;
import com.example.demo.model.MovieDto;
import com.example.demo.repository.FavoriteMovieRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class FavoriteService {

    @Autowired
    private FavoriteMovieRepository favoriteRepo;

    public void addToFavorites(MovieDto movieDto) {
        if (movieDto == null || movieDto.getId() == null) {
            return;
        }
        if (!isFavorite(movieDto.getId())) {
            FavoriteMovie favorite = new FavoriteMovie();
            favorite.setTmdbId(movieDto.getId());
            favorite.setTitle(movieDto.getTitle());
            favorite.setPosterPath(movieDto.getPosterPath());
            favorite.setOverview(movieDto.getDescription());
            favorite.setVoteAverage(movieDto.getRating());
            favorite.setReleaseDate(movieDto.getReleaseDate());
            favoriteRepo.save(favorite);
        }
    }

    public boolean isFavorite(Long tmdbId) {
        return favoriteRepo.findByTmdbId(tmdbId).isPresent();
    }

    public List<FavoriteMovie> getAllFavorites() {
        return favoriteRepo.findAll();
    }

    public void removeFromFavorites(Long tmdbId) {
        favoriteRepo.findByTmdbId(tmdbId).ifPresent(favoriteRepo::delete);
    }
}
