package SystemDesign.Examples.Vending_Machine_Full_Fledged.models;

public class Product {

    private String name;
    private int price;
    private String code;

    public Product(String name, int price, String code) {
        this.name = name;
        this.price = price;
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public String getCode() {
        return code;
    }
}
