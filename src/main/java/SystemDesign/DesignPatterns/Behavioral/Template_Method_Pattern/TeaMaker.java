package SystemDesign.DesignPatterns.Behavioral.Template_Method_Pattern;

public class TeaMaker extends BeverageMaker {

    public TeaMaker(boolean allowCondiments) {
        this.allowCondiments = allowCondiments;
    }

    @Override
    public void brew() {
        System.out.println("Brew Tea!");
    }

    @Override
    public void addCondiments() {

            System.out.println("Adding condiments (sugar, milk, lemon) to beverage!");

    }

}
