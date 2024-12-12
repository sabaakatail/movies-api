package com.movies.api.services;

import com.movies.api.entities.Genre;
import com.movies.api.repositories.GenreRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenreService {

    @Autowired
    private GenreRepository genreRepository;

    public GenreService() {
    }

    // 1. Get all genres
    public Page<Genre> getAllGenres(Pageable pageable) {
        return genreRepository.findAll(pageable);
    }

    // 2. Get a genre by ID
    public Genre getGenreById(Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Genre not found"));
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
                .orElseThrow(() -> new RuntimeException("Genre not found"));
    }

    // 5. Delete a genre
    public void deleteGenre(Long id) {
        genreRepository.deleteById(id);
    }
}
