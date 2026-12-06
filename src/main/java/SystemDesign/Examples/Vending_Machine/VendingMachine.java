package SystemDesign.Examples.Vending_Machine;

import SystemDesign.Examples.Vending_Machine.States.*;

public class VendingMachine {

    private VendingState currentState;
    private int itemCount;
    private int itemPrice;
    private int insertedCoins;

    private final VendingState noCoinState;
    private final VendingState hasCoinState;
    private final VendingState dispenseState;
    private final VendingState soldOutState;


    public VendingMachine(int itemCount, int itemPrice) {
        if (itemCount < 0 || itemPrice <= 0) {
            throw new IllegalArgumentException("Invalid initial item count or price!");
        }

        this.itemCount = itemCount;
        this.itemPrice = itemPrice;
        insertedCoins = 0;

        // states
        this.noCoinState = new NoCoinState();
        this.hasCoinState = new HasCoinState();
        this.dispenseState = new DispenseState();
        this.soldOutState = new SoldOutState();


        // current State
        currentState = (itemCount > 0) ? this.noCoinState : this.soldOutState;
    }

    public VendingState getCurrentState() {
        return currentState;
    }

    public int getItemCount() {
        return itemCount;
    }
    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }
    public void decrementItemCount() {
        this.itemCount--;
    }
    public void addItems(int itemCount) {
        this.itemCount += itemCount;
    }

    public int getItemPrice() {
        return itemPrice;
    }

    public int getInsertedCoins() {
        return insertedCoins;
    }

    public void setInsertedCoins(int insertedCoins) {
        this.insertedCoins = insertedCoins;
    }

    public VendingState getNoCoinState() {
        return noCoinState;
    }

    public VendingState getHasCoinState() {
        return hasCoinState;
    }

    public VendingState getDispenseState() {
        return dispenseState;
    }

    public VendingState getSoldOutState() {
        return soldOutState;
    }

    public void setItemPrice(int itemPrice) {
        this.itemPrice = itemPrice;
    }

    public void addCoins(int coins) {
        this.insertedCoins += coins;
    }


    // methods
    public void insertCoin(int coinVal) {
        currentState = currentState.insertCoin(this, coinVal);
    }

    public void selectItem() {
        currentState = currentState.selectItem(this);
    }

    public void dispense() {
        currentState = currentState.dispense(this);
    }

    public void returnCoin() {
        currentState = currentState.returnCoin(this);
    }

    public void refill(int quantity) {
        currentState = currentState.refill(this, quantity);
    }

    public String getCurrentStateName() {
        return currentState.getCurrentStateName();
    }

    public void printStatus() {
        System.out.println("---- Vending Machine Status ----");
        System.out.println("Items Remaining : " + this.itemCount);
        System.out.println("Inserted coins : " + this.insertedCoins);
        System.out.println("Current State : " + currentState.getCurrentStateName());
    }

}
