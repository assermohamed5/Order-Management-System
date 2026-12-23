package org.example;

import java.util.Scanner;

public class Main {
    private static void printMenu() {
        System.out.println("===== ShopEase Order Manager =====");
        System.out.println("1. View products");
        System.out.println("2. Create new order");
        System.out.println("3. Add product to order");
        System.out.println("4. Remove product from order");
        System.out.println("5. View order details");
        System.out.println("6. Pay for order");
        System.out.println("7. Ship order");
        System.out.println("8. Mark order as delivered");
        System.out.println("9. Cancel order");
        System.out.println("10. View all orders");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Store store = new Store();

        int choice;

        do {
            printMenu();

            if (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a valid number.");
                scanner.nextLine();
                choice = -1;
                continue;

            }
            choice = scanner.nextInt();
            scanner.nextLine();
            try {
                switch (choice) {
                    case 1 -> {
                        System.out.println("--- Product Catalog ---");
                        System.out.printf("%-5s%-18s%-9s%s%n", "ID", "Name", "Price", "Pricing");
                        for (Product p : store.getCatalog()) {
                            System.out.printf("%-5s%-18s%6.2f  %s%n", p.getId(), p.getName(), p.getBasePrice(), p.getPricingNote());

                        }
                    }
                    case 2 -> {
                        System.out.println("Please Enter Customer Name: ");
                        String name = scanner.nextLine();

                        if (name.isBlank()) {
                            System.out.println("Error: Customer name cannot be empty, no order created ");
                        } else {
                            Order order = store.createOrder(name);
                            System.out.println("Order " + order.getOrderId() + " created for "
                                    + order.getCustomerName() + ". Status: " + order.getStatus());
                        }

                    }
                    case 3 -> {
                        System.out.print("Order ID: ");
                        Order order = store.findOrder(scanner.nextLine());

                        System.out.print("Product ID: ");
                        Product product = store.findProduct(scanner.nextLine());

                        System.out.print("Quantity: ");
                        if (!scanner.hasNextInt()) {
                            System.out.println("Error: Please enter a valid number.");
                            scanner.nextLine();
                            break;
                        }
                        int quantity = scanner.nextInt();
                        scanner.nextLine();

                        OrderItem item = order.addItem(product, quantity);
                        System.out.printf("Added %d x %s to %s. Now: quantity %d, line total %.2f%n",
                                quantity, product.getName(), order.getOrderId(),
                                item.getQuantity(), item.getTotal());

                    }
                    case 4 -> {
                        System.out.println("Please choose what u want to be removed  ");
                        System.out.print("Order ID: ");
                        Order order = store.findOrder(scanner.nextLine());

                        System.out.print("Product ID: ");
                        Product product = store.findProduct(scanner.nextLine());

                        order.removeItem(product.getId());
                        System.out.printf("Removed %s from %s. New total: %.2f%n",
                                product.getId(), order.getOrderId(), order.calculateTotal());
                    }
                    case 5 -> {
                        System.out.print("Order ID: ");
                        Order order = store.findOrder(scanner.nextLine());
                        System.out.println("-------------------------------------");

                        System.out.println("Order: " + order.getOrderId() + "  Customer: " + order.getCustomerName());
                        System.out.println("Status: " + order.getStatus() + " (" + order.getStatus().getLabel() + ")");
                        System.out.println("-------------------------------------");

                        if (order.getItems().isEmpty()) {
                            System.out.println("(no items yet)");
                        } else {
                            int number = 1;
                            for (OrderItem item : order.getItems()) {
                                System.out.printf("%d  %s  %d  %.2f%n", number,
                                        item.getProduct().getName(), item.getQuantity(), item.getTotal());
                                number++;
                            }
                        }
                        System.out.printf("Order Total: %.2f%n", order.calculateTotal());

                        if (!order.getPaymentMethodName().isEmpty()) {
                            System.out.println("Paid with: " + order.getPaymentMethodName());
                            System.out.printf("Fee: %.2f | Amount charged: %.2f%n",
                                    order.getPaymentFee(), order.getAmountPaid());
                        }
                    }
                    case 6 -> {
                        System.out.print("Order ID: ");
                        Order order = store.findOrder(scanner.nextLine());
                        System.out.printf("Order total: %.2f%n", order.calculateTotal());

                        System.out.println("Payment method: 1. Cash on Delivery  2. Card  3. Wallet");
                        System.out.print("Choose method: ");
                        if (!scanner.hasNextInt()) {
                            System.out.println("Error: Please enter a valid number.");
                            scanner.nextLine();
                            break;
                        }
                        int methodChoice = scanner.nextInt();
                        scanner.nextLine();

                        PaymentMethod method = null;

                        switch (methodChoice) {
                            case 1 -> method = new CashOnDelivery();
                            case 2 -> {
                                System.out.print("Card holder name: ");
                                String holder = scanner.nextLine();
                                System.out.print("Card number: ");
                                String cardNumber = scanner.nextLine();
                                System.out.print("Available limit: ");
                                if (scanner.hasNextDouble()) {
                                    double limit = scanner.nextDouble();
                                    scanner.nextLine();
                                    method = new CardPayment(holder, cardNumber, limit);
                                } else {
                                    System.out.println("Error: Please enter a valid number.");
                                    scanner.nextLine();
                                }
                            }
                            case 3 -> {
                                System.out.print("Phone number: ");
                                String phone = scanner.nextLine();
                                System.out.print("Balance: ");
                                if (scanner.hasNextDouble()) {
                                    double balance = scanner.nextDouble();
                                    scanner.nextLine();
                                    method = new WalletPayment(phone, balance);
                                } else {
                                    System.out.println("Error: Please enter a valid number.");
                                    scanner.nextLine();
                                }
                            }
                            default ->
                                    System.out.println("Error: Invalid option. Please choose a number from the menu.");
                        }

                        if (method == null) {
                            break; // something was wrong, go back to the menu
                        }

                        if (order.pay(method)) {
                            System.out.println("Payment successful with " + method.getName() + ".");
                            System.out.printf("Order total: %.2f | Fee: %.2f | Amount charged: %.2f%n",
                                    order.calculateTotal(), order.getPaymentFee(), order.getAmountPaid());
                            System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
                        } else {
                            System.out.println("Payment declined by " + method.getName() + ". Order "
                                    + order.getOrderId() + " is still PENDING.");
                        }
                    }
                    case 7 -> {
                        System.out.print("Order ID: ");
                        Order order = store.findOrder(scanner.nextLine());
                        order.ship();
                        System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus());
                    }
                    case 8 -> {
                        System.out.print("Order ID: ");
                        Order order = store.findOrder(scanner.nextLine());
                        order.deliver();
                        System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
                    }
                    case 9 -> {
                        System.out.print("Order ID: ");
                        Order order = store.findOrder(scanner.nextLine());
                        double refund = order.cancel();
                        System.out.println("Order " + order.getOrderId() + " is now CANCELLED.");

                        if (refund > 0) {
                            System.out.printf("Refund: %.2f (the payment fee of %.2f is not refunded)%n",
                                    refund, order.getPaymentFee());
                        } else {
                            System.out.println("No refund is needed.");
                        }
                    }
                    case 10 -> {
                        if (store.getAllOrders().isEmpty()) {
                            System.out.println("No orders yet.");
                        } else {
                            System.out.println("--- All Orders ---");
                            for (Order order : store.getAllOrders()) {
                                System.out.printf("%s  %s  %d  %.2f  %s%n", order.getOrderId(),
                                        order.getCustomerName(), order.getItems().size(),
                                        order.calculateTotal(), order.getStatus());
                            }
                        }
                    }
                    case 0 -> {
                        System.out.println("Goodbye Thanks For Choosing Us !");
                    }
                    default -> {
                        System.out.println("Error: Invalid option. Please choose a number from the menu.");
                    }

                }
            }catch (IllegalArgumentException | IllegalStateException e){
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 0);
        scanner.close();
    }
}