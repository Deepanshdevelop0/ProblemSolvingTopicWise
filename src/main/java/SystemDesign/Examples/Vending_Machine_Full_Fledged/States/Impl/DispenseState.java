package SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl;

import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.VendingMachineState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.VendingMachine;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Coin;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Product;

public class DispenseState implements VendingMachineState {

    @Override
    public VendingMachineState insertCoins(VendingMachine vm, Coin coin) {

    }

    @Override
    public VendingMachineState selectItem(VendingMachine vm, String slotCode) {

    }

    @Override
    public VendingMachineState dispense(VendingMachine vm) {

    }

    @Override
    public VendingMachineState refundAll(VendingMachine vm) {

    }

    @Override
    public String getState(VendingMachine vm) {
        return null;
    }

    @Override
    public VendingMachineState restockProduct(VendingMachine vm, String slotCode, Product product, int quantity) {

    }

    @Override
    public VendingMachineState collectCash(VendingMachine vm) {

    }

    @Override
    public VendingMachineState enterMaintainance(VendingMachine vm) {

    }

    @Override
    public VendingMachineState exitMaintainance(VendingMachine vm) {

    }
}
