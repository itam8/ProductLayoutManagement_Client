package com.example.productlayoutmanagement_client.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SchemeNode {
    private Double x;
    private Double y;
    private List<Integer> neighborIndexes;
}
