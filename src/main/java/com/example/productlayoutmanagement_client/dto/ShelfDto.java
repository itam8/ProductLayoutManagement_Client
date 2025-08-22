package com.example.productlayoutmanagement_client.dto;

import com.example.productlayoutmanagement_client.model.Type;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShelfDto {
    private Long id;
    private Double x;
    private Double y;
    private Double length;
    private Double width;
    private Type type;
    private String productName;
}
