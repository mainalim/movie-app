package com.example.demo.repository;

import com.example.demo.model.FavoriteMovie;
import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.transaction.Transactional;
import java.util.Optional;

public interface FavoriteMovieRepository extends JpaRepository<FavoriteMovie, Long> {

    Optional<FavoriteMovie> findByTmdbId(Long tmdbId);

    @Transactional
    void deleteByTmdbId(Long tmdbId);
}
