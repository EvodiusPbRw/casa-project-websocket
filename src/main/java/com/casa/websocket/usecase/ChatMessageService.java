package com.casa.websocket.usecase;

import com.casa.websocket.domain.ChatMessageEntity;
import com.casa.websocket.helper.KeywordHelper;
import com.casa.websocket.presentation.websocket.dto.ChatMessage;
import com.casa.websocket.repository.ChatMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ChatMessageService {
    private final ChatMessageRepository chatMessageRepository;

    public ChatMessage sendMessage(ChatMessage chatMessage){
        chatMessage.setContent(KeywordHelper.censorText(chatMessage.getContent()));
        chatMessageRepository.save(
                new ChatMessageEntity(
                        UUID.randomUUID(),
                        chatMessage.getSender(),
                        chatMessage.getContent(),
                        chatMessage.getType(),
                        Instant.now()
                )
        );

        return chatMessage;
    }

    public void addUser(ChatMessage chatMessage){
        chatMessageRepository.save(
                new ChatMessageEntity(
                        UUID.randomUUID(),
                        chatMessage.getSender(),
                        chatMessage.getContent(),
                        chatMessage.getType(),
                        Instant.now()
                )
        );
    }
}
