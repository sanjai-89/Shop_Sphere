package com.sanjaikumar;
import java.util.ArrayList;
import java.util.List;

public class Orders {

    private List<OrderItem> list;
    private OrderStatus status;

    public Orders(){
        this.list=new ArrayList<>();
        this.status=OrderStatus.PENDING;
    }

    public void add_order(OrderItem or){
        list.add(or);
        this.status=OrderStatus.COMPLETED;
    }

    public void cancel_order(int id){
        for(OrderItem o:list){
            if(o.getProductId()==id){
                list.remove(o);

                System.out.println("Order Cancelled");
            }
        }
    }



}
