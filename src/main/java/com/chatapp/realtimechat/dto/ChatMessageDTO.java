package com.chatapp.realtimechat.dto;

import com.chatapp.realtimechat.model.MessageType;

public class ChatMessageDTO {

    private Long id;                // message id from DB
    private MessageType type;       // CHAT / FILE etc.
    private String sender;          // who sent it
    private String recipient;       // null for public
    private String room;            // public room slug
    private String content;         // text
    private String filePath;        // file link if any

    private boolean delivered;      // ✓✓ gray
    private boolean seen;           // ✓✓ blue

    // ===== GETTERS / SETTERS =====

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public MessageType getType() { return type; }
    public void setType(MessageType type) { this.type = type; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public boolean isDelivered() { return delivered; }
    public void setDelivered(boolean delivered) { this.delivered = delivered; }

    public boolean isSeen() { return seen; }
    public void setSeen(boolean seen) { this.seen = seen; }
}
