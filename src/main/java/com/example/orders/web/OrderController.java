package com.example.orders.web;

import com.example.orders.model.CreateOrderRequest;
import com.example.orders.model.Order;
import com.example.orders.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * The controller is already done. No changes are needed here.
 */
@RestController
@RequestMapping("/api")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/customers/top")
    public List<String> topCustomers(@RequestParam(defaultValue = "3") int limit) {
        return orderService.topCustomers(limit);
    }

    @PostMapping("/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public Order create(@RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }

    @PostMapping("/orders/{id}/pay")
    public Order pay(@PathVariable String id) {
        return orderService.pay(id);
    }

    @PostMapping("/orders/{id}/refund")
    public Order refund(@PathVariable String id) {
        return orderService.refund(id);
    }
}
