package com.secj3303.model.student;

import java.time.LocalDateTime;

public class ChatMessage {
    private String content;
    private String sender; // "User" or "Bot"
    private LocalDateTime timestamp;

    public ChatMessage(String content, String sender) {
        this.content = content;
        this.sender = sender;
        this.timestamp = LocalDateTime.now();
    }

    public String getContent() { return content; }
    public String getSender() { return sender; }
    public LocalDateTime getTimestamp() { return timestamp; }
}