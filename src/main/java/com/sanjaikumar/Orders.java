package com.sanjaikumar;
import java.util.ArrayList;
import java.util.List;

public class Orders {

    private List<OrderItem> list;
    private OrderStatus status;
    private static List<Orders> AllOrders=new ArrayList<>();
    public Orders(){
        this.list=new ArrayList<>();
        this.status=OrderStatus.PENDING;
    }

    public void add_order(OrderItem or){
       list.add(or);

    }

    public void setstatus(OrderStatus s){

        this.status=s;
    }
    public List<OrderItem> getlist(){
        return list;

    }
    public static void add_allord(Orders ord){
//        AllOrders=new ArrayList<>();
        AllOrders.add(ord);
    }

    public static List<Orders> getAllOrders(){
        return AllOrders;
    }



}
