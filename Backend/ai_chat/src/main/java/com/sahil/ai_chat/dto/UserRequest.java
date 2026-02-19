package com.sahil.ai_chat.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class UserRequest {
    @NotBlank
    private String username;

    @Email @NotBlank
    private String email;

    @NotBlank
    private String password;

}