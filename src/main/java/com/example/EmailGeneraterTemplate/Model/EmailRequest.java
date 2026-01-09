package com.example.EmailGeneraterTemplate.Model;

import lombok.Data;
import lombok.Getter;

@Data
@Getter
public class EmailRequest {
    private String purpose;
    private String recipientName;
    private String tone;
    public String getPurpose() {
        return purpose;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public String getTone() {
        return tone;
    }
}
