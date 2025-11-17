package com.casa.websocket.presentation.websocket.dto;

import com.casa.websocket.domain.MessageType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class ChatMessage {
    private MessageType type;
    private String content;
    private String sender;
}
