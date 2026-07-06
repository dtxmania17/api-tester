package com.training.apitraining.service;

import com.training.apitraining.entity.CustomerOrder;
import com.training.apitraining.entity.OrderItem;
import com.training.apitraining.exception.ResourceNotFoundException;
import com.training.apitraining.repository.CustomerOrderRepository;
import com.training.apitraining.repository.OrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderItemServiceImpl implements OrderItemService {

    private final OrderItemRepository orderItemRepository;
    private final CustomerOrderRepository orderRepository;

    @Override
    public List<OrderItem> getByOrderId(Long orderId) {
        CustomerOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        return orderItemRepository.findByOrder(order);
    }

    @Override
    public OrderItem getById(Long id) {
        return orderItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order item not found"));
    }
}
