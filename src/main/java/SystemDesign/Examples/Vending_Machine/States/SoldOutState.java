package SystemDesign.Examples.Vending_Machine.States;

import SystemDesign.Examples.Vending_Machine.VendingMachine;

public class SoldOutState implements VendingState {

    @Override
    public VendingState insertCoin(VendingMachine machine, int coin) {
        return null;
    }

    @Override
    public VendingState selectItem(VendingMachine machine) {
        return null;
    }

    @Override
    public VendingState dispense(VendingMachine machine) {
        return null;
    }

    @Override
    public VendingState returnCoin(VendingMachine machine) {
        return null;
    }

    @Override
    public VendingState refill(VendingMachine machine, int quantity) {
        machine.setItemCount(quantity);
        return this;
    }
    @Override
    public String getCurrentStateName(VendingMachine machine) {
        return "Sold Out State";
    }

}
