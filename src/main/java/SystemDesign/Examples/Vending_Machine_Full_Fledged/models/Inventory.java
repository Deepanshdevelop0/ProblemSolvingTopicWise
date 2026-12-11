package SystemDesign.Examples.Vending_Machine_Full_Fledged.models;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {

    private final Map<String, Slot> slotCodeToSlotMap;

    public Inventory(List<Slot> slotsList) {
        slotCodeToSlotMap = new HashMap<>();
        for (var slot : slotsList) {
            slotCodeToSlotMap.put(slot.getSlotCode(), slot);
        }
    }

    private Map<String, Slot> getSlotCodeToSlotMap() {
        return slotCodeToSlotMap;
    }

    public Slot getSlot(String slotCode) {
        if (!slotCodeToSlotMap.containsKey(slotCode)) {
            throw new IllegalArgumentException("Invalid slotCode!");
        }
        return slotCodeToSlotMap.get(slotCode);
    }


}
