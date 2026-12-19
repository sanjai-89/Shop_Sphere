package com.backend.shop;

import java.util.List;

public class PlaceOrderRequest {
    private String customerName;
    private List<ItemRequest> items;

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public List<ItemRequest> getItems() { return items; }
    public void setItems(List<ItemRequest> items) { this.items = items; }
}