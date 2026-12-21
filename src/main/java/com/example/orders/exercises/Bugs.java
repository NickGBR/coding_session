package com.example.orders.exercises;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Task 5.
 *
 * Do NOT run this class yet.
 * For each numbered block, tell us what will happen and why.
 * Then run it, check your answers, and explain how you would fix each problem.
 */
public class Bugs {

    static class Key {
        String id;

        Key(String id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof Key k && k.id.equals(id);
        }

        @Override
        public int hashCode() {
            return id.hashCode();
        }
    }

    static class Customer {
        String email;

        Customer(String email) {
            this.email = email;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof Customer c && c.email.equals(email);
        }
    }

    record Order(String customerId, String status) {
    }

    public static void main(String[] args) {
        // 1. What happens here?
        List<String> emails = new ArrayList<>(List.of("a@x.com", "", "b@x.com", ""));
        for (String e : emails) {
            if (e.isEmpty()) {
                emails.remove(e);
            }
        }
        System.out.println(emails);

        // 2. What is printed?
        Set<Customer> customers = new HashSet<>();
        customers.add(new Customer("a@x.com"));
        customers.add(new Customer("a@x.com"));
        System.out.println(customers.size());

        // 3. What is printed?
        Map<Key, String> map = new HashMap<>();
        Key key = new Key("42");
        map.put(key, "VIP");
        key.id = "43";
        System.out.println(map.get(new Key("42")));

        // 4. What happens here?
        List<Order> orders = List.of(new Order("c1", "PAID"), new Order("c1", "NEW"));
        Map<String, String> statusByCustomer = orders.stream()
                .collect(Collectors.toMap(Order::customerId, Order::status));
        System.out.println(statusByCustomer);
    }
}
