package com.example.demo.controller;

import java.util.DoubleSummaryStatistics;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
    
    private final OrderService orderService;

    // IoC Injection
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/high-value")
    public List<Order> getHighValue(@RequestParam Double minAmount) {
        return orderService.getHighValuePaidOrders(minAmount);
    }

    @GetMapping("/revenue-stats")
    public DoubleSummaryStatistics getStats() {
        return orderService.calculateRevenueStats();
    }
}
