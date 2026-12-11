package com.sanjaikumar;

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
      try(BufferedWriter bw=new BufferedWriter(new FileWriter("AllOrders.txt"))){
          for(Orders or:list){
              List<OrderItem> l1=or.getlist();
              for(OrderItem o:l1){
                    String order=or.getId()+"|"+o.getProductId()+"|"+o.getPname()+"|"+o.getPrice()+"|"+o.getQuantity()+"|"+or.getStatus();
                    bw.write(order);
                    bw.newLine();
              }
          }
      }
      catch(Exception e){
          System.out.println("Message: "+e.getMessage());
      }
    }

    public List<Orders> order_load() {
        Map<Integer, Orders> map = new LinkedHashMap<>();
        File f = new File("AllOrders.txt");
        if (!f.exists()) return new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                try {
                    String[] ar = line.split("\\|");
                    int oid = Integer.parseInt(ar[0].trim());
                    int pid = Integer.parseInt(ar[1].trim());
                    String name = ar[2].trim();
                    double price = Double.parseDouble(ar[3].trim());
                    int qty = Integer.parseInt(ar[4].trim());
                    OrderStatus st = OrderStatus.valueOf(ar[5].trim());

                    Orders o = map.get(oid);
                    if (o == null) {                       // first line of this order
                        o = new Orders(oid, st);
                        map.put(oid, o);
                    }
                    o.add_order(new OrderItem(pid, qty, price, name));
                } catch (Exception e) {
                    System.out.println("Skipping bad line: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Message: " + e.getMessage());
        }
//        List<Orders> list=();
        return new ArrayList<>(map.values());
    }
}
