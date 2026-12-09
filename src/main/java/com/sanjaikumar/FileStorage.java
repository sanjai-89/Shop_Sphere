package com.sanjaikumar;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {

    public FileStorage(){}

    public void prod_add(List<Product_Model> l){
        try(BufferedWriter bw=new BufferedWriter(new FileWriter("Products.txt"))){
            for(Product_Model p:l){
                String product=p.getName()+"|"+p.getID()+"|"+p.getPrice()+"|"+p.getQuantity();
                bw.write(product);
                bw.newLine();
            }
        }
        catch(IOException e){
            System.out.println("Problems: "+e.getMessage());
        }
    }

    public List<Product_Model> prod_load(){
        List<Product_Model>l=new ArrayList<>();
        File f=new File("Products.txt");
        if(!f.exists()) return l;
        try(BufferedReader br=new BufferedReader(new FileReader("Products.txt"))){
            String line;
            while((line=br.readLine())!=null){
                if(line.isBlank()) continue;
                try{
                    String ar[]=line.split("\\|");
                    l.add(new Product_Model(ar[0].trim(),Integer.parseInt(ar[1].trim()),Double.parseDouble(ar[2].trim()),Integer.parseInt(ar[3].trim())));
                }
                catch(Exception e){
                    System.out.println("Skipping bad lines");
                }
            }
        }
        catch(IOException e){
            System.out.println("Message: "+e.getMessage());
        }
        return l;
    }

    public void order_add(List<Orders> list){

    }
}
