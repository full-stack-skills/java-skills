package example.order.web;

import example.order.application.OrderService;

public class OrderController {
    private final OrderService service = new OrderService();
    public String find(String id) { return service.find(id).id(); }
}
