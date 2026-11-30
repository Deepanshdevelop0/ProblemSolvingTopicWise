package SystemDesign.DesignPrinciples.YAGNI_Principle;

class DiscountCalculator_With_YAGNI {

    double calculate(double price, int type) {
        return price * 0.90;
    }
}

class Main_I {
    public static void main(String[] args) {
        DiscountCalculator_With_YAGNI calculator = new DiscountCalculator_With_YAGNI();

        System.out.println(
                "Final Price: " + calculator.calculate(1000, 1)
        );
    }
}

