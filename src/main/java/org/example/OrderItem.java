package org.example;

public class OrderItem {
    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null.");
        }
        if (quantity <1 || quantity>50) {
            throw new IllegalArgumentException("Quantity must be between 1 and 50 ");
        }

        this.product = product;
        this.quantity = quantity;
    }
    public double getTotal(){
       return  product.calculateItemTotal(quantity);
    }
    public void increaseQuantity(int extra){
        if (extra < 1 || quantity + extra > 50) {
            throw new IllegalArgumentException("Invalid quantity,TQuantity must be between 1 and 50.");
        }
        quantity+=extra;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}
