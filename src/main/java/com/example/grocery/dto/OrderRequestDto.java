package com.example.grocery.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class OrderRequestDto {
    private Long customerId;
    private List<Long> itemIds;
    private LocalDate orderDate;
}