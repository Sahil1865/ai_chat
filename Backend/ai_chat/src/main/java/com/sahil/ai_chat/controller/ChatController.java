package com.sahil.ai_chat.controller;


import com.sahil.ai_chat.dto.MessageRequest;
import com.sahil.ai_chat.dto.MessageResponse;
import com.sahil.ai_chat.service.MessageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private MessageService messageService;

    @PostMapping("/send")
    public ResponseEntity<MessageResponse> chat(
            @Valid @RequestBody MessageRequest request
    ) {
        MessageResponse responses =
                messageService.sendMessageWithAI(request);
        return ResponseEntity.ok(responses);
    }
}
