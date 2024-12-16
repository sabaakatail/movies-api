package com.movies.api.services;

import com.movies.api.entities.Movie;
import com.movies.api.exceptions.ResourceNotFoundException;
import com.movies.api.repositories.MovieRepository;

import org.springframework.stereotype.Service;

import java.time.Year;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public MovieService() {
    }

    // Get all movies
    public Page<Movie> getAllMovies(Pageable pageable) {
        return movieRepository.findAll(pageable);
    }

    // Get movies by ID
    public Movie getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie", id));
    }

    // Get movies by name
    public Page<Movie> getMoviesByName(String name, Pageable pageable) {
        return movieRepository.findByNameContainingIgnoreCase(name, pageable);
    }

    // Get a movie using search functionality
    public Page<Movie> searchMoviesByTitle(String title, Pageable pageable) {
        return movieRepository.searchByTitle(title, pageable);
    }

    // Get movies by release Year
    public Page<Movie> getMovieByYear(Year year, Pageable pageable) {
        return movieRepository.findByYear(year, pageable);
    }

    // Add a movie
    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    // Update a movie use Patch
    public Movie updateMovie(Long id, Movie updatedMovie) {
        return movieRepository.findById(id)
                .map(movie -> {
                    // Update fields of the movie selectively
                    if (updatedMovie.getName() != null) {
                        movie.setName(updatedMovie.getName());
                    }
                    if (updatedMovie.getYear() != null) {
                        movie.setYear(updatedMovie.getYear());
                    }

                    if (updatedMovie.getDuration() != 0) {
                        movie.setDuration(updatedMovie.getDuration());
                    }

                    return movieRepository.save(movie);
                })
                .orElseThrow(() -> new ResourceNotFoundException("Movie", id));
    }

    // Delete a Movie
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }

    // Get movies by Genre
    public Page<Movie> getMoviesByGenre(Long genreId, Pageable pageable) {
        return movieRepository.findByGenres_Id(genreId, pageable);
    }

    // Get movies by actor id
    public Page<Movie> getMoviesByActor(Long actorId, Pageable pageable) {
        return movieRepository.findByActors_Id(actorId, pageable);
    }
}
