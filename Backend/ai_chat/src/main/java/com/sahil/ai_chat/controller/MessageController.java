package com.sahil.ai_chat.controller;


import com.sahil.ai_chat.dto.MessageRequest;
import com.sahil.ai_chat.dto.MessageResponse;
import com.sahil.ai_chat.model.Message;
import com.sahil.ai_chat.service.MessageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    @Autowired
    private MessageService messageService;

    /* ===================== SEND ===================== */

    @PostMapping
    public ResponseEntity<MessageResponse> sendMessage(
            @Valid @RequestBody MessageRequest request
    ) {
        MessageResponse response = messageService.sendMessage(request);
        return ResponseEntity.ok(response);
    }

    /* ===================== GET BY CONVERSATION ===================== */

    @GetMapping("/conversation/{conversationId}")
    public ResponseEntity<List<MessageResponse>> getMessages(
            @PathVariable Long conversationId
    ) {
        List<MessageResponse> responses =
                messageService.getMessagesByConversation(conversationId);
        return ResponseEntity.ok(responses);
    }
}
