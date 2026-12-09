package com.sanjaikumar;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.util.ArrayList;

public class Inventory {
    private List<Product_Model>l;
    private int low;

//    public Inventory(){
//        l=new ArrayList<>();
//    }

    public Inventory(List<Product_Model> list){
        this.l=list;
    }


    public void set_threshold(int n){
        this.low=n;
    }

     public void add_product(Product_Model p){
        l.add(p);
        System.out.println("Product Added successfully");
     }

      public boolean increment_stock(int id,int quantity){

        for(Product_Model p:l){
            if(p.getID()==id){
                p.Increase_Quantity(quantity);
                return true;
            }
        }
        return false;

      }
      public boolean increment_stock(String name,int quantity){

        for(Product_Model p:l){
            if(p.getName().equals(name)){
                p.Increase_Quantity(quantity);
                return true;
            }
        }
          return false;

      }

      public String decrement_stock(int id,int quantity){
        for(Product_Model p:l){
            if(p.getID()==id){
               if(p.Decrease_Quantity(quantity))
                return "Stocks decreased";
               else return "Stocks left are less than the given quantity";
            }
        }
        return "No relevent product found";
      }
      public String decrement_stock(String name,int quantity){
        for(Product_Model p:l){
            if(p.getName().equals(name)){
                if(p.Decrease_Quantity(quantity))
                    return "Stocks decreased";
                else return "Stocks left are less than the given quantity";

            }
        }
        return "No relevent product found";
      }

      public  List<Product_Model> getProd(){
        return l;
      }

      public Product_Model Search(String name){
        for(Product_Model p:l){
            if(p.getName().equals(name)){
                return p;
            }
        }
        return null;
      }

      public int Search(int id){
        for(Product_Model p:l){
            if(p.getID()==id) return p.getQuantity();
        }
        return -1;
      }

      public List<Product_Model> low_stock(){
        List<Product_Model> list=new ArrayList<>();
        for(Product_Model p:l){
            if(p.getQuantity()<=low) list.add(p);
        }
        return list;
      }

      public void save(FileStorage file){
        file.prod_add(l);
      }




}
