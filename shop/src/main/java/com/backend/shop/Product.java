package com.backend.shop;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
//import org.apache.coyote.BadRequestException;

@Entity
public class Product {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private double price;
    private int stock;

    public void increaseStock(int amount) {
        if (amount <= 0) throw new BadRequestException("Amount must be positive");
        stock += amount;
    }

    public void decreaseStock(int amount) {
        if (amount <= 0) throw new BadRequestException("Amount must be positive");
        if (amount > stock)
            throw new BadRequestException("Insufficient stock for " + name + ": only " + stock + " available");
        stock -= amount;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
