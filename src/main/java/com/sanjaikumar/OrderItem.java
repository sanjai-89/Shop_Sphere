package com.sanjaikumar;

public class OrderItem {
    private int productId;
    private int quantity;
    private double price;
    private String pname;
    public OrderItem(){}

    public OrderItem(int p,int q,double price,String name){
        this.productId=p;
        this.quantity=q;
        this.price=price;
        this.pname=name;
    }

    public int getProductId(){
        return this.productId;
    }

    public int getQuantity(){
        return this.quantity;
    }

    public double getPrice(){
        return this.price;
    }

    public String getPname(){
        return this.pname;
    }
}
