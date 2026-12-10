package com.sanjaikumar;

import java.util.List;
import java.util.Scanner;

public class Controller {
    Scanner s;
    private int user;
    OrderItem order=new OrderItem();
    Inventory prod;
    private FileStorage file=new FileStorage();

    OrderService service;
     public Controller(Scanner s,int u){
         this.s=s;
         this.user=u;
         this.prod=new Inventory(file.prod_load());
         this.service=new OrderService(file.order_load());

     }

     public void choice(){
         while(true){

             if(this.user==1){
//            System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
             System.out.println("1.LIST PRODUCTS");
             System.out.println("2.ADD PRODUCT");
             System.out.println("3.INCREASE STOCK");
             System.out.println("4.DECREASE STOCK");
             System.out.println("5.SET LOW STOCK THRESHOLD");
             System.out.println("6.LOW STOCK PRODUCTS");
             System.out.println("7.EXIT");
             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
             System.out.print("ENTER YOUR CHOICE: ");
             int ch=s.nextInt();
             if(ch==1){
                 List<Product_Model> list=prod.getProd();
                 if(list.isEmpty()){
                     System.out.println("No products in the Inventory");
                 }
                 else{
                     System.out.println("Products available");
                     System.out.println();
//                 System.out.println("NAME                     |      ID       |         PRICE          |      QUANTITY AVAILABLE");
                 for(Product_Model p:list){
                     System.out.println("Product Name - "+p.getName());
                     System.out.println("Product ID   - "+p.getID());
                     System.out.println("Price        - "+p.getPrice());
                     System.out.println("Quantity     - "+p.getQuantity());
                     System.out.println();
//             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                 }
                 }
             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
             }
             else if(ch==2){
                 System.out.println("Enter the product name: ");
                 s.nextLine();
                 String name=s.nextLine();
                 System.out.println("Enter the price: ");
                 double price=s.nextDouble();
                 System.out.println("Enter the quantity: ");
                 int q=s.nextInt();
                 Product_Model p=new Product_Model(name,price,q);
                 prod.add_product(p);
             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
             }
             else if(ch==3){
                 System.out.println("Increase the stock of the product by");
                 System.out.println();
                 System.out.println("1.ID of the product");
                 System.out.println("2.Name of the product");
             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                 System.out.println("Enter your choice: ");
                 int choice=s.nextInt();
                 if(choice==1){
                     System.out.println("Enter product ID: ");
                     int k=s.nextInt();
                     System.out.println("Enter the quantity to be increased");
                     int q1=s.nextInt();
                     if(prod.increment_stock(k,q1)) System.out.println("Quantity added Successfully");
                     else System.out.println("No product found");
             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                 }
                 else if(choice ==2){
                     s.nextLine();
                     System.out.println("Enter product name: ");
                     String n=s.nextLine();
                     System.out.println("Enter the quantity to be increased");
                     int q1=s.nextInt();
                     if(prod.increment_stock(n,q1)) System.out.println("Quantity added Sucessfully");
                     else System.out.println("No product found");
             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                 }


             }
             else if(ch==4){
                 System.out.println("Decrease the stock of the product by");
                 System.out.println();
                 System.out.println("1.ID of the product");
                 System.out.println("2.Name of the product");

             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                 System.out.println("Enter your choice: ");
                 int choice=s.nextInt();
                 if(choice==1){
                     System.out.println("Enter product ID: ");
                     int k=s.nextInt();
                     System.out.println("Enter the quantity to be decreased");
                     int q1=s.nextInt();
                    System.out.println(prod.decrement_stock(k,q1));
             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

                 }
                 else if(choice ==2){
                     s.nextLine();
                     System.out.println("Enter product Name: ");
                     String n=s.nextLine();
                     System.out.println("Enter the quantity to be decreased");
                     int q1=s.nextInt();
                     System.out.println(prod.decrement_stock(n,q1));
             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                 }

             }
             else if(ch==5){
                 System.out.println("Enter the threshold: ");
                 int n=s.nextInt();
                 prod.set_threshold(n);
             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
             }

             else if(ch==6){
                 List<Product_Model> lis=prod.low_stock();
                 if(lis.isEmpty()) System.out.println("ALL PRODUCTS ARE ABOVE THE THRESHOLD");
                 else{
                 System.out.println("LOW STOCK PRODUCTS");
                 for(Product_Model p:lis){
                     System.out.println("Product Name - "+p.getName());
                     System.out.println("Product ID   - "+p.getID());
                     System.out.println("Price        - "+p.getPrice());
                     System.out.println("Quantity     - "+p.getQuantity());
                     System.out.println();

             }}
             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
             }
             else {
                 prod.save(file);
                 break;
             }
         }
         else if(this.user==2){
             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
             System.out.println("1.VIEW PRODUCTS");
             System.out.println("2.ORDER PRODUCTS");
             System.out.println("3.VIEW ORDERS");
             System.out.println("4.CANCEL ORDER");
             System.out.println("5.EXIT");
             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
//             System.out.println();
             System.out.println("Enter your choice: ");
             int opt=s.nextInt();
             if(opt==1){
                 List<Product_Model> list=prod.getProd();
                 if(list.isEmpty()) System.out.println("No stock in the inventory");
                 else{
                     System.out.println("Available Products: ");
                     System.out.println();
                     for(Product_Model p:list){
                         System.out.println("Product Name - "+p.getName());
                         System.out.println("Product ID   - "+p.getID());
                         System.out.println("Price        - "+p.getPrice());
                         System.out.println("Quantity     - "+p.getQuantity());
                         System.out.println();
                     }
                 }

             }
             else if(opt==2){

             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                 Orders or=new Orders();
                 while(true){
                 System.out.println("Enter Product Name: ");
                 s.nextLine();
                 String na=s.nextLine();
                 Product_Model pd= prod.Search(na);
                 if(pd==null) System.out.println("No relevent product found");
                 else{
                     System.out.println("Enter the quantity needed: ");
                     int qt=s.nextInt();
                     double price = qt*pd.getPrice();
                     order=new OrderItem(pd.getID(),qt,price,na);
                     or.add_order(order);
                     System.out.println("1.Order another product");
                     System.out.println("2.Complete Order");
                     System.out.println("Enter your choice: ");
                     int k=s.nextInt();
                     if(k==2) {
                         or.setId();
                         break;
                     }
                     System.out.println();
                 }
             }
                 if(service.placeOrder(or.getlist(),prod)){
                     or.setstatus(OrderStatus.COMPLETED);

                 }
                 else or.setstatus(OrderStatus.FAILED);
                 service.add_allord(or);
             }
             else if(opt==3){
                 System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                 List<Orders> orlist=service.getAllOrders();
                 if(orlist.isEmpty()) System.out.println("No orders");
                 else{
                     for(Orders o:orlist){
                         List<OrderItem> lis1=o.getlist();
                         for(OrderItem ord:lis1){
                             System.out.println("Order ID: "+o.getId());
                             System.out.println("Product ID: "+ord.getProductId());
                             System.out.println("Product Name: "+ord.getPname());
                             System.out.println("Quantity purchased: "+ord.getQuantity());
                             System.out.println("Total Price: "+ord.getPrice());
                             System.out.println("Order Status: "+o.getStatus());
                             System.out.println();
                         }
                     }
                 }
             }
             else if(opt==4){

                 System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                 System.out.println("Enter the orderID to cancel the order: ");
                 int cd=s.nextInt();
                 if(service.cancel(cd,prod)){
                     System.out.println("Your Order of OrderID "+cd+" is cancelled");
                 }
                 else System.out.println("Enter Correct OrderID by verifying your previous orders");
             }
             else{
                 prod.save(file);
                 file.order_add(service.getAllOrders());

                 System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                 break;
             }
             }
         }
     }
}
