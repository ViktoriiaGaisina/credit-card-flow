package com.example.workflow.bpm.delegate;

import com.example.workflow.dto.CreditApplicationDto;
import com.example.workflow.dto.register.RegisterRequestDto;
import com.example.workflow.feign.RegisterFeign;
import com.example.workflow.service.ExecutionHelperService;
import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.delegate.BpmnError;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import static com.example.workflow.constant.ProcessVariables.CREDIT_APPLICATION;

@Component("register")
@RequiredArgsConstructor
public class RegisterDelegate implements JavaDelegate {
    private final ExecutionHelperService executionHelperService;
    private final RegisterFeign registerFeign;

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        CreditApplicationDto creditApplicationDto = executionHelperService.fetchObjectFromJson(
                (String) execution.getVariable(CREDIT_APPLICATION),
                execution.getProcessBusinessKey(),
                CreditApplicationDto.class
        );
        RegisterRequestDto registerRequestDto= new RegisterRequestDto();
        //TODO мапер из CreditApplicationDto в RegisterRequestDto(id достать из CreditApplicationDto)
        try {
            registerFeign.register(registerRequestDto);
        } catch (Exception e) {
            throw new BpmnError("RegisterError");
        }

    }
}
