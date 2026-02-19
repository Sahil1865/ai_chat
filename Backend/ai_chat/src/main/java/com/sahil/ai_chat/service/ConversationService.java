package com.sahil.ai_chat.service;

import com.sahil.ai_chat.dto.ConversationRequest;
import com.sahil.ai_chat.dto.ConversationResponse;
import com.sahil.ai_chat.mapper.EntityMapper;
import com.sahil.ai_chat.model.Conversation;
import com.sahil.ai_chat.model.User;
import com.sahil.ai_chat.repository.ConversationRepository;
import com.sahil.ai_chat.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConversationService {

    @Autowired
    private ConversationRepository conversationRepository;

    @Autowired
    private UserRepository userRepository;

    /* ===================== CREATE CONVERSATION ===================== */

    public ConversationResponse createConversation(ConversationRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Conversation conversation =
                EntityMapper.toConversation(request, user);

        Conversation saved = conversationRepository.save(conversation);

        return EntityMapper.toConversationResponse(saved);
    }

    /* ===================== GET USER CONVERSATIONS ===================== */

    public List<ConversationResponse> getUserConversations(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Conversation> conversations =
                conversationRepository.findByUser(user);

        return EntityMapper.toConversationResponseList(conversations);
    }
}