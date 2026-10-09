package example.order.infrastructure;

import example.order.domain.Order;

public class JdbcOrderRepository {
    public Order load(String id) { return new Order(id); }
}
