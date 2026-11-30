package SystemDesign.DesignPrinciples.DRY_Principle;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class OrderBillingService_Without_DRY {

    public double processDeliveryOrder(String customerName, String customerEmail, List<Double> itemPrices, boolean isPremiumMember) {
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

        // Subtotal calculation
        double subtotal = 0.0;
        for (double price : itemPrices) {
            if (price < 0) {
                throw new IllegalArgumentException("Item price cannot be negative");
            }
            subtotal += price;
        }

        // Discount
        double discount = 0.0;
        if (isPremiumMember) {
            discount = subtotal * 0.15;
        } else if (subtotal > 500) {
            discount = subtotal * 0.05;
        }

        // Tax (5% GST) + Delivery Fee
        double discountedAmount = subtotal - discount;
        double tax = discountedAmount * 0.05;
        double deliveryFee = 40.0;
        double finalTotal = discountedAmount + tax + deliveryFee;

        // Receipt printing
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        System.out.println("=================================");
        System.out.println("ORDER TYPE: DELIVERY");
        System.out.println("TIME      : " + timestamp);
        System.out.println("CUSTOMER  : " + customerName + " (" + customerEmail + ")");
        System.out.println("SUBTOTAL  : ₹" + String.format("%.2f", subtotal));
        System.out.println("DISCOUNT  : -₹" + String.format("%.2f", discount));
        System.out.println("GST (5%)  : ₹" + String.format("%.2f", tax));
        System.out.println("DELIVERY  : ₹" + String.format("%.2f", deliveryFee));
        System.out.println("TOTAL     : ₹" + String.format("%.2f", finalTotal));
        System.out.println("=================================");

        return finalTotal;
    }

    public double processPickupOrder(String customerName, String customerEmail, List<Double> itemPrices, boolean isPremiumMember) {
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

        // Subtotal calculation
        double subtotal = 0.0;
        for (double price : itemPrices) {
            if (price < 0) {
                throw new IllegalArgumentException("Item price cannot be negative");
            }
            subtotal += price;
        }

        // Discount
        double discount = 0.0;
        if (isPremiumMember) {
            discount = subtotal * 0.15;
        } else if (subtotal > 500) {
            discount = subtotal * 0.05;
        }

        // Tax (5% GST) + Packaging Fee
        double discountedAmount = subtotal - discount;
        double tax = discountedAmount * 0.05;
        double packagingFee = 15.0;
        double finalTotal = discountedAmount + tax + packagingFee;

        // Receipt printing
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        System.out.println("=================================");
        System.out.println("ORDER TYPE: PICKUP");
        System.out.println("TIME      : " + timestamp);
        System.out.println("CUSTOMER  : " + customerName + " (" + customerEmail + ")");
        System.out.println("SUBTOTAL  : ₹" + String.format("%.2f", subtotal));
        System.out.println("DISCOUNT  : -₹" + String.format("%.2f", discount));
        System.out.println("GST (5%)  : ₹" + String.format("%.2f", tax));
        System.out.println("PACKAGING : ₹" + String.format("%.2f", packagingFee));
        System.out.println("TOTAL     : ₹" + String.format("%.2f", finalTotal));
        System.out.println("=================================");

        return finalTotal;
    }

    public double processDineInOrder(String customerName, String customerEmail, List<Double> itemPrices, boolean isPremiumMember) {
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

        // Subtotal calculation
        double subtotal = 0.0;
        for (double price : itemPrices) {
            if (price < 0) {
                throw new IllegalArgumentException("Item price cannot be negative");
            }
            subtotal += price;
        }

        // Discount
        double discount = 0.0;
        if (isPremiumMember) {
            discount = subtotal * 0.15;
        } else if (subtotal > 500) {
            discount = subtotal * 0.05;
        }

        // Tax (5% GST) + Service Charge (10% of discounted amount)
        double discountedAmount = subtotal - discount;
        double tax = discountedAmount * 0.05;
        double serviceCharge = discountedAmount * 0.10;
        double finalTotal = discountedAmount + tax + serviceCharge;

        // Receipt printing
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        System.out.println("=================================");
        System.out.println("ORDER TYPE: DINE-IN");
        System.out.println("TIME      : " + timestamp);
        System.out.println("CUSTOMER  : " + customerName + " (" + customerEmail + ")");
        System.out.println("SUBTOTAL  : ₹" + String.format("%.2f", subtotal));
        System.out.println("DISCOUNT  : -₹" + String.format("%.2f", discount));
        System.out.println("GST (5%)  : ₹" + String.format("%.2f", tax));
        System.out.println("SERVICE   : ₹" + String.format("%.2f", serviceCharge));
        System.out.println("TOTAL     : ₹" + String.format("%.2f", finalTotal));
        System.out.println("=================================");

        return finalTotal;
    }

}
