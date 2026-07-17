package com.meneses.hotelmanager.interfaces.rest.advice;

import com.meneses.hotelmanager.application.exception.ReservationNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDate;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ReservationNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> handleReservationNotFoundException(
            ReservationNotFoundException exception) {
        return Map.of(
                "timestamp", LocalDate.now(),
                "status", 404,
                "error", "Not Found",
                "message", exception.getMessage()
        );
    }
}
