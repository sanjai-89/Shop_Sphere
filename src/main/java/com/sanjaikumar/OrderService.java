package com.sanjaikumar;

import java.util.ArrayList;
import java.util.List;

public class OrderService {

    public boolean placeOrder(List<OrderItem> l,Inventory inv){
        for(OrderItem od:l){
            int q=inv.Search(od.getProductId());
            if(od.getQuantity()>q) return false;
        }
        for(OrderItem od:l){
            inv.decrement_stock(od.getProductId(),od.getQuantity());
        }
        return true;
    }

}
