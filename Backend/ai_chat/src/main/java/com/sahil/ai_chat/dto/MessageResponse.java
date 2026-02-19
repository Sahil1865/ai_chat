package com.sahil.ai_chat.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MessageResponse {
    private Long id;
    private Long conversationId;
    private Long senderId; // null means AI/system
    private String content;
    private LocalDateTime createdAt;
}