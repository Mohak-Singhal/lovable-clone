package com.pojects.lovable_clone.entity;

import com.pojects.lovable_clone.enums.MessageRole;

import java.time.Instant;

public class ChatMessage {
    Long id;
    ChatSession chatSession;

    String content;
    String toolCalls;

    MessageRole role;


    Integer tokenUsed;

    Instant createdAt;

}
