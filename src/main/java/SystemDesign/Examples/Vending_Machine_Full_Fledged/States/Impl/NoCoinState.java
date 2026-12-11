package SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl;

import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.VendingMachineState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.VendingMachine;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Coin;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Product;

public class NoCoinState implements VendingMachineState {


    @Override
    public VendingMachineState insertCoins(VendingMachine vm, Coin coin) {
        vm.addCoins(coin);

        System.out.println("Current Balance : $" + vm.getTotalInsertedCoinValue());

        return vm.getHasCoinState();
    }

    @Override
    public VendingMachineState selectItem(VendingMachine vm, String slotCode) {
        System.out.println("Can't select item. Please inserted coins first!");
        return vm.getNoCoinState();
    }

    @Override
    public VendingMachineState dispense(VendingMachine vm) {
        System.out.println("Can't dispense item. Please inserted coins first!");
        return vm.getNoCoinState();
    }

    @Override
    public VendingMachineState refundAll(VendingMachine vm) {
        System.out.println("No coins inserted yet for refund!");
        return vm.getNoCoinState();
    }

    @Override
    public String getState(VendingMachine vm) {
        return "NO_COIN";
    }

    @Override
    public VendingMachineState restockProduct(VendingMachine vm, String slotCode, Product product, int quantity) {
        System.out.println("Restock is allowed only in Maintainance state!");
        return vm.getNoCoinState();
    }

    @Override
    public VendingMachineState collectCash(VendingMachine vm) {
        System.out.println("Cash collection is allowed only in Maintainance state!");
        return vm.getNoCoinState();
    }

    @Override
    public VendingMachineState enterMaintainance(VendingMachine vm, String pin) {
        if (!vm.verifyAdminPin(pin)) {
            throw new SecurityException("Invalid Admin PIN!");
        }
        System.out.println("Entering Maintainance State!");
        return vm.getMaintainanceState();
    }

    @Override
    public VendingMachineState exitMaintainance(VendingMachine vm) {
        System.out.println("Currently in No Coin State, can't exit Maintainance state!");
        return vm.getNoCoinState();
    }
}
