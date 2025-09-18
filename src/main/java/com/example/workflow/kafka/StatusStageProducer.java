package com.example.workflow.kafka;

import com.example.workflow.dto.statusDto.StatusStageDto;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StatusStageProducer {
    private final StreamBridge streamBridge;
    private static final String BINDING_NAME = "stage-status-producer-out-0";
    public void send(StatusStageDto statusStageDto) {
        Message<StatusStageDto> message = MessageBuilder.withPayload(statusStageDto).build();
        streamBridge.send(BINDING_NAME, message);
    }
}
