package SystemDesign.Examples.Vending_Machine.States;

import SystemDesign.Examples.Vending_Machine.VendingMachine;

public class DispenseState implements VendingState {

    @Override
    public VendingState insertCoin(VendingMachine machine, int coin) {
        System.out.println("Cannot insert coin while dispensing item! Returning coins: Rs." + coin);
        return machine.getDispenseState();
    }

    @Override
    public VendingState selectItem(VendingMachine machine) {
        System.out.println("Item already selected and dispensing!");
        return machine.getDispenseState();
    }

    @Override
    public VendingState dispense(VendingMachine machine) {
        machine.decrementItemCount();
        System.out.println("Item dispensed!");

        if (machine.getItemCount() > 0) {
            return machine.getNoCoinState();
        }
        else {
            System.out.println("No items left in stock!");
            return machine.getSoldOutState();
        }

    }

    @Override
    public VendingState returnCoin(VendingMachine machine) {
        System.out.println("Cant return coins while dispensing item!");
        return machine.getDispenseState();
    }

    @Override
    public VendingState refill(VendingMachine machine, int quantity) {
        System.out.println("Cant refill in this state!");
        return machine.getDispenseState();
    }
    @Override
    public String getCurrentStateName() {
        return "Dispense State";
    }

}
