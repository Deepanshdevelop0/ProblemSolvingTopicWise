package SystemDesign.Examples.Vending_Machine;

public class VendingMachine_Client {

    public static void main(String[] args) {
        System.out.println("---- Chocolates Vending Machine ----");

        VendingMachine machine = new VendingMachine(2, 10);
        machine.printStatus();

        System.out.println("--------");

        System.out.println("1. Try selection item without inserting coins");
        machine.selectItem();
        System.out.println("--------");

        System.out.println("2. Try dispensing item without inserting coins");
        machine.dispense();
        System.out.println("--------");

        System.out.println("3. Insert coin ----");
        machine.insertCoin(20);
        machine.printStatus();
        System.out.println("--------");

        System.out.println("4. Select Item");
        machine.selectItem();
        machine.printStatus();
        System.out.println("--------");

        System.out.println("5. Dispense Item");
        machine.dispense();
        machine.printStatus();
        System.out.println("--------");


    }

}
