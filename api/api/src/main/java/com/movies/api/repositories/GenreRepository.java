package com.movies.api.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.movies.api.entities.Genre;

@Repository
public interface GenreRepository extends JpaRepository<Genre, Long> {

    Page<Genre> findByName(String name, Pageable pageable);

    Page<Genre> findById(long id);
}