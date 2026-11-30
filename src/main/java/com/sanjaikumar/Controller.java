package com.sanjaikumar;

import java.util.List;
import java.util.Scanner;

public class Controller {
    Scanner s;
    Inventory prod=new Inventory();
     public Controller(Scanner s){
         this.s=s;
     }

     public void choice(){
         while(true){
//             System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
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
             else break;
         }
     }
}
