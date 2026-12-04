package SystemDesign.Examples.Vending_Machine.States;

import SystemDesign.Examples.Vending_Machine.VendingMachine;

public interface VendingState {

    VendingState insertCoin(VendingMachine machine, int coin);

    VendingState selectItem(VendingMachine machine);
    VendingState dispense(VendingMachine machine);
    VendingState returnCoin(VendingMachine machine);
    VendingState refill(VendingMachine machine, int refill);

    String getCurrentStateName(VendingMachine machine);

}
