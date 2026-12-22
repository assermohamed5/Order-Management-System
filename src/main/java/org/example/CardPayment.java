package org.example;

public class CardPayment implements PaymentMethod {

    private final String cardHolderName;
    private final String cardNumber;
    private  double availableLimit;

    public CardPayment(String cardHolderName, String cardNumber, double availableLimit) {
        if (cardHolderName == null || cardHolderName.isBlank()) {
            throw new IllegalArgumentException("CardHolderName must not be blank.");
        }
        if (cardNumber == null || !cardNumber.matches("[0-9]{16}")) {
            throw new IllegalArgumentException("cardNumber must be exactly 16 digits.");
        }

        if (availableLimit <= 0) {
            throw new IllegalArgumentException("availableLimit must be greater than 0");
        }

        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this.availableLimit = availableLimit;
    }

    @Override
    public String getName() {
        return "Card ending "+ cardNumber.substring(12);
    }

    @Override
    public double calculateFee(double orderTotal) {
        if (orderTotal < 0) {
            throw new IllegalArgumentException("orderTotal cannot be negative.");
        }
        return orderTotal*0.02 ;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || amount > availableLimit) {
            return false;
        }
        availableLimit -= amount;
        return true;

    }
}
