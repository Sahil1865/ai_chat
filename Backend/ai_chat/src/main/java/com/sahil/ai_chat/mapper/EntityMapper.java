package com.sahil.ai_chat.mapper;

import com.sahil.ai_chat.dto.*;
import com.sahil.ai_chat.model.*;
import com.sahil.ai_chat.model.User;

import java.util.List;
import java.util.stream.Collectors;

public class EntityMapper {

    /* ===================== USER ===================== */

    public static User toUser(UserRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // encode outside
        return user;
    }

    public static UserResponse toUserResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        return response;
    }

    /* ===================== CONVERSATION ===================== */

    public static Conversation toConversation(ConversationRequest request, User user) {
        Conversation conversation = new Conversation();
        conversation.setTitle(request.getTitle());
        conversation.setUser(user);
        return conversation;
    }

    public static ConversationResponse toConversationResponse(Conversation conversation) {
        ConversationResponse response = new ConversationResponse();
        response.setId(conversation.getId());
        response.setTitle(conversation.getTitle());
        response.setUserId(conversation.getUser().getId());
        response.setCreatedAt(conversation.getCreatedAt());
        return response;
    }

    /* ===================== MESSAGE ===================== */

    public static Message toMessage(
            MessageRequest request,
            Conversation conversation,
            User sender
    ) {
        Message message = new Message();
        message.setConversation(conversation);
        message.setSender(sender); // can be null for AI
        message.setContent(request.getContent());
        return message;
    }

    public static MessageResponse toMessageResponse(Message message) {
        MessageResponse response = new MessageResponse();
        response.setId(message.getId());
        response.setConversationId(message.getConversation().getId());
        response.setSenderId(
                message.getSender() != null ? message.getSender().getId() : null
        );
        response.setContent(message.getContent());
        response.setCreatedAt(message.getCreatedAt());
        return response;
    }

    /* ===================== LIST MAPPERS ===================== */

    public static List<MessageResponse> toMessageResponseList(List<Message> messages) {
        return messages.stream()
                .map(EntityMapper::toMessageResponse)
                .collect(Collectors.toList());
    }

    public static List<ConversationResponse> toConversationResponseList(List<Conversation> conversations) {
        return conversations.stream()
                .map(EntityMapper::toConversationResponse)
                .collect(Collectors.toList());
    }
}
