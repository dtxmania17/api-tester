package com.training.apitraining.controller;

import com.training.apitraining.dto.request.CreateProductRequest;
import com.training.apitraining.dto.request.UpdateProductRequest;
import com.training.apitraining.entity.Product;
import com.training.apitraining.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
 private final ProductService service;
 @GetMapping
 public Page<Product> getProducts(@RequestParam(required=false) String keyword,@RequestParam(required=false) Double minPrice,@RequestParam(required=false) Double maxPrice,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size,@RequestParam(defaultValue="id") String sortBy,@RequestParam(defaultValue="asc") String direction){
  return service.getProducts(keyword,minPrice,maxPrice,page,size,sortBy,direction);
 }
 @GetMapping("/{id}")
 public Product getById(@PathVariable Long id){ return service.getById(id);} 
 @PostMapping
 @ResponseStatus(HttpStatus.CREATED)
 public Product create(@Valid @RequestBody CreateProductRequest request){ return service.create(request);} 
 @PutMapping("/{id}")
 public Product update(@PathVariable Long id,@Valid @RequestBody UpdateProductRequest request){ return service.update(id,request);} 
 @DeleteMapping("/{id}")
 @ResponseStatus(HttpStatus.NO_CONTENT)
 public void delete(@PathVariable Long id){ service.delete(id);} 
}
