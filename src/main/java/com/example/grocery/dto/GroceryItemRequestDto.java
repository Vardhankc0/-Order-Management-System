package com.example.grocery.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class GroceryItemRequestDto {

    @NotBlank
    private String name;

    @NotBlank
    private String category;

    @Positive
    private Double price;

    @Min(0)
    private Integer quantity;
}