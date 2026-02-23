package com.assignment.question3_restaurant_api.repository.restaurant;

import com.assignment.question3_restaurant_api.model.restaurant.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    List<MenuItem> findByCategoryIgnoreCase(String category);
    List<MenuItem> findByAvailable(boolean available);
    List<MenuItem> findByNameContainingIgnoreCase(String name);
}