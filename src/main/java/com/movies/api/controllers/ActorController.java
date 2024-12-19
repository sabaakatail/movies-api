package com.movies.api.controllers;

import com.movies.api.entities.Actor;
import com.movies.api.exceptions.PaginationValidator;
import com.movies.api.services.ActorService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/actors")

public class ActorController {
    @Autowired
    private ActorService actorService;

    public ActorController() {
    }

    // Get all actors
    @GetMapping
    public Page<Actor> getAllActors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Pageable validatedPageable = PaginationValidator.validate(pageable);
        return actorService.getAllActors(validatedPageable);

    }

    // Get an actor by ID
    @GetMapping("/{id}")
    public Actor getActorById(@PathVariable Long id) {
        return actorService.getActorById(id);
    }

    // Get an actor by name
    @GetMapping(params = "name")
    public Page<Actor> getActorsByName(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam String name) {
        Pageable pageable = PageRequest.of(page, size);
        Pageable validatedPageable = PaginationValidator.validate(pageable);
        return actorService.getActorsByName(name, validatedPageable);
    }

    // Create a new actor
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Actor addActor(@Valid @RequestBody Actor actor) {
        return actorService.addActor(actor);
    }

    // Update an existing actor using PATCH
    @PatchMapping("/{id}")
    public Actor updateActor(@PathVariable Long id, @RequestBody Actor updatedActor) {
        return actorService.updateActor(id, updatedActor);
    }

    // Delete an actor by ID
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActor(@PathVariable Long id,
            @RequestParam(defaultValue = "false") boolean force) {
        actorService.deleteActor(id, force);

    }

}
