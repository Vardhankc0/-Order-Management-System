package com.example.grocery.service;

import com.example.grocery.dto.OrderRequestDto;
import com.example.grocery.entity.Customer;
import com.example.grocery.entity.GroceryItem;
import com.example.grocery.entity.OrderEntity;
import com.example.grocery.exception.ResourceNotFoundException;
import com.example.grocery.repository.CustomerRepository;
import com.example.grocery.repository.GroceryItemRepository;
import com.example.grocery.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final GroceryItemRepository groceryItemRepository;

    public OrderService(OrderRepository orderRepository,
                        CustomerRepository customerRepository,
                        GroceryItemRepository groceryItemRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.groceryItemRepository = groceryItemRepository;
    }

    public OrderEntity createOrder(OrderRequestDto dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + dto.getCustomerId()));

        List<GroceryItem> items = groceryItemRepository.findAllById(dto.getItemIds());

        if (items.isEmpty()) {
            throw new ResourceNotFoundException("No grocery items found for given ids");
        }

        double totalPrice = items.stream()
                .mapToDouble(GroceryItem::getPrice)
                .sum();

        OrderEntity order = new OrderEntity();
        order.setCustomer(customer);
        order.setGroceryItems(items);
        order.setOrderDate(dto.getOrderDate());
        order.setTotalPrice(totalPrice);

        return orderRepository.save(order);
    }

    public List<OrderEntity> getAllOrders() {
        return orderRepository.findAll();
    }

    public OrderEntity getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    public OrderEntity updateOrder(Long id, OrderRequestDto dto) {
        OrderEntity order = getOrderById(id);

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + dto.getCustomerId()));

        List<GroceryItem> items = groceryItemRepository.findAllById(dto.getItemIds());

        if (items.isEmpty()) {
            throw new ResourceNotFoundException("No grocery items found for given ids");
        }

        double totalPrice = items.stream()
                .mapToDouble(GroceryItem::getPrice)
                .sum();

        order.setCustomer(customer);
        order.setGroceryItems(items);
        order.setOrderDate(dto.getOrderDate());
        order.setTotalPrice(totalPrice);

        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        OrderEntity order = getOrderById(id);
        orderRepository.delete(order);
    }
}