package com.rikkei.bai3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {
    private static final List<Map<String, String>> mockMovies = new ArrayList<>();

    static {
        mockMovies.add(Map.of("id", "M001", "title", "Inception", "genre", "Sci-Fi"));
        mockMovies.add(Map.of("id", "M002", "title", "The Matrix", "genre", "Sci-Fi"));
        mockMovies.add(Map.of("id", "M003", "title", "The Conjuring", "genre", "Horror"));
        mockMovies.add(Map.of("id", "M004", "title", "Interstellar", "genre", "Sci-Fi"));
    }
    @GetMapping("/{movieId}")
    public ResponseEntity<?> getMoviebyId(@PathVariable("movieId") String movieId) {
        return mockMovies.stream()
                .filter(movie -> movie.get("id").equalsIgnoreCase(movieId))
                .findFirst()
                .map(movie -> ResponseEntity.ok().body(movie))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Map<String, String>>> getMoviesByGenre(@RequestParam(value = "genre", required = false) String genre) {
        if(genre == null || genre.isBlank()) {
            return ResponseEntity.ok(mockMovies);
        }
        List<Map<String, String>> filteredMovies = mockMovies.stream()
                .filter(movie -> movie.get("genre").equalsIgnoreCase(genre))
                .collect(Collectors.toList());

        return ResponseEntity.ok(filteredMovies);
    }
}
