package com.example.productlayoutmanagement_client.dto;

import com.example.productlayoutmanagement_client.model.ParkingLot;
import com.example.productlayoutmanagement_client.model.SchemeNode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StorePutDto {
    private List<SchemeNode> pathScheme;
    private List<ParkingLot> parkingLots;
    private Integer checkingFrequency;
}
