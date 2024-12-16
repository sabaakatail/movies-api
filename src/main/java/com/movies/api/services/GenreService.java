package com.movies.api.services;

import com.movies.api.entities.Genre;
import com.movies.api.entities.Movie;
import com.movies.api.exceptions.ResourceDeletionException;
import com.movies.api.exceptions.ResourceNotFoundException;
import com.movies.api.repositories.GenreRepository;
import com.movies.api.repositories.MovieRepository;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class GenreService {

    @Autowired
    private GenreRepository genreRepository;
    @Autowired
    MovieRepository movieRepository;

    public GenreService() {
    }

    // 1. Get all genres
    public Page<Genre> getAllGenres(Pageable pageable) {
        return genreRepository.findAll(pageable);
    }

    // 2. Get a genre by ID
    public Genre getGenreById(Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre", id));
    }

    // 3. Create a new genre
    public Genre createGenre(Genre genre) {
        return genreRepository.save(genre);
    }

    // 4. Update an existing genre
    public Genre updateGenre(Long id, Genre updatedGenre) {
        return genreRepository.findById(id)
                .map(genre -> {
                    genre.setName(updatedGenre.getName());
                    return genreRepository.save(genre);
                })
                .orElseThrow(() -> new ResourceNotFoundException("Genre", id));
    }

    // 5. Delete a genre
    public void deleteGenre(Long id, boolean force) {
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre", id));

        if (!force) {
            // Check if there are associated movies
            long associatedMovies = movieRepository.countByGenresContaining(genre);
            if (associatedMovies > 0) {
                throw new ResourceDeletionException("Cannot delete genre " + genre.getName() + " because it has "
                        + associatedMovies + " associated movies");

            }
        }

        // If force is true or no associations exist, delete relationships first
        if (force) {
            Set<Movie> moviesWithGenre = movieRepository.findByGenresContaining(genre);
            for (Movie movie : moviesWithGenre) {
                movie.getGenres().remove(genre);
                movieRepository.save(movie); // Update movie to reflect the removal of the genre
            }
        }

        // Delete the genre
        genreRepository.delete(genre);
    }
}
