package com.training.apitraining.repository;

import com.training.apitraining.entity.Customer;
import com.training.apitraining.entity.CustomerOrder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {
    Optional<CustomerOrder> findByOrderNo(String orderNo);
    Page<CustomerOrder> findByCustomer(Customer customer, Pageable pageable);
}
