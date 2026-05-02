package fsad.endsem.exam.controller;

import fsad.endsem.exam.model.Order;
import fsad.endsem.exam.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    // POST
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return service.saveOrder(order);
    }

    // GET
    @GetMapping
    public List<Order> getOrders() {
        return service.getAllOrders();
    }
}