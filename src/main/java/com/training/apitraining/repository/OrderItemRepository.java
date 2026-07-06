package com.training.apitraining.repository;

import com.training.apitraining.entity.CustomerOrder;
import com.training.apitraining.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByOrder(CustomerOrder order);
}
