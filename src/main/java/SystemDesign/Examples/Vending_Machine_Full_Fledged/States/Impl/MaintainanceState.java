package SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl;

import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.VendingMachineState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.VendingMachine;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Coin;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Product;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Slot;

public class MaintainanceState implements VendingMachineState {

    @Override
    public VendingMachineState insertCoins(VendingMachine vm, Coin coin) {
        System.out.println("Currently in Maintainance state, couldn't insert coins!");
        return vm.getMaintainanceState();
    }

    @Override
    public VendingMachineState selectItem(VendingMachine vm, String slotCode) {
        System.out.println("Currently in Maintainance state, couldn't select items!");
        return vm.getMaintainanceState();
    }

    @Override
    public VendingMachineState dispense(VendingMachine vm) {
        System.out.println("Currently in Maintainance state, couldn't dispense items!");
        return vm.getMaintainanceState();
    }

    @Override
    public VendingMachineState refundAll(VendingMachine vm) {
        System.out.println("Currently in Maintainance state, couldn't refund!");
        return vm.getMaintainanceState();
    }

    @Override
    public String getState(VendingMachine vm) {
        return "MAINTAINANCE";
    }

    @Override
    public VendingMachineState restockProduct(VendingMachine vm, String slotCode, Product product, int quantity) {
        Slot slot = vm.getInventory().getSlot(slotCode);
        if (product == null) {
            throw new IllegalArgumentException("Product can't be null!");
        }
        if (slot.getQuantity() > 0 && !product.getCode().equals(slot.getProduct().getCode())) {
            System.out.println("Can't add multiple products in same slot!");
            return vm.getMaintainanceState();
        }
        slot.setProduct(product);
        slot.addQuantity(quantity);
        return vm.getMaintainanceState();
    }

    @Override
    public VendingMachineState collectCash(VendingMachine vm) {
        System.out.println("Collecting total Cash: " + vm.getCoinInventory().getCoinDenominationMap());
        vm.getCoinInventory().collectAllCash();
        return vm.getMaintainanceState();
    }

    @Override
    public VendingMachineState enterMaintainance(VendingMachine vm, String pin) {
        System.out.println("Already in Maintainance state!");
        return vm.getMaintainanceState();
    }

    @Override
    public VendingMachineState exitMaintainance(VendingMachine vm) {
        System.out.println("Exiting Maintainance state!");
        return vm.getNoCoinState();
    }

}
