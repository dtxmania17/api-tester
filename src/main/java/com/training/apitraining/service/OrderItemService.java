package com.training.apitraining.service;

import com.training.apitraining.entity.OrderItem;
import java.util.List;

public interface OrderItemService {
    List<OrderItem> getByOrderId(Long orderId);
    OrderItem getById(Long id);
}
