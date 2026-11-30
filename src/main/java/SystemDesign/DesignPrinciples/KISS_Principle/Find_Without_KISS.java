package SystemDesign.DesignPrinciples.KISS_Principle;

public class Find_Without_KISS {

    public static void main(String[] args) {
        int num = 8;
        int remainder = num;

        // Unnecessarily subtract 2 repeatedly
        while (remainder >= 2) {
            remainder -= 2;
        }

        if (remainder == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }
    }

}
