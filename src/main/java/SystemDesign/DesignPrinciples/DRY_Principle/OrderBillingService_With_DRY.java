package SystemDesign.DesignPrinciples.DRY_Principle;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class OrderBillingService_With_DRY {

    private static final double PREMIUM_DISCOUNT_RATE = 0.15;
    private static final double STANDARD_DISCOUNT_RATE = 0.05;
    private static final double TAX_RATE = 0.05;
    private static final double DELIVERY_FEE = 40.0;
    private static final double PICKUP_FEE = 15.0;
    private static final double DINEIN_FEE_RATE = 0.10;
    private static final double SUBTOTAL_DISCOUNT_THRESHOLD = 500;


    public enum OrderType {
        DELIVERY("DELIVERY"), PICKUP("PACKAGING"), DINEIN("SERVICE");

        private final String feeLabel;

        OrderType(String feeLabel) {
            this.feeLabel = feeLabel;
        }

        public String getFeeLabel() {
            return this.feeLabel;
        }
    }

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");


    public double processOrder(String customerName, String customerEmail, List<Double> itemPrices, boolean isPremiumMember, OrderType orderType) {

        validateInput(customerName, customerEmail, itemPrices, orderType);

        // Subtotal calculation
        double subtotal = calculateSubtotal(itemPrices);
        double discount = calculateDiscount(subtotal, isPremiumMember);
        double discountedAmount = subtotal - discount;
        double tax = discountedAmount * TAX_RATE;
        double finalTotal = discountedAmount + tax;

        String feeType = orderType.feeLabel;
        double feeAmount = getFeeAmount(orderType, discountedAmount);
        finalTotal += feeAmount;

        printReceipt(orderType, customerName, customerEmail, subtotal, discount, tax, feeType, feeAmount, finalTotal);

        return finalTotal;
    }

    private double calculateSubtotal(List<Double> itemPrices) {

        double subtotal = 0.0;
        for (double price : itemPrices) {
            if (price < 0) {
                throw new IllegalArgumentException("Item price cannot be negative");
            }
            subtotal += price;
        }

        return subtotal;
    }

    private double calculateDiscount(double subtotal, boolean isPremiumMember) {

        double discount = 0.0;
        if (isPremiumMember) {
            discount = subtotal * PREMIUM_DISCOUNT_RATE;
        } else if (subtotal > SUBTOTAL_DISCOUNT_THRESHOLD) {
            discount = subtotal * STANDARD_DISCOUNT_RATE;
        }
        return discount;
    }

    private void validateInput(String customerName, String customerEmail, List<Double> itemPrices, OrderType orderType) {
        // Validation
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty");
        }
        if (customerEmail == null || !customerEmail.contains("@")) {
            throw new IllegalArgumentException("Invalid customer email");
        }
        if (itemPrices == null || itemPrices.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }
        if (orderType == null) {
            throw new IllegalArgumentException("Order must be of following types : DELIVERY, PICKUP, DINEIN");
        }
    }

    private double getFeeAmount(OrderType orderType, double discountedAmount) {

        switch (orderType) {

            case DELIVERY -> {
                return DELIVERY_FEE;
            }
            case PICKUP -> {
                return PICKUP_FEE;
            }
            case DINEIN -> {
                return (discountedAmount * DINEIN_FEE_RATE);
            }
            default -> throw new IllegalArgumentException("Invalid Order Type to get fee amount!");
        }
    }

    private void printReceipt(OrderType orderType, String customerName, String customerEmail, double subtotal,
                              double discount, double tax, String feeType, double feeAmount, double finalTotal) {
        // Receipt printing
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("=================================");
        System.out.println("ORDER TYPE: " + orderType);
        System.out.println("TIME      : " + timestamp);
        System.out.println("CUSTOMER  : " + customerName + " (" + customerEmail + ")");
        System.out.println("SUBTOTAL  : " + formatAmount(subtotal));
        System.out.println("DISCOUNT  : -" + formatAmount(discount));
        System.out.println("GST (" + (int) TAX_RATE * 100 + "%)  : " + formatAmount(tax));
        System.out.println(feeType + " : " + formatAmount(feeAmount));
        System.out.println("TOTAL     : " + formatAmount(finalTotal));
        System.out.println("=================================");

    }

    private String formatAmount(double amount) {
        return "₹" + String.format("%.2f", amount);
    }

}
