package SystemDesign.Examples.Vending_Machine_Full_Fledged.Exceptions;

public class OutOfStockException extends RuntimeException {

    public OutOfStockException(String message) {
        super(message);
    }

}

