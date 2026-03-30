package com.hrd.hw3springbasicrestapi02.exception;


import com.hrd.hw3springbasicrestapi02.model.Venue;
import com.hrd.hw3springbasicrestapi02.model.dto.response.ApiRespnse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundExceptionHandler.class)
    public ProblemDetail handleRuntimeException(NotFoundExceptionHandler e){
        ProblemDetail details = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        details.setProperty("timeStamp", Instant.now());
        details.setType(URI.create("http://localhost:8080/errors/not-found"));
                return details;
    }


    @ExceptionHandler(DumplicatedResourceException.class)
    public ProblemDetail handleDumplicatedResourceException(DumplicatedResourceException d){
        ProblemDetail detail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, d.getMessage());
        detail.setProperty("timeStamp", Instant.now());
        detail.setType(URI.create("http://localhost:8080/errors/duplicate-venue"));
        return detail;
    }

    @ExceptionHandler(BadRequestException.class)
    public ProblemDetail handleBadRequestException(BadRequestException br){
        ProblemDetail detail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, br.getMessage());
        detail.setProperty("timeStamp", Instant.now());
        detail.setType(URI.create("http://localhost:8080/errors/bad-request"));
        return detail;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationExceptions(MethodArgumentNotValidException ex) {

        ProblemDetail detail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        Map<String, String> errors = new HashMap<>();
        for(FieldError e: ex.getBindingResult().getFieldErrors()){
            errors.put(e.getField(), e.getDefaultMessage());
        }

        detail.getTitle();
        detail.setProperty("timeStamp", Instant.now());
        detail.setProperty("errors", errors);
        return detail;
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ProblemDetail handleConstraintViolation( ConstraintViolationException ex) {
        ProblemDetail detail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        Map<String, String> errors = new HashMap<>();
        ex.getConstraintViolations().forEach(error -> {
            errors.put("error", error.getMessage());
        });

        detail.getTitle();
        detail.setProperty("timeStamp", Instant.now());
        detail.setProperty("errors",errors);

        return detail;
    }


}
