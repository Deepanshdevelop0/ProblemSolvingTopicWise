package SystemDesign.Examples.Vending_Machine.States;

import SystemDesign.Examples.Vending_Machine.VendingMachine;

public class NoCoinState implements VendingState {


    @Override
    public VendingState insertCoin(VendingMachine machine, int coin) {
        if (coin <= 0) {
            System.out.println("Coin value must be greater than 0");
            return machine.getNoCoinState();
        }
        machine.setInsertedCoins(coin);
        System.out.println("Coin inserted, current balance : Rs." + machine.getInsertedCoins());
        return machine.getHasCoinState();
    }

    @Override
    public VendingState selectItem(VendingMachine machine) {
        System.out.println("Please insert coin first!");
        return machine.getNoCoinState();
    }

    @Override
    public VendingState dispense(VendingMachine machine) {
        System.out.println("Please insert coin and select item first!");
        return machine.getNoCoinState();
    }

    @Override
    public VendingState returnCoin(VendingMachine machine) {
        System.out.println("No coins to return!");
        return machine.getNoCoinState();
    }

    @Override
    public VendingState refill(VendingMachine machine, int quantity) {
        if (quantity <= 0) {
            System.out.println("Cant refill quantity less than 1!");
            return machine.getNoCoinState();
        }
        machine.addItems(quantity);
        System.out.println("Items refilled!");
        return machine.getNoCoinState();
    }

    @Override
    public String getCurrentStateName() {
        return "No Coin State";
    }

}
