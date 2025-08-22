package com.example.productlayoutmanagement_client.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Store {
    private Long id;
    private String name;
    private List<SchemeNode> pathScheme;
    private List<ParkingLot> parkingLots;
    private Integer checkingFrequency;
}
