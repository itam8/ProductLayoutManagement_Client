package com.example.productlayoutmanagement_client.repository;

import com.example.productlayoutmanagement_client.dto.ProductDto;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ProductRepository {
    private static final ProductRepository INSTANCE = new ProductRepository();

    public static ProductRepository getInstance() { return INSTANCE; }

    public List<ProductDto> getSProducts() throws Exception {
        return ApiClient.getProducts();
    }

    public void updateProducts(List<ProductDto> products) throws Exception {
        ApiClient.updateProducts(products);
    }
}
