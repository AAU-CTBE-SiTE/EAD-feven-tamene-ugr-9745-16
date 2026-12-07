package com.example.analytics_service.controller;

import com.example.analytics_service.entity.Order;
import com.example.analytics_service.service.OrderAnalyticsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final OrderAnalyticsService analyticsService;

    public AnalyticsController(OrderAnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/health")
    public String health() {
        return "Analytics Service is working!";
    }

    // Get all orders
    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return analyticsService.getAllOrders();
    }

    // Get orders belonging to a specific customer
    @GetMapping("/customers/{customerId}/orders")
    public List<Order> getCustomerOrders(@PathVariable Long customerId) {
        return analyticsService.getCustomerOrders(customerId);
    }

    // Count orders belonging to a specific customer
    @GetMapping("/customers/{customerId}/orders/count")
    public long countCustomerOrders(@PathVariable Long customerId) {
        return analyticsService.countCustomerOrders(customerId);
    }
}