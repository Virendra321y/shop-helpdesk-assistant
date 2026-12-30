package com.virendra.ai.rag.dto;

import lombok.Data;

@Data
public class RagResponse {

    private String answer;

public String getAnswer() {
return answer;
}

public void setAnswer(String answer) {
this.answer = answer;
}

    public RagResponse(String answer) {
        this.answer = answer;
    }
    
    
}
