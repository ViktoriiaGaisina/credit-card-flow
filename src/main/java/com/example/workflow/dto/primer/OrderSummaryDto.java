package com.example.workflow.dto.primer;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderSummaryDto {
    private String orderId;
    private String orderNumber;
    private String formattedDate;
    private String customerName;
    private String customerEmail;
    private Integer totalItems;
    private BigDecimal totalAmount;
    private List<OrderSummaryItemDto> itemSummaries;
}
