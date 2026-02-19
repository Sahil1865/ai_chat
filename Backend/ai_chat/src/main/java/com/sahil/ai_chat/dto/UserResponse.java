package com.sahil.ai_chat.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class UserResponse {
    private Long id;
    private String username;
    private String email;
}
