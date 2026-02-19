package com.sahil.ai_chat.controller;

import com.sahil.ai_chat.dto.ConversationRequest;
import com.sahil.ai_chat.dto.ConversationResponse;
import com.sahil.ai_chat.service.ConversationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conversations")
public class ConversationController {

    @Autowired
    private final ConversationService conversationService;

    public ConversationController(ConversationService conversationService) {
        this.conversationService = conversationService;
    }

    /* ===================== CREATE ===================== */

    @PostMapping
    public ResponseEntity<ConversationResponse> createConversation(
            @Valid @RequestBody ConversationRequest request
    ) {
        ConversationResponse response =
                conversationService.createConversation(request);
        return ResponseEntity.ok(response);
    }

    /* ===================== GET BY USER ===================== */

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ConversationResponse>> getUserConversations(
            @PathVariable Long userId
    ) {
        List<ConversationResponse> responses =
                conversationService.getUserConversations(userId);
        return ResponseEntity.ok(responses);
    }
}