
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/foods")
public class FoodController {
    List<Food> foods = new ArrayList<>();

    public FoodController() {
        foods.add(new Food(1, "Pizza", "Fast Food", 250));
        foods.add(new Food(2, "Burger", "Fast Food", 120));
        foods.add(new Food(3, "Biryani", "Indian", 180));
    }

    // Display all food items
    @GetMapping
    public List<Food> getAllFoods() {
        return foods;
    }

    // Search food by ID
    @GetMapping("/{id}")
    public Food getFoodById(@PathVariable int id) {
        for (Food f : foods) {
            if (f.getId() == id) return f;
        }
        return null;
    }

    // Search food by category
    @GetMapping("/category")
    public List<Food> getByCategory(@RequestParam String category) {
        List<Food> result = new ArrayList<>();
        for (Food f : foods) {
            if (f.getCategory().equalsIgnoreCase(category))
                result.add(f);
        }
        return result;
    }

    // Add food item
    @PostMapping
    public String addFood(@RequestBody Food food) {
        foods.add(food);
        return "Food added successfully";
    }

    // Update food details
    @PutMapping("/{id}")
    public String updateFood(@PathVariable int id, @RequestBody Food newFood) {
        for (Food f : foods) {
            if (f.getId() == id) {
                f.setName(newFood.getName());
                f.setCategory(newFood.getCategory());
                f.setPrice(newFood.getPrice());
                return "Food updated successfully";
            }
        }
        return "Food not found";
    }

    // Delete food item
    @DeleteMapping("/{id}")
    public String deleteFood(@PathVariable int id) {
        boolean removed = foods.removeIf(f -> f.getId() == id);
        return removed ? "Food deleted successfully" : "Food not found";
    }
}
