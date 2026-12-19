package com.backend.shop;

import com.backend.shop.Product;
import com.backend.shop.BadRequestException;
import com.backend.shop.NotFoundException;
import com.backend.shop.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) { this.repo = repo; }

    public Product add(Product p) {
        if (p.getName() == null || p.getName().isBlank())
            throw new BadRequestException("Name is required");
        if (p.getPrice() < 0 || p.getStock() < 0)
            throw new BadRequestException("Price and stock cannot be negative");
        return repo.save(p);
    }

    public List<Product> all() { return repo.findAll(); }

    public Product get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Product " + id + " not found"));
    }

    @Transactional
    public Product decrease(Long id, int amount) {
        Product p = get(id);
        p.decreaseStock(amount);          // saved automatically at the end of the transaction
        return p;
    }

    @Transactional
    public Product increase(Long id, int amount) {
        Product p = get(id);
        p.increaseStock(amount);
        return p;
    }

    public List<Product> lowStock(int threshold) { return repo.findByStockLessThan(threshold); }
}