package SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Virtual_Proxy_Pattern.proxy;

public class ImageProxy implements IDisplay {

    private volatile ImageDisplay imageDisplay;
    private String path;

    public ImageProxy(String path) {
        if (path == null || path.isEmpty()) {
            throw new IllegalArgumentException("Image path cannot be empty!");
        }

        this.path = path;
    }

    @Override
    public byte[] display() {
        if (this.imageDisplay == null) {
            synchronized (this) {
                if (this.imageDisplay == null) {
                    this.imageDisplay = new ImageDisplay(path);
                }
            }
        }

        return imageDisplay.display();
    }

}
