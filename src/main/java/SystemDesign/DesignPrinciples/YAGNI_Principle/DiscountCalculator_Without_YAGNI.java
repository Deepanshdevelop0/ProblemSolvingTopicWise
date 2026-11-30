package SystemDesign.DesignPrinciples.YAGNI_Principle;

class DiscountCalculator_Without_YAGNI {

    double calculate(double price, int type) {
        if (type == 1) {
            return price * 0.90; // Fixed discount
        } else if (type == 2) {
            return price * 0.80; // Future discount
        } else if (type == 3) {
            return price * 0.70; // Future discount
        }

        return price;
    }
}

class Main {
    public static void main(String[] args) {
        DiscountCalculator_Without_YAGNI calculator = new DiscountCalculator_Without_YAGNI();

        System.out.println(
                "Final Price: " + calculator.calculate(1000, 1)
        );
    }
}
