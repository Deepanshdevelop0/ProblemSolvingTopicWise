package SystemDesign.Examples.Vending_Machine_Full_Fledged.States;

import SystemDesign.Examples.Vending_Machine_Full_Fledged.VendingMachine;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Coin;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Product;

public interface VendingMachineState {

    VendingMachineState insertCoins(VendingMachine vm, Coin coin);
    VendingMachineState selectItem(VendingMachine vm, String slotCode);
    VendingMachineState dispense(VendingMachine vm);
    VendingMachineState refundAll(VendingMachine vm);
    String getState(VendingMachine vm);

    // admin operations
    VendingMachineState restockProduct(VendingMachine vm, String slotCode, Product product, int quantity);
    VendingMachineState collectCash(VendingMachine vm);
    VendingMachineState enterMaintainance(VendingMachine vm, String pin);
    VendingMachineState exitMaintainance(VendingMachine vm);

}
