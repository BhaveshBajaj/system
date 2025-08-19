package com.store.order_service.service;

import com.store.order_service.dto.OrderDto;
import com.store.order_service.dto.OrderItemDto;
import com.store.order_service.model.Order;
import com.store.order_service.model.OrderItem;
import com.store.order_service.repository.OrderRepository;
import com.store.order_service.repository.OrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    // private final InventoryClient inventoryClient; // Feign client (to be implemented)

    public List<OrderDto> getAllOrders() {
        // TODO: implement
        return List.of();
    }

    public OrderDto getOrderById(Long id) {
        // TODO: implement
        return null;
    }

    public OrderDto createOrder(OrderDto dto, String idempotencyKey) {
        // TODO: implement idempotency and inventory check
        return null;
    }

    public void deleteOrder(Long id) {
        // TODO: implement
    }

    public OrderDto updateOrderStatus(Long id, String status) {
        // TODO: implement
        return null;
    }
}
