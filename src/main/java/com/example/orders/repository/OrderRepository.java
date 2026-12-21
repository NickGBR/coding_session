package com.example.orders.repository;

import com.example.orders.model.Order;
import com.example.orders.model.OrderStatus;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Simple in-memory storage. No changes are needed here.
 */
@Repository
public class OrderRepository {

    private final Map<String, Order> orders = new ConcurrentHashMap<>();

    public OrderRepository() {
        save(new Order("o1", "alice", new BigDecimal("120.00"), OrderStatus.PAID));
        save(new Order("o2", "alice", new BigDecimal("30.00"), OrderStatus.PAID));
        save(new Order("o3", "bob", new BigDecimal("200.00"), OrderStatus.PAID));
        save(new Order("o4", "carol", new BigDecimal("90.00"), OrderStatus.PAID));
        save(new Order("o5", "carol", new BigDecimal("500.00"), OrderStatus.NEW));
        save(new Order("o6", "dave", new BigDecimal("60.00"), OrderStatus.PAID));
        save(new Order("o7", "dave", new BigDecimal("40.00"), OrderStatus.REFUNDED));
        save(new Order("o8", "erin", new BigDecimal("150.00"), OrderStatus.PAID));
    }

    public Order save(Order order) {
        orders.put(order.id(), order);
        return order;
    }

    public Optional<Order> findById(String id) {
        return Optional.ofNullable(orders.get(id));
    }

    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }

    public void deleteAll() {
        orders.clear();
    }
}
