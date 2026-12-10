package com.sanjaikumar;
import java.util.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
               //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Welcome to Shop Sphere");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

        Scanner s=new Scanner(System.in);
        System.out.println("Login as: ");
        System.out.println();
        while(true){
        System.out.println("1.Merchant");
        System.out.println("2.Customer");
        System.out.println("3.Exit");
        System.out.println("Enter your role: ");
        int user=s.nextInt();
        Controller c=new Controller(s,user);
        if(user>2) break;
        c.choice();

    }
}}