package com.backend.shop;

import com.backend.shop.Product;
import com.backend.shop.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Product> add(@RequestBody Product p) {
        return ResponseEntity.status(201).body(service.add(p));
    }

    @GetMapping
    public List<Product> all() { return service.all(); }

    @GetMapping("/low-stock")
    public List<Product> lowStock(@RequestParam int threshold) { return service.lowStock(threshold); }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) { return service.get(id); }

    @PatchMapping("/{id}/decrease")
    public Product decrease(@PathVariable Long id, @RequestParam int amount) {
        return service.decrease(id, amount);
    }

    @PatchMapping("/{id}/increase")
    public Product increase(@PathVariable Long id, @RequestParam int amount) {
        return service.increase(id, amount);
    }
}