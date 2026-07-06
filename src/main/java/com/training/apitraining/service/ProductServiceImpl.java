package com.training.apitraining.service;

import com.training.apitraining.dto.request.CreateProductRequest;
import com.training.apitraining.dto.request.UpdateProductRequest;
import com.training.apitraining.entity.Product;
import com.training.apitraining.exception.ResourceNotFoundException;
import com.training.apitraining.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repository;

    @Override
    public Page<Product> getProducts(String keyword, Double minPrice, Double maxPrice,
                                     int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        return repository.search(keyword, minPrice, maxPrice, PageRequest.of(page, size, sort));
    }

    @Override
    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    @Override
    public Product create(CreateProductRequest request) { return null; }

    @Override
    public Product update(Long id, UpdateProductRequest request) { return null; }

    @Override
    public void delete(Long id) { repository.delete(getById(id)); }
}
