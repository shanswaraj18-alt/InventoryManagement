package com.shopsphere.controller;

import com.shopsphere.dto.OrderItemRequest;
import com.shopsphere.entity.Order;
import com.shopsphere.service.OrderService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @PostMapping
    public Order placeOrder(
            @RequestBody List<OrderItemRequest> itemRequests) {
        return orderService.placeOrder(itemRequests);
    }
}