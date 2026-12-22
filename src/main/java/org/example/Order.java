package org.example;


import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String orderId;
    private final String customerName;
    private List<OrderItem> items;
    private OrderStatus status;
    private String paymentMethodName;
    private double paymentFee;
    private double amountPaid;

    public Order(String orderId, String customerName) {

        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("CustomerName must not be blank.");
        }
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("orderId must not be blank.");
        }
        this.orderId = orderId;
        this.customerName = customerName.trim();
        this.items = new ArrayList<>();
        this.status = OrderStatus.PENDING;
        this.paymentMethodName = "";
        this.paymentFee = 0.0;
        this.amountPaid = 0.0;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public double getPaymentFee() {
        return paymentFee;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public List<OrderItem> getItems() {
        return List.copyOf(items);
    }

    public OrderItem addItem(Product product, int quantity) {
        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException("Items can only be changed while the order is PENDING. Current status: " + status);
        }
        if (product == null) {
            throw new IllegalArgumentException("product must not be null.");
        }
        if (quantity < 1 || quantity > 50) {
            throw new IllegalArgumentException("quantity must  be between 1 and 50.");
        }
        for (OrderItem existing : items) {
            if (existing.getProduct().getId().equalsIgnoreCase(product.getId())) {
                existing.increaseQuantity(quantity);
                return existing;
            }
        }
        OrderItem created = new OrderItem(product, quantity);
        items.add(created);
        return created;
    }

    public void removeItem(String productId) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("productId must not be blank.");
        }

        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException("Items can only be changed while the order is PENDING. Current status: " + status.getLabel());
        }

        String targetId = productId.trim();
        for (OrderItem existingID : items) {
            if (existingID.getProduct().getId().equalsIgnoreCase(targetId)) {
                items.remove(existingID);
                return;
            }
        }
        throw new IllegalArgumentException("Product " + productId.trim() + " is not in order " + orderId + ".");
    }


    public double calculateTotal() {
        double total = 0.0;
        for (OrderItem item : items) {
            total += item.getTotal();
        }
        return total;
    }

    public boolean pay(PaymentMethod method) {
        if (method == null) {
            throw new IllegalArgumentException("method must not be null.");
        }
        if (!status.canMoveTo(OrderStatus.PAID)) {
            throw new IllegalStateException("Cannot move order " + orderId + " from " + status + " to PAID.");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalStateException("Cannot pay for an empty order.");
        }
        double fee = method.calculateFee(calculateTotal());
        double totalAmount = fee + calculateTotal();
        boolean paid = method.pay(totalAmount);
        if (!paid) {
            return false;
        }
        this.paymentFee = fee;
        this.amountPaid = totalAmount;
        this.paymentMethodName = method.getName();

        status = OrderStatus.PAID;
        return true;
    }

    public void ship() {
        if (!status.canMoveTo(OrderStatus.SHIPPED)) {
            throw new IllegalStateException("Cannot move order " + orderId + " from " + status + " to SHIPPED.");
        }

        status = OrderStatus.SHIPPED;

    }

    public void deliver() {
        if (!status.canMoveTo(OrderStatus.DELIVERED)) {
            throw new IllegalStateException("Cannot move order " + orderId + " from " + status + " to DELIVERED.");
        }
        status = OrderStatus.DELIVERED;
    }

    public double cancel() {
        if (!status.canMoveTo(OrderStatus.CANCELLED)) {
            throw new IllegalStateException("Cannot move order " + orderId + " from " + status + " to CANCELLED.");
        }
        if (status == OrderStatus.PENDING) {
            status = OrderStatus.CANCELLED;
            return 0.00;
        }
        if (status == OrderStatus.PAID) {
            status = OrderStatus.CANCELLED;
            return calculateTotal();
        }
        throw new IllegalStateException("Unexpected order status: " + status);
    }
}
