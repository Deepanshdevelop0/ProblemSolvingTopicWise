package SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl;

import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.VendingMachineState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.VendingMachine;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Coin;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Product;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Slot;

public class HasCoinState implements VendingMachineState {

    @Override
    public VendingMachineState insertCoins(VendingMachine vm, Coin coin) {
        vm.addCoins(coin);

        System.out.println("Current Balance : $" + vm.getTotalInsertedCoinValue());

        return vm.getHasCoinState();
    }

    @Override
    public VendingMachineState selectItem(VendingMachine vm, String slotCode) {
        Slot slot = vm.getInventory().getSlot(slotCode);
        if (slot == null) {
            throw new IllegalArgumentException("No such slot found!");
        }

        if (slot.getProduct() == null || slot.getQuantity() == 0) {
            throw new IllegalArgumentException("Slot is out of stock!");
        }

        int productPrice = slot.getProduct().getPrice();
        int insertedAmount = vm.getTotalInsertedCoinValue();

        if (insertedAmount < productPrice) {
            throw new IllegalArgumentException("Insufficient balance: Need $" + (productPrice - insertedAmount) + " more to purchase this!");
        }

        int changeToReturn = insertedAmount - productPrice;
        // Check : Can I form $X using my drawer + these inserted coins?
        if (changeToReturn > 0 && !vm.getCoinInventory().isChangePossible(changeToReturn, vm.getInsertedDenomination())) {
            throw new IllegalArgumentException("Return change is insufficient: for $" + changeToReturn + ". Try adding exact amount in given denominations!");
        }

        vm.setSelectedSlot(slot);
        return vm.getDispenseState();
    }

    @Override
    public VendingMachineState dispense(VendingMachine vm) {
        System.out.println("Can't dispense item. Please select items first!");
        return vm.getHasCoinState();
    }

    @Override
    public VendingMachineState refundAll(VendingMachine vm) {
        int totalInsertedCoinVal = vm.getTotalInsertedCoinValue();

        // reset inserted coins and selected slot
        vm.exitCurrentTransaction();

        System.out.println("Refunding complete amount : $" + totalInsertedCoinVal);
        return vm.getNoCoinState();
    }

    @Override
    public String getState(VendingMachine vm) {
        return "HAS_COIN";
    }

    @Override
    public VendingMachineState restockProduct(VendingMachine vm, String slotCode, Product product, int quantity) {
        System.out.println("Restock is allowed only in Maintainance state!");
        return vm.getHasCoinState();
    }

    @Override
    public VendingMachineState collectCash(VendingMachine vm) {
        System.out.println("Cash collection is allowed only in Maintainance state!");
        return vm.getHasCoinState();
    }

    @Override
    public VendingMachineState enterMaintainance(VendingMachine vm, String pin) {
        System.out.println("Currently in Has Coin State, can't enter Maintainance state!");
        return vm.getHasCoinState();
    }

    @Override
    public VendingMachineState exitMaintainance(VendingMachine vm) {
        System.out.println("Currently in Has Coin State, can't exit Maintainance state!");
        return vm.getHasCoinState();
    }
}
