package com.movies.api.repositories;

import com.movies.api.entities.Actor;
import java.util.List;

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

    // Find all actors with pagination
    Page<Actor> findAll(Pageable pageable);
}
