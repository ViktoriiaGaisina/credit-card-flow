package com.example.workflow.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExecutionHelperService {
    private final ObjectMapper objectMapper;

    public <T> T fetchObjectFromJson(String json, String applicationId, Class<T> responseType) {
        try {
            return objectMapper.readValue(json, responseType);
        } catch (JsonProcessingException e) {
            log.error("Ошибка при парсинге объекта в {}, applicationId: {}", responseType.getSimpleName(), applicationId);
            throw new RuntimeException(e);
        }
    }
}
