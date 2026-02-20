package com.example.demo.service;

import java.util.DoubleSummaryStatistics;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.repository.OrderRepository;
import com.example.demo.entity.Order;

@Service
public class OrderService {
    
    private final OrderRepository orderRepository;

    // Constructor Injection (Spring IoC)
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getHighValuePaidOrders(Double minAmount) {
        return orderRepository.findHighValueOrders("PAID", minAmount);
    }
    // Java Stream Example
    public DoubleSummaryStatistics calculateRevenueStats() {
        List<Order> orders = orderRepository.findAll();

        return orders.stream()
                .filter(o -> "PAID".equals(o.getStatus()))
                .mapToDouble(Order::getAmount)
                .summaryStatistics();
    }
}
