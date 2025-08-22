package com.example.productlayoutmanagement_client.repository;

import com.example.productlayoutmanagement_client.dto.ProductConsumptionDto;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ProductConsumptionRepository {
    private static final ProductConsumptionRepository INSTANCE = new ProductConsumptionRepository();

    public static ProductConsumptionRepository getInstance() { return INSTANCE; }

    public List<ProductConsumptionDto> getProductsConsumption(LocalDate startDate, LocalDate endDate) throws Exception {
        return ApiClient.getProductsConsumption(startDate, endDate);
    }
}
