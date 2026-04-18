package com.example.grocery.service;

import com.example.grocery.dto.GroceryItemRequestDto;
import com.example.grocery.entity.GroceryItem;
import com.example.grocery.exception.ResourceNotFoundException;
import com.example.grocery.repository.GroceryItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroceryItemService {

    private final GroceryItemRepository groceryItemRepository;

    public GroceryItemService(GroceryItemRepository groceryItemRepository) {
        this.groceryItemRepository = groceryItemRepository;
    }

    public GroceryItem createItem(GroceryItemRequestDto dto) {
        GroceryItem item = new GroceryItem();
        item.setName(dto.getName());
        item.setCategory(dto.getCategory());
        item.setPrice(dto.getPrice());
        item.setQuantity(dto.getQuantity());
        return groceryItemRepository.save(item);
    }

    public List<GroceryItem> getAllItems() {
        return groceryItemRepository.findAll();
    }

    public GroceryItem getItemById(Long id) {
        return groceryItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Grocery item not found with id: " + id));
    }

    public GroceryItem updateItem(Long id, GroceryItemRequestDto dto) {
        GroceryItem item = getItemById(id);
        item.setName(dto.getName());
        item.setCategory(dto.getCategory());
        item.setPrice(dto.getPrice());
        item.setQuantity(dto.getQuantity());
        return groceryItemRepository.save(item);
    }

    public void deleteItem(Long id) {
        GroceryItem item = getItemById(id);
        groceryItemRepository.delete(item);
    }
}