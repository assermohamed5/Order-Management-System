package org.example;

public class WalletPayment implements PaymentMethod {
    private String phoneNumber;
    private double balance;

    public WalletPayment(String phoneNumber, double balance) {
        if (phoneNumber == null || !phoneNumber.matches("[0-9]{11}") ||!phoneNumber.startsWith("01") ) {
            throw new IllegalArgumentException("PhoneNumber must be exactly 11 digits starting with 01");
        }
        if (balance<0){
            throw new IllegalArgumentException("balance must be bigger than or equal 0");
        }
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    @Override
    public String getName() {
        return "Wallet "+ phoneNumber;
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 0.0;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }
}
