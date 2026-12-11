package SystemDesign.Examples.Vending_Machine_Full_Fledged.inventory;

import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Coin;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class CoinInventory {

    private Map<Coin, Integer> coinDenominationMap;

    public CoinInventory() {
        coinDenominationMap = new HashMap<>();
    }

    public Map<Coin, Integer> getCoinDenominationMap() {
        return Collections.unmodifiableMap(coinDenominationMap);
    }

    // helpers
    public void addDenominations(Map<Coin, Integer> insertedCoinDenominations) {
        for (var coinEntry : insertedCoinDenominations.entrySet()) {
            this.coinDenominationMap.merge(coinEntry.getKey(), coinEntry.getValue(), Integer::sum);
        }
    }


    public int getTotalValue() {
        int total = 0;

        for (var coinEntry : coinDenominationMap.entrySet()) {
            total += (coinEntry.getKey().getValue() * coinEntry.getValue());
        }

        return total;
    }


    public boolean isChangePossible(int amount, Map<Coin, Integer> insertedDenomination) {
        if (amount <= 0) return false;
        if (coinDenominationMap.isEmpty()) return false;

        // add change return logic

        return true;
    }

    public Map<Coin, Integer> deductChange(int amount) {
        // deduct change logic

        return Collections.emptyMap();
    }

    public Map<Coin, Integer> collectAllCash() {
        Map<Coin, Integer> collectMap = new HashMap<>(coinDenominationMap);
        coinDenominationMap.clear();
        // change cash collection logic
        return collectMap;
    }


}
