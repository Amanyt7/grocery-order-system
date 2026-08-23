package com.crio.groceryordersystem.service;

import com.crio.groceryordersystem.entity.GroceryItem;
import com.crio.groceryordersystem.repository.GroceryItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class GroceryItemService {

    @Autowired
    private GroceryItemRepository groceryItemRepository;

    public GroceryItem createGroceryItem(GroceryItem item) {
        return groceryItemRepository.save(item);
    }

    public List<GroceryItem> getAllGroceryItems() {
        return groceryItemRepository.findAll();
    }

    public GroceryItem getGroceryItemById(Long id) {
        return groceryItemRepository.findById(id).orElseThrow(() -> 
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Grocery item not found"));
    }

    public GroceryItem updateGroceryItem(Long id, GroceryItem itemDetails) {
        GroceryItem item = getGroceryItemById(id);
        item.setName(itemDetails.getName());
        item.setCategory(itemDetails.getCategory());
        item.setPrice(itemDetails.getPrice());
        item.setQuantity(itemDetails.getQuantity());
        return groceryItemRepository.save(item);
    }

    public void deleteGroceryItem(Long id) {
        GroceryItem item = getGroceryItemById(id);
        groceryItemRepository.delete(item);
    }
}