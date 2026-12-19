package com.backend.shop;

import com.backend.shop.ItemRequest;
import com.backend.shop.PlaceOrderRequest;
//import com.backend.shop.entity.*;
import com.backend.shop.BadRequestException;
import com.backend.shop.NotFoundException;
import com.backend.shop.OrderRepository;
import com.backend.shop.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    private final OrderRepository orders;
    private final ProductRepository products;

    public OrderService(OrderRepository orders, ProductRepository products) {
        this.orders = orders;
        this.products = products;
    }

    @Transactional
    public Order place(PlaceOrderRequest req) {
        if (req.getItems() == null || req.getItems().isEmpty())
            throw new BadRequestException("Order has no items");

        // merge the same product listed twice, so the stock check is correct
        Map<Long, Integer> wanted = new LinkedHashMap<>();
        for (ItemRequest it : req.getItems()) {
            if (it.getProductId() == null) throw new BadRequestException("productId is required");
            if (it.getQuantity() <= 0) throw new BadRequestException("Quantity must be positive");
            wanted.merge(it.getProductId(), it.getQuantity(), Integer::sum);
        }

        // pass 1: check everything, change nothing
        for (Map.Entry<Long, Integer> e : wanted.entrySet()) {
            Product p = products.findById(e.getKey())
                    .orElseThrow(() -> new NotFoundException("Product " + e.getKey() + " not found"));
            if (e.getValue() > p.getStock())
                throw new BadRequestException("Insufficient stock for " + p.getName()
                        + ": requested " + e.getValue() + ", available " + p.getStock());
        }

        // pass 2: everything passed, reduce stock and build the order
        Order order = new Order();
        order.setCustomerName(req.getCustomerName());
        for (Map.Entry<Long, Integer> e : wanted.entrySet()) {
            Product p = products.findById(e.getKey()).get();
            p.decreaseStock(e.getValue());

            OrderItem item = new OrderItem();
            item.setProduct(p);
            item.setQuantity(e.getValue());
            item.setPriceAtPurchase(p.getPrice());
            order.addItem(item);
        }
        order.setStatus(OrderStatus.COMPLETED);
        return orders.save(order);
    }

    public Order get(Long id) {
        return orders.findById(id)
                .orElseThrow(() -> new NotFoundException("Order " + id + " not found"));
    }

    public List<Order> all() { return orders.findAll(); }

    @Transactional
    public Order cancel(Long id) {
        Order order = get(id);
        if (order.getStatus() != OrderStatus.COMPLETED)
            throw new BadRequestException("Only completed orders can be cancelled");
        for (OrderItem item : order.getItems())
            item.getProduct().increaseStock(item.getQuantity());
        order.setStatus(OrderStatus.CANCELLED);
        return order;
    }
}