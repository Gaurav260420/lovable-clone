package com.gaurav.projects.lovableclone.error;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.util.List;

public record ApiError(
        HttpStatus status,
        String messgae,
        Instant timestamp,
        @JsonInclude(JsonInclude.Include.NON_NULL)
        List<ApiFieldError> errors
) {
    public ApiError(HttpStatus status, String messgae) {
        this(status, messgae, Instant.now(),null);
    }
    public ApiError(HttpStatus status, String messgae,List<ApiFieldError> errors) {
        this(status, messgae, Instant.now(),errors);
    }
}

record ApiFieldError(
       String field, String message
) {}
