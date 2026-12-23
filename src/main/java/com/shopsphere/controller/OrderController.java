package com.shopsphere.controller;

import com.shopsphere.entity.Order;
import com.shopsphere.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.shopsphere.dto.PlaceOrderRequest;
import java.util.List;
@Valid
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
        @Valid @RequestBody PlaceOrderRequest request) {

    return orderService.placeOrder(request.getItems());
}
}