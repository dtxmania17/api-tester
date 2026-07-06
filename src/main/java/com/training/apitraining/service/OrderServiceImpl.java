package com.training.apitraining.service;

import com.training.apitraining.entity.CustomerOrder;
import com.training.apitraining.exception.ResourceNotFoundException;
import com.training.apitraining.repository.CustomerOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final CustomerOrderRepository repository;

    @Override
    public Page<CustomerOrder> getOrders(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }

    @Override
    public CustomerOrder getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }
}
