package com.chatapp.realtimechat.websocket;

import com.chatapp.realtimechat.service.PresenceService;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.*;

@Component
public class WebSocketEventListener {
    private final PresenceService presence;
    private final SimpMessagingTemplate template;
    public WebSocketEventListener(PresenceService presence, SimpMessagingTemplate template){
        this.presence = presence; this.template = template;
    }

    @EventListener
    public void handleConnect(SessionConnectedEvent event){
        // nothing — username set on first message
    }

    @EventListener
    public void handleDisconnect(SessionDisconnectEvent event){
        // We cannot reliably get username from headers here unless stored in session attributes
        // If you store username in attributes set in controller, you can remove it here.
        template.convertAndSend("/topic/users", presence.getOnline());
    }
}
