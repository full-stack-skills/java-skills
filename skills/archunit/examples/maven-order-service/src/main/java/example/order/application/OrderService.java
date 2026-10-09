package example.order.application;

import example.order.domain.Order;

public class OrderService {
    public Order find(String id) { return new Order(id); }
}
