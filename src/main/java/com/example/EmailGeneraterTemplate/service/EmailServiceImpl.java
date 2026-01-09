package com.example.EmailGeneraterTemplate.service;

import com.example.EmailGeneraterTemplate.Model.EmailRequest;
import com.example.EmailGeneraterTemplate.Model.EmailResponse;
import com.example.EmailGeneraterTemplate.client.AIClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService{
    @Autowired
     private AIClient client;
    @Override
    public EmailResponse generateEmail(EmailRequest request) {
        long startTime=System.currentTimeMillis();
        String emailContent= client.generateEmail(request.getPurpose(),request.getRecipientName(),request.getTone());
        long endTime=System.currentTimeMillis();
        EmailResponse response=new EmailResponse();
        response.setEmail(emailContent);
        response.setAiResponseTimeMs(endTime-startTime);
        return response;
    }
}
