package com.sanjaikumar;
import java.util.*;
import java.util.ArrayList;

public class Inventory {
    private List<Product_Model>l;

    public Inventory(){
        l=new ArrayList<>();
    }

     public void add_product(Product_Model p){
        l.add(p);
        System.out.println("Product Added successfully");
     }
      public boolean increment_stock(int id,int quantity){

        for(Product_Model p:l){
            if(p.getID()==id){
                int d=p.getQuantity()+quantity;
                p.setQuantity(d);
                return true;
            }
        }
        return false;

      }
      public boolean increment_stock(String name,int quantity){

        for(Product_Model p:l){
            if(p.getName().equals(name)){
                int d=p.getQuantity()+quantity;
                p.setQuantity(d);
                return true;
            }
        }
          return false;

      }

      public String decrement_stock(int id,int quantity){
        for(Product_Model p:l){
            if(p.getID()==id){
                if(p.getQuantity()<quantity) return "Stocks are less than the given quantity";
                int d=p.getQuantity()-quantity;
                p.setQuantity(d);
                return "Stocks decreased";
            }
        }
        return "No relevent product found";
      }
      public String decrement_stock(String name,int quantity){
        for(Product_Model p:l){
            if(p.getName().equals(name)){
                if(p.getQuantity()<quantity) return "Stocks are less than the given quantity";
                int d=p.getQuantity()-quantity;
                p.setQuantity(d);
                return "Stocks decreased";
            }
        }
        return "No relevent product found";
      }

      public  List<Product_Model> getProd(){
        return l;
      }




}
