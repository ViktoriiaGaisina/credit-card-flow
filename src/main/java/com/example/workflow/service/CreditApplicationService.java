package com.example.workflow.service;

import com.example.workflow.dto.CreditApplicationDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.camunda.bpm.engine.RuntimeService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

import static com.example.workflow.constant.ProcessVariables.CREDIT_APPLICATION;
import static com.example.workflow.enumeration.BpmProcess.CREDIT_PROCESS;

@Service
@RequiredArgsConstructor
public class CreditApplicationService {
    private final RuntimeService runtimeService;
    private final ObjectMapper objectMapper;

    @SneakyThrows
    public void startProcess(CreditApplicationDto creditApplicationDto) {
        String json = objectMapper.writeValueAsString(creditApplicationDto);
        Map<String, Object> variables = new HashMap<>();
        variables.put(CREDIT_APPLICATION, json);
        runtimeService.startProcessInstanceByKey(CREDIT_PROCESS.getId(), String.valueOf(creditApplicationDto.getId()), variables);

    }
}
