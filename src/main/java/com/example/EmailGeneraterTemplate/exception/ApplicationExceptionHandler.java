package com.example.EmailGeneraterTemplate.exception;

import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApplicationExceptionHandler {
    @Autowired
    Gson gson;
@ExceptionHandler(CustomeBadException.class)
    public ResponseEntity<String> handlerAuthExpectiob(CustomeBadException e){
    String msgEn=e.getMessage();
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(msgEn);
}
}
