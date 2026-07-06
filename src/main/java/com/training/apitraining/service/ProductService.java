package com.training.apitraining.service;

import com.training.apitraining.dto.request.CreateProductRequest;
import com.training.apitraining.dto.request.UpdateProductRequest;
import com.training.apitraining.entity.Product;
import org.springframework.data.domain.Page;

public interface ProductService {
    Page<Product> getProducts(String keyword, Double minPrice, Double maxPrice,
                              int page, int size, String sortBy, String direction);
    Product getById(Long id);
    Product create(CreateProductRequest request);
    Product update(Long id, UpdateProductRequest request);
    void delete(Long id);
}
