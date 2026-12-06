package com.sanjaikumar;
import java.util.ArrayList;
import java.util.List;
public class OrderService {

    private List<OrderItem> list;
    private OrderStatus status;

    public OrderService(){
        this.list=new ArrayList<>();
        this.status=OrderStatus.PENDING;
    }


}
