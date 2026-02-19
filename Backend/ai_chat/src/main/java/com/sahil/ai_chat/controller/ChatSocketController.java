package com.sahil.ai_chat.controller;

import com.sahil.ai_chat.dto.MessageRequest;
import com.sahil.ai_chat.dto.MessageResponse;
import com.sahil.ai_chat.service.MessageService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class ChatSocketController {

    private final MessageService messageService;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatSocketController(
            MessageService messageService,
            SimpMessagingTemplate messagingTemplate
    ) {
        this.messageService = messageService;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat.send")
    public void send(MessageRequest request) {

        // 1. Get ONLY the AI response from the service
        MessageResponse aiResponse = messageService.sendMessageWithAI(request);

        // 2. Broadcast ONLY the AI response to the topic
        messagingTemplate.convertAndSend(
                "/topic/conversation/" + aiResponse.getConversationId(),
                aiResponse
        );
    }
}
