package com.chatapp.realtimechat.dto;

public class TypingDTO {
    private String sender;
    private String recipient;
    private String room;
    private boolean typing;

    public String getSender(){return sender;} public void setSender(String s){this.sender=s;}
    public String getRecipient(){return recipient;} public void setRecipient(String r){this.recipient=r;}
    public String getRoom(){return room;} public void setRoom(String r){this.room=r;}
    public boolean isTyping(){return typing;} public void setTyping(boolean t){this.typing=t;}
}
