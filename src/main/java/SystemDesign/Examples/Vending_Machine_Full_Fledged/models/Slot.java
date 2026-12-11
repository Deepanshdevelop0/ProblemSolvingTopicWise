package SystemDesign.Examples.Vending_Machine_Full_Fledged.models;

import SystemDesign.Examples.Vending_Machine_Full_Fledged.Exceptions.OutOfStockException;

public class Slot {

    private String slotCode;
    private Product product;
    private int quantity;


    public Slot(String slotCode, Product product, int quantity) {
        this.slotCode = slotCode;
        this.product = product;
        this.quantity = quantity;
    }

    public String getSlotCode() {
        return slotCode;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void decrementQuantity() {
        if (quantity <= 0) {
            throw new OutOfStockException("Slot " + slotCode + " is out of stock!");
        }
        quantity--;
    }

    public void addQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0!");
        }
        this.quantity += quantity;
    }

}
