package SystemDesign.Examples.Vending_Machine.States;

import SystemDesign.Examples.Vending_Machine.VendingMachine;

public class NoCoinState implements VendingState {



    @Override
    public VendingState insertCoin(VendingMachine machine, int coin) {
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
        machine.setItemCount(quantity);
        System.out.println("Items refilled!");
        return machine.getNoCoinState();
    }

    @Override
    public String getCurrentStateName(VendingMachine machine) {
        return "No Coin State";
    }

}
