package com.chatapp.realtimechat.repository;

import com.chatapp.realtimechat.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    List<ChatMessage> findByRoomOrderByTimestampAsc(String room);
    List<ChatMessage> findByRecipientAndSenderOrderByTimestampAsc(String recipient,String sender);
    List<ChatMessage> findByRecipientOrderByTimestampAsc(String recipient);
    List<ChatMessage> findByRoomIsNullAndRecipientIsNullOrderByTimestampAsc();
}
