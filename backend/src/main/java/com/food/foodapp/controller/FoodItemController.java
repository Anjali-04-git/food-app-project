package com.food.foodapp.controller;

import com.food.foodapp.model.FoodItem;
import com.food.foodapp.service.FoodItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin("*")
@RestController
@RequestMapping("/api/food")
public class FoodItemController {


    @Autowired
    private FoodItemService service;

    @GetMapping
    public List<FoodItem> getAll() {
        return service.getAllItems();
    }

    @PostMapping
    public FoodItem add(@RequestBody FoodItem item) {
        return service.addItem(item);
    }
}