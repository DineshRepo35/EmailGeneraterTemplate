package com.example.EmailGeneraterTemplate.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.util.List;
import java.util.Map;

@Component
public class AIClient {

    @Value("${groq.api.key}")
    private String apiKey;
    @Value("${groq.api.url}")
    private String GROQ_URL;
    @Value("${groq.model}")
    private String model;

    @Autowired
    private RestTemplate restTemplate;
    public String generateEmail(String purpose,String name,String tone){
        String prompt = String.format(
                "Write a short, %s and customer-friendly email to %s for the purpose of %s.",
                tone, name, purpose
        );
//        String prompt = "Write a professional,concise email suitable for sending via Gmail.use a clear Subject " +
//                "line,greeting,short paragraphs for the main content and a closing with signeture. Do not include " +
//                "extra phrases like Here is a short email or unnecessary placeholders puprpose:"+purpose+" " +
//                "Recipient name"+name+"Tone:"+tone+" Write the email exactly as it shold apper in a real email client";
        Map<String, Object> body = Map.of(
                "model", model,
                "messages", List.of(
                        Map.of("role", "user", "content", prompt)
                ),
                "temperature", 1,
                "max_tokens", 1024,
                "top_p", 1
        );
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(GROQ_URL, request, Map.class);

        Map responseBody = response.getBody();
        List choices = (List) responseBody.get("choices");
        Map firstChoice = (Map) choices.get(0);
        Map message = (Map) firstChoice.get("message");

        return (String) message.get("content");
    }

}
