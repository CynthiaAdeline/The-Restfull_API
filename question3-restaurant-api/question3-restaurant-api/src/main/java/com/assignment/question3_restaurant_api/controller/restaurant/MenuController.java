package com.assignment.question3_restaurant_api.controller.restaurant;

import com.assignment.question3_restaurant_api.model.restaurant.MenuItem;
import com.assignment.question3_restaurant_api.service.restaurant.MenuItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    @Autowired
    private MenuItemService menuItemService;

    // CREATE
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> addMenuItem(@RequestBody MenuItem menuItem) {
        String result = menuItemService.saveMenuItem(menuItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    // READ - Get all
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<MenuItem>> getAllMenuItems() {
        return ResponseEntity.ok(menuItemService.getAllMenuItems());
    }

    // READ - Get by ID
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getMenuItemById(@PathVariable Long id) {
        Optional<MenuItem> item = menuItemService.getMenuItemById(id);
        if (item.isPresent()) {
            return ResponseEntity.ok(item.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Menu item not found");
    }

    // READ - Get by category
    @GetMapping(value = "/category/{category}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<MenuItem>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(menuItemService.getByCategory(category));
    }

    // READ - Get available items
    @GetMapping(value = "/available", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<MenuItem>> getAvailableItems(
            @RequestParam(defaultValue = "true") boolean available) {
        return ResponseEntity.ok(menuItemService.getAvailableItems(available));
    }

    // READ - Search by name
    @GetMapping(value = "/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<MenuItem>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(menuItemService.searchByName(name));
    }

    // UPDATE
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> updateMenuItem(@PathVariable Long id,
                                                  @RequestBody MenuItem menuItem) {
        String result = menuItemService.updateMenuItem(id, menuItem);
        if (result.equals("Menu item updated successfully")) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
    }

    // TOGGLE AVAILABILITY
    @PutMapping(value = "/{id}/availability", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> toggleAvailability(@PathVariable Long id) {
        String result = menuItemService.toggleAvailability(id);
        if (result.equals("Availability toggled successfully")) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
    }

    // DELETE
    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> deleteMenuItem(@PathVariable Long id) {
        String result = menuItemService.deleteMenuItem(id);
        if (result.equals("Menu item deleted successfully")) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
    }
}