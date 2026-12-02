package SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Virtual_Proxy_Pattern.proxy;

class ImageDisplay implements IDisplay {

    private final String path;

    // expensive and time-consuming construction process
    // drop public from its constructor since the class itself is package-private.
    ImageDisplay(String path) {
        this.path = path;

        // example steps
        // 1. connect to image render engine
        // 2. fetch image from the path in storage
        // 3. image breaking into byte[] and encrytion to transport the byte[]
        System.out.println("Loading expensive image from path : " + path);
    }

    @Override
    public byte[] display() {
        System.out.println("returned image! " + path);
        return new byte[]{23};
    }

}
