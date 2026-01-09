package com.example.EmailGeneraterTemplate.controller;

import com.example.EmailGeneraterTemplate.Model.EmailRequest;
import com.example.EmailGeneraterTemplate.Model.EmailResponse;
import com.example.EmailGeneraterTemplate.exception.CustomeBadException;
import com.example.EmailGeneraterTemplate.service.EmailService;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/email")
public class EmailGeneraterController {
    @Autowired
    Gson gson;
    @Autowired
    private EmailService service;
@PostMapping(value = "/generateContent",consumes = MediaType.APPLICATION_JSON_VALUE,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<EmailResponse> generateEmail(@RequestBody EmailRequest request){
        if(request==null){
            throw new CustomeBadException("Email Content can not be Empty or Null");
        }
        EmailResponse response=service.generateEmail(request);
        return  ResponseEntity.ok(response);
    }
}
