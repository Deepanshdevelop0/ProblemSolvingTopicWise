package SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Protection_Proxy_Pattern.model;

public class User {

    private String userId;
    private String userName;
    private boolean isPdfViewer;

    public User(String userId, String userName, boolean isPdfViewer) {
        this.userId = userId;
        this.userName = userName;
        this.isPdfViewer = isPdfViewer;
    }

    public String getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public boolean isPdfViewer() {
        return isPdfViewer;
    }
    
}
