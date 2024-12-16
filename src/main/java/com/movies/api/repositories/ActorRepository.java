package com.movies.api.repositories;

import com.movies.api.entities.Actor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {

    // find by ID
    Page<Actor> findById(Long id, Pageable pageable);

    // Find actors by name containing a specific string
    Page<Actor> findByNameContainingIgnoreCase(String namePart, Pageable pageable);

    // Get actors in a specific movie using movie Id
    Page<Actor> findByMovies_Id(Long movieId, Pageable pageable);

}
