package com.example.productlayoutmanagement_client.service;

import com.example.productlayoutmanagement_client.dto.ProductConsumptionDto;
import com.example.productlayoutmanagement_client.repository.ProductConsumptionRepository;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ProductConsumptionService {
    private static final ProductConsumptionService INSTANCE = new ProductConsumptionService();
    private final ProductConsumptionRepository productConsumptionRepository = ProductConsumptionRepository.getInstance();

    public static ProductConsumptionService getInstance() { return INSTANCE; }

    public List<ProductConsumptionDto> getProductsConsumption(LocalDate startDate, LocalDate endDate) throws Exception {
        return productConsumptionRepository.getProductsConsumption(startDate, endDate);
    }
}
