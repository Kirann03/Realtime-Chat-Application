package com.chatapp.realtimechat.repository;

import com.chatapp.realtimechat.model.ChatRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {
    Optional<ChatRoom> findBySlug(String slug);
}
