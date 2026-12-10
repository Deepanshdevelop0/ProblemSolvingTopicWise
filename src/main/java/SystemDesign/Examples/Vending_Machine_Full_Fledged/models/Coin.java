package SystemDesign.Examples.Vending_Machine_Full_Fledged.models;

public enum Coin {

    ONE(1),
    TWO(2),
    FIVE(5),
    TEN(10);

    private final int value;

    Coin(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }
}
