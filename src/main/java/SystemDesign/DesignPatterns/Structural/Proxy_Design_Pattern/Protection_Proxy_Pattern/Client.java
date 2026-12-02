package SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Protection_Proxy_Pattern;

import SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Protection_Proxy_Pattern.model.User;
import SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Protection_Proxy_Pattern.proxy.IPDFViewer;
import SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Protection_Proxy_Pattern.proxy.PDFViewerProxy;

public class Client {

    public static void main(String[] args) {

        User aman = new User("782", "Aman", true);
        User baman = new User("783", "Baman", false);

        IPDFViewer pdfViewer = new PDFViewerProxy(aman);
        pdfViewer.open("iughojsdb");


        IPDFViewer pdfViewer2 = new PDFViewerProxy(baman);
        pdfViewer2.open("iughojsdbar");
    }

}
