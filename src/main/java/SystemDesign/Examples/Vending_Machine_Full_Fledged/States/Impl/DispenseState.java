package SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl;

import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.VendingMachineState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.VendingMachine;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Coin;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Product;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Slot;

import java.util.Collections;
import java.util.Map;

public class DispenseState implements VendingMachineState {

    @Override
    public VendingMachineState insertCoins(VendingMachine vm, Coin coin) {
        System.out.println("Can't insert new Coin while dispensing! Returning Coins : $" + coin.getValue());
        return vm.getDispenseState();
    }

    @Override
    public VendingMachineState selectItem(VendingMachine vm, String slotCode) {
        System.out.println("Can't select new item while dispensing!");
        return vm.getDispenseState();
    }

    @Override
    public VendingMachineState dispense(VendingMachine vm) {
        Slot slot = vm.getSelectedSlot();
        if (slot == null) {
            throw new IllegalStateException("No slot selected to dispense!");
        }

        int productPrice = slot.getProduct().getPrice();
        int insertedAmount = vm.getTotalInsertedCoinValue();
        int changeToReturn = insertedAmount - productPrice;

        // Step 2: Accept complete amount in coin inventory
        // Assuming the situation, where $20 (2 x $10) is inserted and product price is $17
        // so we cant deduct the $17 value coins from users coins
        // so accept all inserted into coin inventory and return the balance ($2 + $1) coins
        vm.getCoinInventory().addDenominations(vm.getInsertedDenomination());

        Map<Coin, Integer> changeCoins = changeToReturn > 0
                ? vm.getCoinInventory().deductChange(changeToReturn)
                : Collections.emptyMap();


        // Step 2: decrement the quantity
        slot.decrementQuantity();

        StringBuilder sb = new StringBuilder("Dispensed selected item in " + slot.getSlotCode() + " slot.");
        if (changeToReturn > 0) {
            sb.append(" Returning the amount left : ").append(changeCoins).append(": " + changeToReturn);
        }
        System.out.println(sb);

        // reset inserted coins and selected slot
        vm.exitCurrentTransaction();

        return vm.getNoCoinState();
    }

    @Override
    public VendingMachineState refundAll(VendingMachine vm) {
        System.out.println("Can't refund as item is already dispensing!");
        return vm.getDispenseState();
    }

    @Override
    public String getState(VendingMachine vm) {
        return "DISPENSE";
    }

    @Override
    public VendingMachineState restockProduct(VendingMachine vm, String slotCode, Product product, int quantity) {
        System.out.println("Restock is allowed only in Maintainance state!");
        return vm.getDispenseState();
    }

    @Override
    public VendingMachineState collectCash(VendingMachine vm) {
        System.out.println("Cash collection is allowed only in Maintainance state!");
        return vm.getDispenseState();
    }

    @Override
    public VendingMachineState enterMaintainance(VendingMachine vm, String pin) {
        System.out.println("Currently in Dispense State, can't enter Maintainance state!");
        return vm.getDispenseState();
    }

    @Override
    public VendingMachineState exitMaintainance(VendingMachine vm) {
        System.out.println("Currently in Dispense State, can't exit Maintainance state!");
        return vm.getDispenseState();
    }
}
