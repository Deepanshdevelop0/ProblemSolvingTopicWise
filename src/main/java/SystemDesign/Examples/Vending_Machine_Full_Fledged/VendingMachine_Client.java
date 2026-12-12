package SystemDesign.Examples.Vending_Machine_Full_Fledged;

import SystemDesign.Examples.Vending_Machine_Full_Fledged.inventory.CoinInventory;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Coin;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Inventory;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Product;
import SystemDesign.Examples.Vending_Machine_Full_Fledged.models.Slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class VendingMachine_Client {

    public static void main(String[] args) {

        CoinInventory coinInventory = initializeCoinInventory();
        Inventory inventory = initializeInventory();

        VendingMachine vendingMachine = new VendingMachine(inventory, coinInventory, "ADMIN@123");

        /* Failed test cases */
        vendingMachine.dispense();
        vendingMachine.selectItem("AA1");
        vendingMachine.refundAll();
        vendingMachine.getState();
        vendingMachine.insertCoins(Coin.TEN);
        System.out.println(vendingMachine.getTotalInsertedCoinValue());
        vendingMachine.refundAll();
        System.out.println(vendingMachine.getTotalInsertedCoinValue());
        /* Failed test cases */


        /* Failed test case: 1 */
        vendingMachine.insertCoins(Coin.TEN);
        vendingMachine.insertCoins(Coin.TEN);
//        vendingMachine.selectItem("AA1");
//        vendingMachine.dispense();
        vendingMachine.refundAll();
        /* Failed test case: 1 */

        /* Success test case: 1 */
        vendingMachine.insertCoins(Coin.TEN);
        vendingMachine.insertCoins(Coin.TEN);
        vendingMachine.insertCoins(Coin.FIVE);
        vendingMachine.insertCoins(Coin.TWO);
        vendingMachine.insertCoins(Coin.TWO);
        vendingMachine.selectItem("AA1");
        vendingMachine.dispense();
        vendingMachine.refundAll();
        /* Success test case: 1 */

        /* Admin test case*/

        /* Admin failed test case : 1 */
        vendingMachine.insertCoins(Coin.FIVE);
        vendingMachine.enterMaintainance("ADMIN@123");
        vendingMachine.refundAll();
        /* Admin failed test case : 1 */

        /* Admin failed test case : 2, Invalid admin pin exception */
//        vendingMachine.enterMaintainance("ADMIN@12");
        /* Admin failed test case : 2 */

        /* Admin test case : 3 */
        vendingMachine.enterMaintainance("ADMIN@123");
        String slotCode = "AA1";
        vendingMachine.restockProduct(slotCode, inventory.getSlot(slotCode).getProduct(), 2);
        slotCode = "AA2";
        vendingMachine.restockProduct(slotCode, inventory.getSlot(slotCode).getProduct(), 2);
        vendingMachine.getInventory().auditInventory();
        vendingMachine.exitMaintainance();
        /* Admin test case : 3 */


        /* Admin test case: 1 */


    }

    public static Inventory initializeInventory() {

        // 1. Create few products
        Product coke = new Product("Coca-Cola", 25, "CC-25");
        Product chocolate = new Product("KitKat", 20, "KK-20");
        Product pBar = new Product("Max-Protein", 60, "MP-60");

        List<Slot> slotList = new ArrayList<>();

        // 3 rows and 3 slots in each row
        for (int slotCount = 0; slotCount < 10; slotCount++) {
            Product p = (slotCount < 3) ? coke : (slotCount < 7) ? chocolate : pBar;
            String slotCode = "AA" + (slotCount + 1);
            int quantity = 10;

            slotList.add(new Slot(slotCode, p, quantity));
        }

        return new Inventory(slotList);
    }

    public static CoinInventory initializeCoinInventory() {
        CoinInventory coinInventory = new CoinInventory();

        coinInventory.addDenominations(Map.of(Coin.ONE, 100,
                Coin.TWO, 100,
                Coin.FIVE, 100,
                Coin.TEN, 100));

        return coinInventory;
    }

}
