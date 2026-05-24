package com.ex01.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockRequestDTO {

    @NotBlank(message = "SKU ko duoc de trong")
    private String sku;

    @Positive(message = "So luong ko duoc nho hon 0")
    private Integer quantity;
}
