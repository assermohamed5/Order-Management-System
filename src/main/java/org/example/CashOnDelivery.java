package org.example;

public class CashOnDelivery implements PaymentMethod {

    @Override
    public String getName() {
        return "Cash on Delivery";
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 25.00;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <=0){
            return false;
        }
        if(amount <=5000)
            return true;
        return false;
    }

}
