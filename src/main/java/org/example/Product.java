package org.example;

public abstract class Product {
    private final String id;
    private final String name;
    private final double basePrice;


    public Product(String id, String name, double basePrice) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id must not be blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank.");
        } if (basePrice<=0) {
            throw new IllegalArgumentException("Base Price must be greater than 0");
        }

        this.id = id;
        this.name = name;
        this.basePrice = basePrice;

    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    protected void quantityCheck(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
    }



    public abstract double calculateItemTotal(int quantity);
    public abstract String getPricingNote();



}
