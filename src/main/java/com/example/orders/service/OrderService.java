package com.example.orders.service;

import com.example.orders.model.CreateOrderRequest;
import com.example.orders.model.Order;
import com.example.orders.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * OrderController already calls these methods. Your job is to implement them.
 * Tests for Tasks 1-4 are in OrderServiceTest. Run them with: mvn test
 *
 * Exceptions are already mapped to HTTP codes in ErrorHandler:
 *   IllegalArgumentException -> 400, NoSuchElementException -> 404, IllegalStateException -> 409
 */
@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    /**
     * Task 1.
     * Return the IDs of the top {@code limit} customers by the total amount of their PAID orders,
     * from the highest total to the lowest.
     * Orders with any other status are not counted.
     */
    public List<String> topCustomers(int limit) {
        // TODO: Task 1
        throw new UnsupportedOperationException("Task 1 is not implemented");
    }

    /**
     * Task 2.
     * Create a new order with status NEW and a generated unique ID, save it and return it.
     * Throw IllegalArgumentException if customerId is empty or amount is not greater than zero.
     */
    public Order createOrder(CreateOrderRequest request) {
        // TODO: Task 2
        throw new UnsupportedOperationException("Task 2 is not implemented");
    }

    /**
     * Task 3.
     * Mark the order as PAID.
     * Only a NEW order can be paid; otherwise throw IllegalStateException.
     * If the order does not exist, throw NoSuchElementException.
     */
    public Order pay(String orderId) {
        // TODO: Task 3
        throw new UnsupportedOperationException("Task 3 is not implemented");
    }

    /**
     * Task 4.
     * Mark the order as REFUNDED.
     * Only a PAID order can be refunded; otherwise throw IllegalStateException.
     * If the order does not exist, throw NoSuchElementException.
     */
    public Order refund(String orderId) {
        // TODO: Task 4
        throw new UnsupportedOperationException("Task 4 is not implemented");
    }
}
