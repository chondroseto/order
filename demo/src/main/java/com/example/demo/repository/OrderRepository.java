package com.example.demo.repository;

import java.lang.annotation.Native;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.List;
import com.example.demo.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{
    // Native Query (Intermediate Level)
    @Query(value = """
        SELECT * FROM orders 
        WHERE status = :status 
        AND amount > :minAmount
        """, nativeQuery = true)
    List<Order> findHighValueOrders(
            @Param("status") String status,
            @Param("minAmount") Double minAmount);
}
