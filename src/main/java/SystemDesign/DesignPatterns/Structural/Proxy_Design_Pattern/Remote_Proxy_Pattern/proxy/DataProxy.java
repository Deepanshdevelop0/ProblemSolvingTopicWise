package SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Remote_Proxy_Pattern.proxy;

public class DataProxy implements IDataService {

    private final String remoteUrl;

    public DataProxy(String serverUrl) {
        if (serverUrl == null || serverUrl.isBlank()) {
           throw new IllegalArgumentException("invalid remote server url!");
        }

        this.remoteUrl = serverUrl;
    }

    @Override
    public String fetchData() {
        // connect to the remote server url and fetch the data
        System.out.println("1. Connecting to remote server url : " + this.remoteUrl);
        System.out.println("2. Serializing the request!");
        System.out.println("3. Deserializing the response!");
        return "Fetched Data";
    }

}
