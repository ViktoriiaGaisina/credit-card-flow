package com.example.workflow.controller;

import com.example.workflow.dto.CreditApplicationDto;
import com.example.workflow.service.CreditApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CreditApplicationController {
    private final CreditApplicationService creditApplicationService;
    @PostMapping("start-process")
    public ResponseEntity<Void> startProcess(@RequestBody CreditApplicationDto creditApplicationDto) {
        creditApplicationService.startProcess(creditApplicationDto);
       return ResponseEntity.status(HttpStatus.CREATED).build() ;
    }
}
