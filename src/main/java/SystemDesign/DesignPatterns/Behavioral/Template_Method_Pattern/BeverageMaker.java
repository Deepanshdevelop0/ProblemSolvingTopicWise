package SystemDesign.DesignPatterns.Behavioral.Template_Method_Pattern;

public abstract class BeverageMaker {

    protected boolean allowCondiments = false;


    public final void prepare() {
        this.boilWater();
        this.brew();
        this.pourInCup();


        if (this.allowCondiments) {
            this.addCondiments();
        }
        else {
            System.out.println("Condiments not selected!");
        }
    }


    private void boilWater() {
        System.out.println("Starting from boiling water!");
    }
    private void pourInCup() {
        System.out.println("Poured in cup!");
    }

    protected abstract void brew();
    protected abstract void addCondiments();

}
