package org.example;

public class BulkProduct extends Product{
    private int bulkThreshold;
    private double discountPercent;


    public BulkProduct(String id, String name, double basePrice,int bulkThreshold,double discountPercent) {
        super(id, name, basePrice);
        if(bulkThreshold>=2){
        this.bulkThreshold=bulkThreshold;
        } else {
            throw new IllegalArgumentException("Bulk threshold must be at least 2");
        }
        if (discountPercent>0 && discountPercent<=50){
        this.discountPercent=discountPercent;
        } else {
            throw new IllegalArgumentException("Discount must be greater than 0 and at most 50");
        }
    }

    @Override
    public double calculateItemTotal(int quantity) {
        quantityCheck(quantity);
        double total= getBasePrice()*quantity;
        if (quantity>=bulkThreshold){
        return total-(total * (discountPercent/100));}
        return total;
    }

    @Override
    public String getPricingNote() {
        return String.format("%.0f%% off when buying %d or more", discountPercent, bulkThreshold);
    }
}
