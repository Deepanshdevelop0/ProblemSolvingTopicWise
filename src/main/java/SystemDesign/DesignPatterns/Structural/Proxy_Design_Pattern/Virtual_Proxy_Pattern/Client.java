package SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Virtual_Proxy_Pattern;

import SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Virtual_Proxy_Pattern.proxy.IDisplay;
import SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Virtual_Proxy_Pattern.proxy.ImageProxy;

public class Client {

    public static void main(String[] args) {
        IDisplay imageDisplay = new ImageProxy("/static/images/image.png");

        byte[] imageBytes = imageDisplay.display();
        byte[] imageBytes1 = imageDisplay.display();

    }

}
