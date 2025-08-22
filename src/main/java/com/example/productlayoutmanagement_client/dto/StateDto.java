package com.example.productlayoutmanagement_client.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StateDto {
    private Double x;
    private Double y;
    private boolean containerMoving;
}
