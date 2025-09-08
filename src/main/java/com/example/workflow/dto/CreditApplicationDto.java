package com.example.workflow.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreditApplicationDto {
    private UUID id;
    private ChannelDto channel;
    private PersonDto person;
    private LocalDateTime dateTime;
    private BigDecimal creditLimit;
}
