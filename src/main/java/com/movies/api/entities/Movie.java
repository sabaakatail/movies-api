package com.movies.api.entities;

import java.time.Year;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    @NotBlank(message = "Name cannot be blank")
    private String name;

    @NotNull(message = "Year is required")
    @PastOrPresent(message = "Year must be in the past or present")
    private Year year;

    @Positive(message = "Duration must be a positive number")
    private int duration;

    @ManyToMany
    @JoinTable(name = "movie_actor", joinColumns = @JoinColumn(name = "movie_id"), inverseJoinColumns = @JoinColumn(name = "actor_id"))
    private Set<Actor> actors;

    @ManyToMany
    @JoinTable(name = "movie_genre", joinColumns = @JoinColumn(name = "movie_id"), inverseJoinColumns = @JoinColumn(name = "genre_id"))
    private Set<Genre> genres;

    public Movie() {
    }

    public Movie(String name, Year year, int duration, Set<Actor> actors, Set<Genre> genres) {
        this.name = name;
        this.year = year;
        this.duration = duration;
        this.actors = actors;
        this.genres = genres;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Year getYear() {
        return year;
    }

    public int getDuration() {
        return duration;
    }

    public Set<Actor> getActors() {
        return actors;
    }

    public Set<Genre> getGenres() {
        return genres;
    }

    // Setters

    public void setName(String name) {
        this.name = name;
    }

    public void setYear(Year year) {
        this.year = year;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Override
    public String toString() {
        return String.format("Movie[id=%d, title='%s', year=%s, duration=%s]", id, name, year, duration);
    }

}
