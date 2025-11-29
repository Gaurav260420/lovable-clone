package com.gaurav.projects.lovableclone.entity;

import com.gaurav.projects.lovableclone.enums.MessageRole;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.aspectj.bridge.Message;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatMessage {
    long id;
    ChatSession chatSession;
    String content;
    String toolCalls;
    Integer tokensUsed;
    MessageRole role;
}
