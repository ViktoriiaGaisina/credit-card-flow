package com.example.workflow.bpm.listener;

import com.example.workflow.dto.CreditApplicationDto;
import com.example.workflow.service.ExecutionHelperService;
import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Component;

import static com.example.workflow.constant.ProcessVariables.CHANNEL;
import static com.example.workflow.constant.ProcessVariables.CREDIT_APPLICATION;

@Component("startProcess")
@RequiredArgsConstructor
public class StartProcessListener implements ExecutionListener {
    private final ExecutionHelperService executionHelperService;
    @Override
    public void notify(DelegateExecution execution) throws Exception {
        CreditApplicationDto creditApplicationDto = executionHelperService.fetchObjectFromJson(
                (String)execution.getVariable(CREDIT_APPLICATION),
                execution.getProcessBusinessKey(),
                CreditApplicationDto.class
        );
        execution.setVariable(CHANNEL,creditApplicationDto.getChannel().getCode());;
    }
}
