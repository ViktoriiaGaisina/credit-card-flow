package com.example.workflow.bpm.delegate;

import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("hello")
@RequiredArgsConstructor
public class HelloDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String name = (String) execution.getVariable("name");
        if(!name.equals("Vasya")) {
            throw new RuntimeException("no Vasya");
        }

    }
}
