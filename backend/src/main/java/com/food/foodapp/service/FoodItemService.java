
package com.food.foodapp.service;

import com.food.foodapp.model.FoodItem;
import com.food.foodapp.repository.FoodItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodItemService {

    @Autowired
    private FoodItemRepository repository;

    public List<FoodItem> getAllItems() {
        return repository.findAll();
    }

    public FoodItem addItem(FoodItem item) {
        return repository.save(item);
    }
}