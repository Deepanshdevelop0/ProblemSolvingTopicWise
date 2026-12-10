package SystemDesign.Examples.Vending_Machine_Full_Fledged.models;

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

    public int getQuantity() {
        return quantity;
    }
}
