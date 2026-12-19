package com.backend.shop;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Order> place(@RequestBody PlaceOrderRequest req) {
        return ResponseEntity.status(201).body(service.place(req));
    }

    @GetMapping
    public List<Order> all() { return service.all(); }

    @GetMapping("/{id}")
    public Order get(@PathVariable Long id) { return service.get(id); }

    @PatchMapping("/{id}/cancel")
    public Order cancel(@PathVariable Long id) { return service.cancel(id); }
}