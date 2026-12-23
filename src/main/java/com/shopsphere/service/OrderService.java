package com.shopsphere.service;
import com.shopsphere.exception.ProductNotFoundException;
import com.shopsphere.exception.InsufficientStockException;
import com.shopsphere.dto.OrderItemRequest;
import com.shopsphere.entity.Order;
import com.shopsphere.entity.OrderItem;
import com.shopsphere.entity.Product;
import com.shopsphere.repository.OrderRepository;
import com.shopsphere.repository.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    @Transactional
    public Order placeOrder(List<OrderItemRequest> itemRequests) {

        if (itemRequests == null || itemRequests.isEmpty()) {
            throw new IllegalArgumentException(
                    "Order must contain items");
        }

        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0;

        for (OrderItemRequest request : itemRequests) {

            if (request == null || request.getProductId() == null) {
                throw new IllegalArgumentException(
                        "Product ID is required");
            }

            if (request.getQuantity() <= 0) {
                throw new IllegalArgumentException(
                        "Invalid quantity");
            }

            Product product = productRepository
                    .findById(request.getProductId())
                    .orElseThrow(() ->
                            new ProductNotFoundException("Product not found"));

            if (product.getStock() < request.getQuantity()) {
                throw new InsufficientStockException(
                        "Insufficient stock for product:"+product.getName());
            }

            product.setStock(
                    product.getStock() - request.getQuantity());

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(request.getQuantity());
            item.setPrice(product.getPrice());

            orderItems.add(item);

            total += product.getPrice() * request.getQuantity();
        }

        Order order = new Order();
        order.setItems(orderItems);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PENDING");
        order.setTotalAmount(total);

        return orderRepository.save(order);
    }
}
