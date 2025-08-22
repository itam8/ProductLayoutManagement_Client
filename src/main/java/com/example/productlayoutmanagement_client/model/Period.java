package com.example.productlayoutmanagement_client.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Period {
    LocalDate startDate;
    LocalDate endDate;
}
