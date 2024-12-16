package com.movies.api.repositories;

import com.movies.api.entities.Actor;
import com.movies.api.entities.Genre;
import com.movies.api.entities.Movie;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Year;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository

public interface MovieRepository extends JpaRepository<Movie, Long> {

    Page<Movie> findByNameContainingIgnoreCase(String namePart, Pageable pageable);

    Page<Movie> findByYear(Year year, Pageable pageable);

    Page<Movie> findByGenres_Id(Long genreId, Pageable pageable);

    Page<Movie> findByActors_Id(Long actorId, Pageable pageable);

    // to use search functionality

    @Query("SELECT m FROM Movie m WHERE LOWER(m.name) LIKE LOWER(CONCAT('%', :title, '%'))")
    Page<Movie> searchByTitle(@Param("title") String title, Pageable pageable);

    // for Handling Deletions with Relationships --- here is where we count the
    // connections:

    long countByGenresContaining(Genre genre);

    Set<Movie> findByGenresContaining(Genre genre);

    long countByActorsContaining(Actor actor);

    Set<Movie> findByActorsContaining(Actor actor);

}