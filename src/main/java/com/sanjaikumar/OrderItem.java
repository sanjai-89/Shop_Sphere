package com.sanjaikumar;

public class OrderItem {
    private int productId;
    private int quantity;
    private double price;

    public OrderItem(int p,int q,double price){
        this.productId=p;
        this.quantity=q;
        this.price=price;
    }
}
