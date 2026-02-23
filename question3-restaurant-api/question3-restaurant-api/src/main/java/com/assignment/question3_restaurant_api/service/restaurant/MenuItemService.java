package com.assignment.question3_restaurant_api.service.restaurant;

import com.assignment.question3_restaurant_api.model.restaurant.MenuItem;
import com.assignment.question3_restaurant_api.repository.restaurant.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MenuItemService {

    @Autowired
    private MenuItemRepository menuItemRepository;

    // CREATE
    public String saveMenuItem(MenuItem menuItem) {
        menuItemRepository.save(menuItem);
        return "Menu item saved successfully";
    }

    // READ - Get all
    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    // READ - Get by ID
    public Optional<MenuItem> getMenuItemById(Long id) {
        return menuItemRepository.findById(id);
    }

    // READ - Get by category
    public List<MenuItem> getByCategory(String category) {
        return menuItemRepository.findByCategoryIgnoreCase(category);
    }

    // READ - Get available items
    public List<MenuItem> getAvailableItems(boolean available) {
        return menuItemRepository.findByAvailable(available);
    }

    // READ - Search by name
    public List<MenuItem> searchByName(String name) {
        return menuItemRepository.findByNameContainingIgnoreCase(name);
    }

    // UPDATE
    public String updateMenuItem(Long id, MenuItem updatedMenuItem) {
        if (menuItemRepository.existsById(id)) {
            updatedMenuItem.setId(id);
            menuItemRepository.save(updatedMenuItem);
            return "Menu item updated successfully";
        }
        return "Menu item not found";
    }

    // TOGGLE AVAILABILITY
    public String toggleAvailability(Long id) {
        Optional<MenuItem> item = menuItemRepository.findById(id);
        if (item.isPresent()) {
            MenuItem menuItem = item.get();
            menuItem.setAvailable(!menuItem.isAvailable());
            menuItemRepository.save(menuItem);
            return "Availability toggled successfully";
        }
        return "Menu item not found";
    }

    // DELETE
    public String deleteMenuItem(Long id) {
        if (menuItemRepository.existsById(id)) {
            menuItemRepository.deleteById(id);
            return "Menu item deleted successfully";
        }
        return "Menu item not found";
    }
}