package SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl;

import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.VendingMachineState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.VendingMachine;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Coin;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Product;

public class NoCoinState implements VendingMachineState {

    @Override
    public VendingMachineState insertCoins(VendingMachine vm, Coin coin) {
        vm.getInsertedDenomination().get(Coin.ONE);
    }

    @Override
    public VendingMachineState selectItem(VendingMachine vm, String slotCode) {
        System.out.println("Can't select item. Please inserted coins first!");
    }

    @Override
    public VendingMachineState dispense(VendingMachine vm) {
        System.out.println("Can't dispense item. Please inserted coins first!");
    }

    @Override
    public VendingMachineState refundAll(VendingMachine vm) {

    }

    @Override
    public String getState(VendingMachine vm) {
        return "NO_COIN";
    }

    @Override
    public VendingMachineState restockProduct(VendingMachine vm, String slotCode, Product product, int quantity) {

    }

    @Override
    public VendingMachineState collectCash(VendingMachine vm) {

    }

    @Override
    public VendingMachineState enterMaintainance(VendingMachine vm) {
        System.out.println("Entering Maintainance State!");
        return vm.getMaintainanceState();
    }

    @Override
    public VendingMachineState exitMaintainance(VendingMachine vm) {
        System.out.println("Exiting Maintainance State!");
        return vm.getNoCoinState();
    }
}
