package com.chatapp.realtimechat.controller;

import com.chatapp.realtimechat.dto.ChatMessageDTO;
import com.chatapp.realtimechat.dto.TypingDTO;
import com.chatapp.realtimechat.model.ChatMessage;
import com.chatapp.realtimechat.model.MessageType;
import com.chatapp.realtimechat.service.ChatService;
import com.chatapp.realtimechat.service.PresenceService;
import org.springframework.messaging.handler.annotation.*;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketChatController {
    private final SimpMessagingTemplate template;
    private final ChatService chatService;
    private final PresenceService presenceService;

    public WebSocketChatController(SimpMessagingTemplate template, ChatService chatService, PresenceService presenceService){
        this.template = template; this.chatService = chatService; this.presenceService = presenceService;
    }

    @MessageMapping("/chat.send")
    public void sendMessage(@Payload ChatMessageDTO dto, SimpMessageHeaderAccessor headerAccessor){
        if(headerAccessor!=null && headerAccessor.getSessionAttributes()!=null){
            headerAccessor.getSessionAttributes().putIfAbsent("username", dto.getSender());
            presenceService.add(dto.getSender());
            template.convertAndSend("/topic/users", presenceService.getOnline());
        }

        ChatMessage m = new ChatMessage();
        m.setType(dto.getType() == null ? MessageType.CHAT : dto.getType());
        m.setSender(dto.getSender());
        m.setRecipient(dto.getRecipient());
        m.setRoom(dto.getRoom());
        m.setContent(dto.getContent());
        m.setFilePath(dto.getFilePath());
        chatService.save(m);

        if(m.getRecipient()!=null && !m.getRecipient().isBlank()){
            // private
            template.convertAndSendToUser(m.getRecipient(), "/queue/private", dto);
            template.convertAndSendToUser(m.getSender(), "/queue/private", dto);
        } else if(m.getRoom()!=null && !m.getRoom().isBlank()){
            template.convertAndSend("/topic/room."+m.getRoom(), dto);
        } else {
            template.convertAndSend("/topic/public", dto);
        }
    }

    @MessageMapping("/chat.typing")
    public void typing(@Payload TypingDTO dto){
        if(dto.getRecipient()!=null && !dto.getRecipient().isBlank()){
            template.convertAndSendToUser(dto.getRecipient(), "/queue/typing", dto);
        } else if(dto.getRoom()!=null && !dto.getRoom().isBlank()){
            template.convertAndSend("/topic/typing."+dto.getRoom(), dto);
        } else {
            template.convertAndSend("/topic/typing", dto);
        }
    }
    @MessageMapping("/chat.delivered")
    public void delivered(@Payload ChatMessageDTO dto) {
        chatService.markDelivered(dto.getId());
    }

    @MessageMapping("/chat.read")
    public void read(@Payload ChatMessageDTO dto) {
        chatService.markSeen(dto.getId());
        template.convertAndSendToUser(dto.getSender(), "/queue/read", dto);
    }

}
