package com.sahil.ai_chat.service;

import com.sahil.ai_chat.dto.MessageRequest;
import com.sahil.ai_chat.dto.MessageResponse;
import com.sahil.ai_chat.mapper.EntityMapper;
import com.sahil.ai_chat.model.Conversation;
import com.sahil.ai_chat.model.Message;
import com.sahil.ai_chat.model.User;
import com.sahil.ai_chat.repository.ConversationRepository;
import com.sahil.ai_chat.repository.MessageRepository;
import com.sahil.ai_chat.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;
    private final UserRepository userRepository;
    private final GeminiService geminiService;

    // ✅ THIS CONSTRUCTOR IS THE FIX
    public MessageService(
            MessageRepository messageRepository,
            ConversationRepository conversationRepository,
            UserRepository userRepository,
            GeminiService geminiService
    ) {
        this.messageRepository = messageRepository;
        this.conversationRepository = conversationRepository;
        this.userRepository = userRepository;
        this.geminiService = geminiService;
    }

    /* ===================== SEND MESSAGE ===================== */

    public MessageResponse sendMessage(MessageRequest request) {

        Conversation conversation = conversationRepository
                .findById(request.getConversationId())
                .orElseThrow(() -> new RuntimeException("Conversation not found"));

        User sender = null;
        if (request.getSenderId() != null) {
            sender = userRepository.findById(request.getSenderId())
                    .orElseThrow(() -> new RuntimeException("Sender not found"));
        }

        Message message = EntityMapper.toMessage(
                request,
                conversation,
                sender
        );

        Message saved = messageRepository.save(message);

        return EntityMapper.toMessageResponse(saved);
    }

    /* ===================== GET MESSAGES ===================== */

    public List<MessageResponse> getMessagesByConversation(Long conversationId) {

        Conversation conversation = conversationRepository
                .findById(conversationId)
                .orElseThrow(() -> new RuntimeException("Conversation not found"));

        List<Message> messages =
                messageRepository.findByConversationOrderByCreatedAtAsc(conversation);

        return EntityMapper.toMessageResponseList(messages);
    }

    public MessageResponse sendMessageWithAI(MessageRequest request) {

        // 1. Save user message
        MessageResponse userMessage = sendMessage(request);

        // 2. Fetch last messages (for context)
        Conversation conversation = conversationRepository
                .findById(request.getConversationId())
                .orElseThrow(() -> new RuntimeException("Conversation not found"));

        List<Message> recentMessages =
                messageRepository.findByConversationOrderByCreatedAtAsc(conversation);

        StringBuilder promptBuilder = new StringBuilder();

        List<Message> messages =
                messageRepository.findByConversationOrderByCreatedAtAsc(conversation);

        messages.stream()
                .skip(Math.max(0, messages.size() - 10)) // last 10 messages
                .forEach(msg -> {
                    if (msg.getSender() == null) {
                        promptBuilder.append("AI: ");
                    } else {
                        promptBuilder.append("User: ");
                    }
                    promptBuilder.append(msg.getContent()).append("\n");
                });

        promptBuilder.append("AI:");

        // 3. Call Gemini
        String aiReply = geminiService.generateReply(promptBuilder.toString());

        // 4. Save AI message
        MessageRequest aiRequest = new MessageRequest();
        aiRequest.setConversationId(request.getConversationId());
        aiRequest.setSenderId(null); // AI message
        aiRequest.setContent(aiReply);

        // 6. Save AI message
        MessageResponse aiMessage = sendMessage(aiRequest);

        // 7. RETURN BOTH
        return sendMessage(aiRequest);
    }

}