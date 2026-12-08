package com.sanjaikumar;

public class Product_Model {
    static int i =1;
    private String name;
    private int id;
    private double price;
    private int quantity;

    public Product_Model(String name,double price,int quantity){
        this.name=name;
        this.id=i;
        this.price=price;
        this.quantity=quantity;
        i+=1;
    }

    public Product_Model(String name,int id,double price,int quantity){
        this.name=name;
        this.id=id;
        this.price=price;
        this.quantity=quantity;
        if(id>=i) i=id+1;
    }

    public String getName(){
        return this.name;
    }
    public int getID(){
        return this.id;
    }
    public double getPrice(){
        return this.price;
    }
    public int getQuantity(){
        return this.quantity;
    }
    public void Increase_Quantity(int q){
        this.quantity+=q;
    }
    public boolean Decrease_Quantity(int q){
        if(this.quantity<q) return false;
        this.quantity-=q;
        return true;
    }
}
