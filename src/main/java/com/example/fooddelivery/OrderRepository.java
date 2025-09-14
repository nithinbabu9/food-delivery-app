package com.example.fooddelivery;


import com.example.fooddelivery.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // Add methods to find orders by user if needed
}
