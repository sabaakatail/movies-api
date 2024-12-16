package com.movies.api.services;

import com.movies.api.entities.Actor;
import com.movies.api.entities.Movie;
import com.movies.api.exceptions.ResourceDeletionException;
import com.movies.api.exceptions.ResourceNotFoundException;
import com.movies.api.repositories.ActorRepository;
import com.movies.api.repositories.MovieRepository;

import org.springframework.stereotype.Service;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class ActorService {

    @Autowired
    private ActorRepository actorRepository;

    @Autowired
    private MovieRepository movieRepository;

    public ActorService() {
    }

    // Get all actors
    public Page<Actor> getAllActors(Pageable pageable) {
        return actorRepository.findAll(pageable);
    }

    // Get an actor by ID
    public Actor getActorById(Long id) {
        return actorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Actor", id));

    }

    // Get actors by name
    public Page<Actor> getActorsByName(String name, Pageable pageable) {
        return actorRepository.findByNameContainingIgnoreCase(name, pageable);
    }

    // Get actors by movie
    public Page<Actor> getActorsByMovie(Long movieId, Pageable pageable) {
        return actorRepository.findByMovies_Id(movieId, pageable);
    }

    // Add an actor
    public Actor addActor(Actor actor) {
        return actorRepository.save(actor);
    }

    // Modify an actor -- for patch partial updates
    public Actor updateActor(Long id, Actor updatedActor) {
        return actorRepository.findById(id)
                .map(actor -> {
                    if (updatedActor.getName() != null) {
                        actor.setName(updatedActor.getName()); // Only update the name if provided
                    }
                    if (updatedActor.getBirthDate() != null) {
                        actor.setBirthDate(updatedActor.getBirthDate()); // Only update the birth date if provided
                    }
                    return actorRepository.save(actor);
                })
                .orElseThrow(() -> new ResourceNotFoundException("Actor", id));
    }

    // Remove an actor >>> only by ID currently
    public void deleteActor(Long id, boolean force) {
        Actor actor = actorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Actor", id));

        if (!force) {
            // Check if there are associated movies
            long associatedMovies = movieRepository.countByActorsContaining(actor);
            if (associatedMovies > 0) {
                throw new ResourceDeletionException(
                        "Cannot delete actor " + actor.getName() + " because they are associated with "
                                + associatedMovies + " movies");
            }
        }

        // If force is true or no associations exist, delete relationships first
        if (force) {
            Set<Movie> moviesWithActor = movieRepository.findByActorsContaining(actor);
            for (Movie movie : moviesWithActor) {
                movie.getActors().remove(actor);
                movieRepository.save(movie);
            }
        }

        // Delete the actor
        actorRepository.delete(actor);
    }

}
