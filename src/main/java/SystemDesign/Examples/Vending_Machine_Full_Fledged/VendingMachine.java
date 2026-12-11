package SystemDesign.Examples.Vending_Machine_Full_Fledged;

import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl.DispenseState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl.HasCoinState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl.MaintainanceState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl.NoCoinState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.VendingMachineState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.inventory.CoinInventory;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Coin;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Inventory;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Product;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Slot;

import java.util.HashMap;
import java.util.Map;

public class VendingMachine {

    // States
    private VendingMachineState currentState;
    private final VendingMachineState noCoinState;
    private final VendingMachineState hasCoinState;
    private final VendingMachineState dispenseState;
    private final VendingMachineState maintainanceState;


    // Ops related
    private final CoinInventory coinInventory;
    private Inventory inventory;
    private int totalInsertedCoinValue;
    private Map<Coin, Integer> insertedDenomination;
    private Slot selectedSlot;
    private final String adminPin;

    public VendingMachine(Inventory inventory, CoinInventory coinInventory, String adminPin) {

        this.noCoinState = new NoCoinState();
        this.hasCoinState = new HasCoinState();
        this.dispenseState = new DispenseState();
        this.maintainanceState = new MaintainanceState();

        this.currentState = this.noCoinState;

        this.inventory = inventory;
        this.totalInsertedCoinValue = 0;
        this.selectedSlot = null;
        this.insertedDenomination = new HashMap<>();
        this.coinInventory = coinInventory;
        this.adminPin = adminPin;
    }


    // Getter
    public VendingMachineState getNoCoinState() {
        return noCoinState;
    }

    public VendingMachineState getHasCoinState() {
        return hasCoinState;
    }

    public VendingMachineState getDispenseState() {
        return dispenseState;
    }

    public VendingMachineState getMaintainanceState() {
        return maintainanceState;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public int getTotalInsertedCoinValue() {
        return totalInsertedCoinValue;
    }

    public void setTotalInsertedCoinValue(int totalInsertedCoinValue) {
        this.totalInsertedCoinValue = totalInsertedCoinValue;
    }

    public Map<Coin, Integer> getInsertedDenomination() {
        return insertedDenomination;
    }

    public Slot getSelectedSlot() {
        return selectedSlot;
    }

    public void setSelectedSlot(Slot selectedSlot) {
        this.selectedSlot = selectedSlot;
    }

    public VendingMachineState getCurrentState() {
        return currentState;
    }

    public CoinInventory getCoinInventory() {
        return coinInventory;
    }

    // state methods
    public void insertCoins(Coin coin) {
        currentState = currentState.insertCoins(this, coin);
    }

    public void selectItem(String slotCode) {
        currentState = currentState.selectItem(this, slotCode);
    }

    public void dispense() {
        currentState = currentState.dispense(this);
    }

    public void refundAll() {
        currentState = currentState.refundAll(this);
    }

    public String getState() {
        return currentState.getState(this);
    }

    public void restockProduct(String slotCode, Product product, int quantity) {
        currentState = currentState.restockProduct(this, slotCode, product, quantity);
    }

    public void collectCash() {
        currentState = currentState.collectCash(this);
    }

    public void enterMaintainance(String pin) {
        currentState = currentState.enterMaintainance(this, pin);
    }

    public void exitMaintainance() {
        currentState = currentState.exitMaintainance(this);
    }


    // helpers

    public boolean verifyAdminPin(String pass) {
        return this.adminPin != null && this.adminPin.equals(pass);
    }

    public void addCoins(Coin coin) {
        if (coin == null) {
            throw new IllegalArgumentException("Coin cannot be null!");
        }

        insertedDenomination.merge(coin, 1, Integer::sum); // same as getOrDefault(coin, 0) + 1
        //  insertedDenomination.put(coin, insertedDenomination.getOrDefault(coin, 0) + 1);
        totalInsertedCoinValue += coin.getValue();
    }

    public void exitCurrentTransaction() {
        // reset inserted coins and selected slot
        getInsertedDenomination().clear();
        setTotalInsertedCoinValue(0);
        setSelectedSlot(null);
    }

}
