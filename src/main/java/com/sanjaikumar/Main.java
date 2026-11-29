package com.sanjaikumar;
import java.util.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
               //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner s=new Scanner(System.in);
        Inventory rep=new Inventory();
        while(true){
            System.out.println("1.LIST PRODUCTS");
            System.out.println("2.ADD PRODUCT");
            System.out.println("3.INCREASE STOCK");
            System.out.println("4.DECREASE STOCK");
            System.out.println("5.EXIT");
            System.out.print("ENTER YOUR CHOICE: ");
            int ch=s.nextInt();
            if(ch==1){
                System.out.println("NAME    |    ID    |    PRICE    |    QUANTITY AVAILABLE");
                List<Product_Model> list=rep.getProd();
                for(Product_Model p:list){
                    System.out.println(p.getName()+"    |    "+p.getID()+"    |    "+p.getPrice()+"    |    "+p.getQuantity());
                }
            }
            else if(ch==2){
                System.out.println("Enter the details");
            }
            else if(ch==3){
                System.out.println("Enter name or id of the product");

            }
            else if(ch==4){
                System.out.println("Enter name or id of the product");

            }
            else break;
        }
    }
}