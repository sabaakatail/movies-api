package com.movies.api.exceptions;

import org.springframework.data.domain.Pageable;

public class PaginationValidator {
    public static Pageable validate(Pageable pageable) {
        if (pageable.getPageNumber() < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }
        if (pageable.getPageSize() > 1000) {
            throw new IllegalArgumentException("Page size cannot be greater than 1000");
        }
        return pageable;
    }
}
