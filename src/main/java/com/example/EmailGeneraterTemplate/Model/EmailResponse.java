package com.example.EmailGeneraterTemplate.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class EmailResponse {
    private String email;
    private long aiResponseTimeMs;
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public long getAiResponseTimeMs() {
        return aiResponseTimeMs;
    }
    public void setAiResponseTimeMs(long aiResponseTimeMs) {
        this.aiResponseTimeMs = aiResponseTimeMs;
    }
}
