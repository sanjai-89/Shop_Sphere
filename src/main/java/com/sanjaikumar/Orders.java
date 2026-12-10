package com.sanjaikumar;
import java.util.ArrayList;
import java.util.List;

public class Orders {

    static int i=1;
    private int id;
    private List<OrderItem> list;
    private OrderStatus status;

    public Orders(){
        this.list=new ArrayList<>();
        this.status=OrderStatus.PENDING;
    }

    public Orders(int id,OrderStatus status){
        this.id=id;
        this.status=status;
        this.list=new ArrayList<>();
        if(id>=i) i=id+1;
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

    public OrderStatus getStatus(){
        return this.status;
    }

    public void setId(){
        this.id=i++;
    }
    public int getId(){
        return this.id;
    }




}
