package com.sahil.ai_chat.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ConversationResponse {
    private Long id;
    private String title;
    private Long userId;
    private LocalDateTime createdAt;
}
