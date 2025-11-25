package com.chatapp.realtimechat.service;

import com.chatapp.realtimechat.model.ChatMessage;
import com.chatapp.realtimechat.repository.ChatMessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    private final ChatMessageRepository repo;

    public ChatService(ChatMessageRepository repo) {
        this.repo = repo;
    }

    public ChatMessage save(ChatMessage m) {
        return repo.save(m);
    }

    public List<ChatMessage> getRoomHistory(String room) {
        return repo.findByRoomOrderByTimestampAsc(room);
    }

    public List<ChatMessage> getGlobalHistory() {
        return repo.findByRoomIsNullAndRecipientIsNullOrderByTimestampAsc();
    }

    public void markDelivered(Long id) {
        repo.findById(id).ifPresent(msg -> {
            msg.setDelivered(true);
            repo.save(msg);
        });
    }

    public void markSeen(Long id) {
        repo.findById(id).ifPresent(msg -> {
            msg.setSeen(true);
            repo.save(msg);
        });
    }
}
