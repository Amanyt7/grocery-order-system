package com.crio.groceryordersystem.service;

import com.crio.groceryordersystem.entity.GroceryItem;
import com.crio.groceryordersystem.entity.Order;
import com.crio.groceryordersystem.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private GroceryItemService groceryItemService;

    public Order createOrder(Order order) {
        // Automatically set the order date to exactly right now
        order.setOrderDate(LocalDateTime.now());
        
        // Calculate the total price based on the items in the order
        double total = 0.0;
        if (order.getGroceryItems() != null) {
            for (GroceryItem itemRequest : order.getGroceryItems()) {
                // Fetch the real item from the DB to get the accurate price
                GroceryItem realItem = groceryItemService.getGroceryItemById(itemRequest.getId());
                total += realItem.getPrice();
            }
        }
        order.setTotalPrice(total);
        
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> 
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
    }

    public Order updateOrder(Long id, Order orderDetails) {
        Order order = getOrderById(id);
        order.setCustomer(orderDetails.getCustomer());
        order.setGroceryItems(orderDetails.getGroceryItems());
        
        // Recalculate price if items changed
        double total = 0.0;
        if (order.getGroceryItems() != null) {
            for (GroceryItem itemRequest : order.getGroceryItems()) {
                GroceryItem realItem = groceryItemService.getGroceryItemById(itemRequest.getId());
                total += realItem.getPrice();
            }
        }
        order.setTotalPrice(total);
        
        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        Order order = getOrderById(id);
        orderRepository.delete(order);
    }
}