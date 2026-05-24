package com.ex01.model.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class InventorySummaryDTO {
    private Integer totalQuantity;
    private Double totalValue;

    public InventorySummaryDTO(Integer totalQuantity,
                               Double totalValue) {
        this.totalQuantity = totalQuantity;
        this.totalValue = totalValue;
    }
}
