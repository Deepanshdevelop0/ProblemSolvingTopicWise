package SystemDesign.DesignPatterns.Behavioral.Template_Method_Pattern;

import SystemDesign.DesignPatterns.Behavioral.Template_Method_Pattern.BeverageMaker;

public class CoffeeMaker extends BeverageMaker {

    public CoffeeMaker(boolean allowCondiments) {
        this.allowCondiments = allowCondiments;
    }

    @Override
    public void brew() {
        System.out.println("Brew Coffee!");
    }

    @Override
    public void addCondiments() {
        System.out.println("Adding condiments (sugar, milk) to beverage!");
    }

}
