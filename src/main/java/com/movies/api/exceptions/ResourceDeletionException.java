package com.movies.api.exceptions;

public class ResourceDeletionException extends RuntimeException {

    public ResourceDeletionException(String message) {
        super(message);
    }
}