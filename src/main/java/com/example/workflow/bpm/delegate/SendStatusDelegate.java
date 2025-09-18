package com.example.workflow.bpm.delegate;

import com.example.workflow.dto.statusDto.StatusStageDto;
import com.example.workflow.kafka.StatusStageProducer;
import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("sendStatus")
@RequiredArgsConstructor
public class SendStatusDelegate implements JavaDelegate {
    private final StatusStageProducer statusStageProducer;

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String status = (String) execution.getVariableLocal("status");
        String stage = (String) execution.getVariableLocal("stage");

        StatusStageDto statusStageDto = StatusStageDto.builder()
                .id(execution.getProcessBusinessKey())
                .status(status)
                .stage(stage)
                .build();
        statusStageProducer.send(statusStageDto);
    }
}
