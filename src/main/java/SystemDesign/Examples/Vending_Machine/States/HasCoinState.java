package SystemDesign.Examples.Vending_Machine.States;

import SystemDesign.Examples.Vending_Machine.VendingMachine;

public class HasCoinState implements VendingState {

    @Override
    public VendingState insertCoin(VendingMachine machine, int coin) {
        machine.addCoins(coin);
        System.out.println("Additional coins inserted. New Balance: Rs." + machine.getInsertedCoins());
        return machine.getHasCoinState();
    }

    @Override
    public VendingState selectItem(VendingMachine machine) {
        return null;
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
        return machine.getHasCoinState();
    }

    @Override
    public VendingState refill(VendingMachine machine, int quantity) {
        System.out.println("Cant refill in this state!");
        return machine.getHasCoinState();
    }

    @Override
    public String getCurrentStateName(VendingMachine machine) {
        return "Has Coin State";
    }

}
