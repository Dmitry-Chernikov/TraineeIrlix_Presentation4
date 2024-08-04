package com.irlix.presentation4.PayClient.Exceptions;

import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

/**
 * Create by dmitry on 03.08.2024
 *
 * @author : Dmitry Chernikov
 * @date : 03.08.2024
 * @project : PayClient
 * Класс CustomAdvice
 */
@ControllerAdvice(annotations = CustomExceptionHandler.class)
public class CustomAdvice  {

    @ExceptionHandler(ServiceException.class)
    public ResponseEntity<String> handleException(ServiceException e) {
        return new ResponseEntity<>(String.format("%s %s", LocalDateTime.now(), e.getMessage()), HttpStatus.OK);
    }

}
