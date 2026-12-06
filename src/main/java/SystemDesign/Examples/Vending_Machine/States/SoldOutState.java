package SystemDesign.Examples.Vending_Machine.States;

import SystemDesign.Examples.Vending_Machine.VendingMachine;

public class SoldOutState implements VendingState {

    @Override
    public VendingState insertCoin(VendingMachine machine, int coin) {
        System.out.println("Items sold out! Returning coins : Rs." + coin);
        return machine.getSoldOutState();
    }

    @Override
    public VendingState selectItem(VendingMachine machine) {
        System.out.println("Items sold out!");
        return machine.getSoldOutState();
    }

    @Override
    public VendingState dispense(VendingMachine machine) {
        System.out.println("Items sold out!");
        return machine.getSoldOutState();
    }

    @Override
    public VendingState returnCoin(VendingMachine machine) {
        System.out.println("Items sold out, No coins inserted!");
        return machine.getSoldOutState();
    }

    @Override
    public VendingState refill(VendingMachine machine, int quantity) {
        if (quantity <= 0) {
            System.out.println("Cant refill quantity less than 1!");
            return machine.getSoldOutState();
        }
        System.out.println("Refilling items!");
        machine.addItems(quantity);
        return machine.getNoCoinState();
    }
    @Override
    public String getCurrentStateName() {
        return "Sold Out State";
    }

}
