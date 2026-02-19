package com.sahil.ai_chat.repository;

import com.sahil.ai_chat.model.Conversation;
import com.sahil.ai_chat.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message,Long> {
    List<Message> findByConversationOrderByCreatedAtAsc(Conversation conversation);

    List<Message> findByConversationOrderByCreatedAtDesc(Conversation conversation);
}
