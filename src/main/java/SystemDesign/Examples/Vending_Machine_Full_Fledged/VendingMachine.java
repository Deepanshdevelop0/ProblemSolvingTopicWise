package SystemDesign.Examples.Vending_Machine_Full_Fledged;

import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl.DispenseState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl.HasCoinState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl.MaintainanceState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.Impl.NoCoinState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.States.VendingMachineState;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Coin;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Inventory;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Slot;

import java.util.HashMap;
import java.util.Map;

public class VendingMachine {

    // States
    VendingMachineState currentState;
    VendingMachineState noCoinState;
    VendingMachineState hasCoinState;
    VendingMachineState dispenseState;
    VendingMachineState maintainanceState;


    // Ops related
    Inventory inventory;
    int totalInsertedCoinValue;
    Map<Coin, Integer> insertedDenomination;
    Slot selectedSlot;

    public VendingMachine(Inventory inventory) {

        this.noCoinState = new NoCoinState();
        this.hasCoinState = new HasCoinState();
        this.dispenseState = new DispenseState();
        this.maintainanceState = new MaintainanceState();

        this.currentState = this.noCoinState;

        this.inventory = inventory;
        this.totalInsertedCoinValue = 0;
        this.selectedSlot = null;
        this.insertedDenomination = new HashMap<>();

    }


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

    public Map<Coin, Integer> getInsertedDenomination() {
        return insertedDenomination;
    }

    public Slot getSelectedSlot() {
        return selectedSlot;
    }

    public VendingMachineState getCurrentState() {
        return currentState;
    }
}
