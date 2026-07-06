package com.training.apitraining.dto.response;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private String orderNo;
    private LocalDateTime orderDate;
    private Double totalAmount;
    private CustomerResponse customer;
    private List<OrderItemResponse> items;
}
