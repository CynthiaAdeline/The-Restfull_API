package com.assignment.question3_restaurant_api.model.restaurant;

import jakarta.persistence.*;

@Entity
@Table(name = "menu_items")
public class MenuItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "menu_item_id")
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "price", nullable = false)
    private Double price;

    @Column(name = "category")
    private String category;

    @Column(name = "available")
    private boolean available;

    // Default constructor
    public MenuItem() {}

    // Parameterized constructor
    public MenuItem(Long id, String name, String description,
                    Double price, String category, boolean available) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.available = available;
    }

    // Getters
    public Long getId() { 
        return id; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public String getDescription() { 
        return description; 
    }
    
    public Double getPrice() { 
        return price; 
    }
    
    public String getCategory() { 
        return category; 
    }
    
    public boolean isAvailable() { 
        return available; 
    }

    // Setters
    public void setId(Long id) { 
        this.id = id; 
    }
    
    public void setName(String name) { 
        this.name = name; 
    }
    
    public void setDescription(String description) { 
        this.description = description; 
    }
    
    public void setPrice(Double price) { 
        this.price = price; 
    }
    
    public void setCategory(String category) { 
        this.category = category; 
    }
    
    public void setAvailable(boolean available) { 
        this.available = available; 
    }
}