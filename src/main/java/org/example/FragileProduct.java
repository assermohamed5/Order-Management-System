package org.example;

public class FragileProduct extends Product{
    private double packagingFee;

    public FragileProduct(String id, String name, double basePrice,double packagingFee) {
        super(id, name, basePrice);

        if(packagingFee>=0) {
            this.packagingFee = packagingFee;
        }else {
            throw new IllegalArgumentException("Packaging fee cannot be negative");
        }
    }
    @Override
    public double calculateItemTotal(int quantity) {
        quantityCheck(quantity);

        return (getBasePrice()+packagingFee)*quantity;
    }
    public String getPricingNote() {

        return String.format("+ %.2f packaging fee per unit", packagingFee);

    }



}
