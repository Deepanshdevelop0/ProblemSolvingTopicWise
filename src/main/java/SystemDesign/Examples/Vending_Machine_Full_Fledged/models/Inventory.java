package SystemDesign.Examples.Vending_Machine_Full_Fledged.models;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {

    private Map<String, Slot> slotCodeToSlotMap;

    public Inventory(List<Slot> slotsList) {
        if (slotCodeToSlotMap == null) {
            slotCodeToSlotMap = new HashMap<>();
        }
        for (var slot : slotsList) {
            slotCodeToSlotMap.put(slot.getSlotCode(), slot);
        }
    }

    public Map<String, Slot> getSlotCodeToSlotMap() {
        return slotCodeToSlotMap;
    }
}
