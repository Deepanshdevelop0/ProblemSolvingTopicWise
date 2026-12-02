package SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Protection_Proxy_Pattern.proxy;

class PDFViewer implements IPDFViewer {

    @Override
    public void open(String password) {
        System.out.println("Opened PDF file with pass : " + password);
    }

}
