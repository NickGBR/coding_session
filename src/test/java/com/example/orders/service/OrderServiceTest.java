package com.example.orders.service;

import com.example.orders.model.CreateOrderRequest;
import com.example.orders.model.Order;
import com.example.orders.model.OrderStatus;
import com.example.orders.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderServiceTest {

    private OrderRepository repository;
    private OrderService service;

    @BeforeEach
    void setUp() {
        repository = new OrderRepository();
        service = new OrderService(repository);
    }

    // ---------- Task 1 ----------

    @Test
    void topCustomers_countsOnlyPaidOrders() {
        // bob 200, alice 150, erin 150, carol 90 (her 500 is NEW), dave 60 (his refund is not counted)
        List<String> top = service.topCustomers(1);
        assertThat(top).containsExactly("bob");
    }

    @Test
    void topCustomers_returnsRequestedNumberOfCustomers() {
        assertThat(service.topCustomers(3)).hasSize(3).startsWith("bob");
        assertThat(service.topCustomers(10)).hasSize(5);
    }

    @Test
    void topCustomers_emptyRepository() {
        repository.deleteAll();
        assertThat(service.topCustomers(3)).isEmpty();
    }

    // ---------- Task 2 ----------

    @Test
    void createOrder_savesNewOrder() {
        Order order = service.createOrder(new CreateOrderRequest("frank", new BigDecimal("10.50")));

        assertThat(order.id()).isNotBlank();
        assertThat(order.status()).isEqualTo(OrderStatus.NEW);
        assertThat(repository.findById(order.id())).contains(order);
    }

    @Test
    void createOrder_rejectsInvalidRequest() {
        assertThatThrownBy(() -> service.createOrder(new CreateOrderRequest(" ", BigDecimal.TEN)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.createOrder(new CreateOrderRequest("frank", BigDecimal.ZERO)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.createOrder(new CreateOrderRequest("frank", null)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // ---------- Task 3 ----------

    @Test
    void pay_newOrderBecomesPaid() {
        Order paid = service.pay("o5");
        assertThat(paid.status()).isEqualTo(OrderStatus.PAID);
        assertThat(repository.findById("o5").orElseThrow().status()).isEqualTo(OrderStatus.PAID);
    }

    @Test
    void pay_alreadyPaidOrderFails() {
        assertThatThrownBy(() -> service.pay("o1")).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void pay_unknownOrderFails() {
        assertThatThrownBy(() -> service.pay("missing")).isInstanceOf(NoSuchElementException.class);
    }

    // ---------- Task 4 ----------

    @Test
    void refund_paidOrderBecomesRefunded() {
        assertThat(service.refund("o1").status()).isEqualTo(OrderStatus.REFUNDED);
    }

    @Test
    void refund_onlyPaidOrdersCanBeRefunded() {
        assertThatThrownBy(() -> service.refund("o5")).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> service.refund("o7")).isInstanceOf(IllegalStateException.class);
    }
}
