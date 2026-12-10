package com.sanjaikumar;

import java.util.ArrayList;
import java.util.List;

public class OrderService {
//    private int id=1;

    private  List<Orders> AllOrders=new ArrayList<>();

    public OrderService(List<Orders> list){
        this.AllOrders=new ArrayList<>();
    }

    public boolean placeOrder(List<OrderItem> l,Inventory inv){
        for(OrderItem od:l){
            int q=inv.Search(od.getProductId());
            if(od.getQuantity()>q) {
                System.out.println("Order is failed due to low stock of "+od.getPname());
                return false;
            }
        }
        for(OrderItem od:l){
            inv.decrement_stock(od.getProductId(),od.getQuantity());
        }
        return true;
    }
    public  void add_allord(Orders ord){

//        AllOrders=new ArrayList<>();
        AllOrders.add(ord);
    }

    public List<Orders> getAllOrders(){
        return AllOrders;
    }
    public boolean cancel(int id,Inventory inv){
        for(Orders or:AllOrders){
            if(or.getId()==id){
                List<OrderItem> items=or.getlist();
                for(OrderItem od:items){
                    inv.increment_stock(od.getProductId(),od.getQuantity());
                }
                or.setstatus(OrderStatus.CANCELLED);
                return true;
            }
        }
        return false;
    }
}
