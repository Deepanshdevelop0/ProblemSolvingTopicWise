package SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Protection_Proxy_Pattern.proxy;

import SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Protection_Proxy_Pattern.model.User;

public class PDFViewerProxy implements IPDFViewer {

    private final PDFViewer pdfViewer;
    private final User user;

    public PDFViewerProxy(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null!");
        }
        this.user = user;
        pdfViewer = new PDFViewer();
    }


    @Override
    public void open(String password) {
        if (!this.user.isPdfViewer()) {
            throw new SecurityException("User not eligible to view the pdf : " + this.user.getUserName());
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password cannot be empty!");
        }

        System.out.println("Opening PDF for user : " + this.user.getUserName());

        pdfViewer.open(password);
    }


}
