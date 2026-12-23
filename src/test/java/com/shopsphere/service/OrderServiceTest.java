package com.shopsphere.service;

import com.shopsphere.dto.OrderItemRequest;
import com.shopsphere.entity.Order;
import com.shopsphere.entity.Product;
import com.shopsphere.exception.InsufficientStockException;
import com.shopsphere.exception.ProductNotFoundException;
import com.shopsphere.repository.OrderRepository;
import com.shopsphere.repository.ProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private OrderService orderService;

    private OrderItemRequest createRequest(Long id, int quantity) {
        OrderItemRequest request = new OrderItemRequest();
        request.setProductId(id);
        request.setQuantity(quantity);
        return request;
    }

    @Test
    void testSuccessfulOrderPlacement() {

        Product product = new Product("Laptop", "Test", 50000, 10);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Order order = orderService.placeOrder(
                List.of(createRequest(1L, 2)));

        assertNotNull(order);
        assertEquals(100000, order.getTotalAmount());
        assertEquals("PENDING", order.getStatus());
    }

    @Test
    void testInsufficientStock() {

        Product product = new Product("Laptop", "Test", 50000, 2);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        assertThrows(InsufficientStockException.class, () ->
                orderService.placeOrder(
                        List.of(createRequest(1L, 5))));
    }

    @Test
    void testProductNotFound() {

        when(productRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () ->
                orderService.placeOrder(
                        List.of(createRequest(1L, 1))));
    }

    @Test
    void testStockReductionAfterOrder() {

        Product product = new Product("Laptop", "Test", 50000, 10);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        orderService.placeOrder(
                List.of(createRequest(1L, 3)));

        assertEquals(7, product.getStock());
    }
}