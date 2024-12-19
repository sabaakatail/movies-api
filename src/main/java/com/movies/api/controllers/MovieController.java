package com.movies.api.controllers;

import com.movies.api.entities.Actor;
import com.movies.api.entities.Movie;
import com.movies.api.exceptions.PaginationValidator;
import com.movies.api.services.ActorService;
import com.movies.api.services.MovieService;

import jakarta.validation.Valid;

import java.time.Year;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movies")

public class MovieController {
    @Autowired
    private MovieService movieService;

    @Autowired
    private ActorService actorService;

    public MovieController() {
    }

    // Get all Movies
    @GetMapping
    public Page<Movie> getAllMovies(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Pageable validatedPageable = PaginationValidator.validate(pageable);
        return movieService.getAllMovies(validatedPageable);
    }

    // Get movie by an ID
    @GetMapping("/{id}")
    public Movie getMovieByID(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }

    // Get movie by name
    @GetMapping(params = "name")
    public Page<Movie> getMoviesByName(@RequestParam String name, Pageable pageable) {
        return movieService.getMoviesByName(name, pageable);
    }

    // Search movies by title
    @GetMapping("/search")
    public Page<Movie> searchMoviesByTitle(@RequestParam String title, Pageable pageable) {
        return movieService.searchMoviesByTitle(title, pageable);
    }

    // Get movies by release year
    @GetMapping(params = "year")
    public Page<Movie> getMovieByYear(@RequestParam Year year, Pageable pageable) {
        return movieService.getMovieByYear(year, pageable);
    }

    // Add a new movie
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Movie addMovie(@Valid @RequestBody Movie movie) {
        return movieService.addMovie(movie);
    }

    // Update an existing movie
    @PatchMapping("/{id}")
    public Movie updateMovie(@PathVariable Long id, @RequestBody Movie updatedMovie) {
        return movieService.updateMovie(id, updatedMovie);
    }

    // delete a movie
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
    }

    // Get movies by Genre
    @GetMapping(params = "genre")
    public Page<Movie> getMoviesByGenre(@RequestParam(name = "genre") Long genreId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Pageable validatedPageable = PaginationValidator.validate(pageable);
        return movieService.getMoviesByGenre(genreId, validatedPageable);
    }

    // Get movies by Actor
    @GetMapping(params = "actor")
    public Page<Movie> getMoviesByActor(@RequestParam(name = "actor") Long actorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Pageable validatedPageable = PaginationValidator.validate(pageable);
        return movieService.getMoviesByActor(actorId, validatedPageable);
    }

    // Get actors in a movie
    @GetMapping("/{movieId}/actors")
    public Page<Actor> getActorsByMovie(@PathVariable Long movieId, @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Pageable validatedPageable = PaginationValidator.validate(pageable);
        return actorService.getActorsByMovie(movieId, validatedPageable);
    }

}
