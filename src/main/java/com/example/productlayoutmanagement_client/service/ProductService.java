package com.example.productlayoutmanagement_client.service;

import com.example.productlayoutmanagement_client.dto.ProductDto;
import com.example.productlayoutmanagement_client.repository.ProductRepository;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ProductService {
    private static final ProductService INSTANCE = new ProductService();
    private final ProductRepository productRepository = ProductRepository.getInstance();

    public static ProductService getInstance() { return INSTANCE; }

    public List<ProductDto> getProducts() throws Exception {
        return productRepository.getSProducts();
    }

    public void updateProducts(List<ProductDto> products) throws Exception {
        productRepository.updateProducts(products);
    }
}
