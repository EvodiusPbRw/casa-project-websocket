package com.casa.websocket.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.UUID;

@Data
@AllArgsConstructor
@Document(collection = "messages")
@Builder
public class ChatMessageEntity {

    @Id
    private UUID id;

    private String sender;
    private String content;
    private MessageType type;
    private Instant timestamp;

}
