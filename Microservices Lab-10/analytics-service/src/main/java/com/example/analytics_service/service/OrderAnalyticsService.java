package com.example.analytics_service.service;

import com.example.analytics_service.entity.Order;
import com.example.analytics_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderAnalyticsService {

    private final OrderRepository orderRepository;

    public OrderAnalyticsService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getCustomerOrders(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public long countCustomerOrders(Long customerId) {
        return orderRepository.countByCustomerId(customerId);
    }
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}