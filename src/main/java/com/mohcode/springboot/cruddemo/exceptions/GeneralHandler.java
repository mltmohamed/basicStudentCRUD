package com.mohcode.springboot.cruddemo.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GeneralHandler {
    // exception pour tout autre erreur
    @ExceptionHandler(Exception.class)
    public ResponseEntity<EleveErorResponse> handlingError(Exception exc){
        EleveErorResponse error = new EleveErorResponse();
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage(exc.getMessage());
        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }
    // exception pour les eleves non trouvé
    @ExceptionHandler(EleveNontrouveException.class)
    public ResponseEntity<EleveErorResponse> handlingError(EleveNontrouveException exc){
        EleveErorResponse error = new EleveErorResponse();
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(exc.getMessage());
        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

}
