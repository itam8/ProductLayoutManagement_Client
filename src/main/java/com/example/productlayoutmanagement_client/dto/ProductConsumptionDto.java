package com.example.productlayoutmanagement_client.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductConsumptionDto {
    private String productName;
    private Long quantity;
}
