package com.example.workflow.enumeration;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BpmProcess {
    CREDIT_PROCESS("credit-card-flow-process");
    private final String id;
}
