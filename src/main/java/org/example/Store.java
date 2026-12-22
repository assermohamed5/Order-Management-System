package org.example;

import java.util.ArrayList;
import java.util.List;

public class Store {
    private List<Product> catalog;
    private List<Order> orders;
    private int nextOrderNumber;

    public Store() {
        this.catalog=new ArrayList<>();
        this.orders=new ArrayList<>();
        this.nextOrderNumber=1001;
        loadCatalog();
    }


    private void loadCatalog() {
        catalog.add(new RegularProduct("P1", "Wireless Mouse", 350.00));
        catalog.add(new BulkProduct("P2", "USB-C Cable", 120.00, 5, 10));
        catalog.add(new FragileProduct("P3", "Glass Vase", 480.00, 30.00));
        catalog.add(new BulkProduct("P4", "Notebook A5", 45.00, 10, 15));
        catalog.add(new RegularProduct("P5", "Desk Lamp", 900.00));
        catalog.add(new FragileProduct("P6", "Ceramic Mug Set", 260.00, 20.00));
    }

    public List<Product> getCatalog(){
       return  List.copyOf(catalog);
    }

    public Product findProduct(String productId){
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product not found: " + productId);
        }

        String targetId = productId.trim();
        for(Product product :catalog){
            if(product.getId().equalsIgnoreCase(targetId)){
                return product;
            }
        }
        throw new IllegalArgumentException("Product not found: " + targetId);
    }

    public Order createOrder(String customerName){
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("customerName not found: " + customerName);
        }
        String orderId = "ORD-" + nextOrderNumber;
        Order order = new Order(orderId, customerName);
        orders.add(order);
        nextOrderNumber++;
        return order;

    }
    public Order findOrder(String orderId){
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("order not found: " + orderId);
        }
        String targetId = orderId.trim();
        for (Order order :orders){
            if(order.getOrderId().equalsIgnoreCase(targetId))
                return order;
        }
        throw new IllegalArgumentException("order not found: " + targetId);
    }
    public List<Order> getAllOrders(){
        return  List.copyOf(orders);
    }
}
