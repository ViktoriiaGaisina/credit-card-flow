package com.example.workflow.mapper;

import com.example.workflow.dto.primer.OrderDto;
import com.example.workflow.dto.primer.OrderItemDto;
import com.example.workflow.dto.primer.OrderSummaryDto;
import com.example.workflow.dto.primer.OrderSummaryItemDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Mapper(componentModel = "spring",
        nullValueCheckStrategy = org.mapstruct.NullValueCheckStrategy.ALWAYS)
public abstract class OrderSummaryMapper {
    @Mapping(target = "orderId", source = "id")
    @Mapping(target = "formattedDate", source = "createdAt", qualifiedByName = "formatDate")
    @Mapping(target = "customerName", source = "customer.fullName")
    @Mapping(target = "customerEmail", source = "customer.emailAddress")
    @Mapping(target = "totalItems", source = "items", qualifiedByName = "toTotalQuantity")
    @Mapping(target = "totalAmount", source = "items", qualifiedByName = "toTotal")
    @Mapping(target = "itemSummaries.name", source = "items")
    public abstract OrderSummaryDto toOrderSummaryDto(OrderDto orderDto);


    @Mapping(target = "name", source = "productName")
    @Mapping(target = "quantity", source = "quantity")
    @Mapping(target = "totalPrice", source = "orderItemDto", qualifiedByName = "toTotalPrice")
    public abstract OrderSummaryItemDto toOrderDto(OrderItemDto orderItemDto);

    @Named("toTotalPrice")
    protected BigDecimal itemToTotalPrice(OrderItemDto item) {
        if (item == null || item.getPricePerUnit() == null || item.getQuantity() == null) return null;
        return item.getPricePerUnit().multiply(BigDecimal.valueOf(item.getQuantity()));
    }


    @Named("formatDate")
    protected String formatDate(LocalDateTime createdAt) {
        if (createdAt == null) return null;
        return createdAt.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
    }


    @Named("toTotalQuantity")
    protected Integer toTotalQuantity(List<OrderItemDto> items) {
        if (items == null) return 0;
        return items.stream()
                .filter(i -> i != null && i.getQuantity() != null)
                .mapToInt(OrderItemDto::getQuantity)
                .sum();
    }

    @Named("toTotal")
    protected BigDecimal toTotal(List<OrderItemDto> items) {
        if (items == null) return null;
        return items.stream()
                .filter(i -> i != null && i.getQuantity() != null && i.getPricePerUnit() != null)
                .map(i -> i.getPricePerUnit().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
