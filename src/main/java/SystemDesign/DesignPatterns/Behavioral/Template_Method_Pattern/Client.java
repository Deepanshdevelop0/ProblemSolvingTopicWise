package SystemDesign.DesignPatterns.Behavioral.Template_Method_Pattern;

public class Client {

    public static void main(String[] args) {
        BeverageMaker coffee = new CoffeeMaker(false);
        coffee.prepare();

        System.out.println("---------------------------------------");
        BeverageMaker tea = new TeaMaker(true);
        tea.prepare();

    }
}
