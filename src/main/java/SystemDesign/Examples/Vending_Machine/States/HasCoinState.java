package SystemDesign.Examples.Vending_Machine.States;

import SystemDesign.Examples.Vending_Machine.VendingMachine;

public class HasCoinState implements VendingState {

    @Override
    public VendingState insertCoin(VendingMachine machine, int coin) {
        if (coin <= 0) {
            System.out.println("Coin value must be greater than 0");
            return machine.getNoCoinState();
        }
        machine.addCoins(coin);
        System.out.println("Additional coins inserted. New Balance: Rs." + machine.getInsertedCoins());
        return machine.getHasCoinState();
    }

    @Override
    public VendingState selectItem(VendingMachine machine) {

        if (machine.getItemCount() == 0) {
            System.out.println("No items left! Returning coins, Rs." + machine.getInsertedCoins());
            machine.setInsertedCoins(0);
            return machine.getSoldOutState();
        }

        if (machine.getItemPrice() <= machine.getInsertedCoins()) {
            System.out.println("Selected item worth : " + machine.getItemPrice());

            int change = machine.getInsertedCoins() - machine.getItemPrice();
            if (change > 0) {
                System.out.println("Change returned : Rs." + change);
            }

            machine.setInsertedCoins(0);

            return machine.getDispenseState();
        }
        else {
            System.out.println("Insufficient funds! Need more: " + (machine.getItemPrice() - machine.getInsertedCoins()));
            return machine.getHasCoinState();
        }
    }

    @Override
    public VendingState dispense(VendingMachine machine) {
        System.out.println("Please select item first!");
        return machine.getHasCoinState();
    }

    @Override
    public VendingState returnCoin(VendingMachine machine) {
        System.out.println("Returned coins: Rs." + machine.getInsertedCoins());
        machine.setInsertedCoins(0);
        return machine.getNoCoinState();
    }

    @Override
    public VendingState refill(VendingMachine machine, int quantity) {
        System.out.println("Cant refill in this state!");
        return machine.getHasCoinState();
    }

    @Override
    public String getCurrentStateName() {
        return "Has Coin State";
    }

}
