package com.training.apitraining.service;

import com.training.apitraining.entity.Customer;
import org.springframework.data.domain.Page;

public interface CustomerService {
    Page<Customer> getCustomers(int page, int size);
    Customer getById(Long id);
}
