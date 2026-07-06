package com.training.apitraining.service;

import com.training.apitraining.entity.CustomerOrder;
import org.springframework.data.domain.Page;

public interface OrderService {
    Page<CustomerOrder> getOrders(int page, int size);
    CustomerOrder getById(Long id);
}
