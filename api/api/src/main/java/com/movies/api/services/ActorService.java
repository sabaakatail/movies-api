package com.movies.api.services;

import com.movies.api.entities.Actor;
import com.movies.api.repositories.ActorRepository;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class ActorService {

    @Autowired
    private ActorRepository actorRepository;

    public ActorService() {
    }

    // Get all actors
    public Page<Actor> getAllActors(Pageable pageable) {
        return actorRepository.findAll(pageable);
    }

    // Get an actor by ID
    public Actor getActorById(Long id) {
        return actorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Actor not found"));

    }

    // Get actors by name
    public Page<Actor> getActorsByName(String name, Pageable pageable) {
        return actorRepository.findByNameContainingIgnoreCase(name, pageable);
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
                .orElseThrow(() -> new RuntimeException("Actor not found"));
    }

    // Remove an actor >>> only by ID currently
    public void deleteActor(Long id) {
        actorRepository.deleteById(id);
    }

}
