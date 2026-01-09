package com.example.EmailGeneraterTemplate.service;

import com.example.EmailGeneraterTemplate.Model.EmailRequest;
import com.example.EmailGeneraterTemplate.Model.EmailResponse;
import org.springframework.stereotype.Service;


public interface EmailService {
    EmailResponse generateEmail(EmailRequest request);
}
