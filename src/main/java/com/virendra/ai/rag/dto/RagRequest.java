package com.virendra.ai.rag.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RagRequest {

    @NotBlank(message = "Question cannot be empty")
    private String question;

public String getQuestion() {
return question;
}

public void setQuestion(String question) {
this.question = question;
}
    
    
}
