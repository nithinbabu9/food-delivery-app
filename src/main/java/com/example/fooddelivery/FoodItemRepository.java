package com.example.fooddelivery;


import com.example.fooddelivery.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
    // You can add custom queries here if needed
}
