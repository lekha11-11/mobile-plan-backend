package com.example.mobileplan.repository;

import com.example.mobileplan.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
