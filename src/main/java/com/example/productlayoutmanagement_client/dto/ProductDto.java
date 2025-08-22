package com.example.productlayoutmanagement_client.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {
    private Long id;
    private String name;
    private Integer storeQuantity;
    private Integer stockQuantity;
    private Integer containerQuantity;
    private Integer minQuantity;
    private Integer maxQuantity;
}
