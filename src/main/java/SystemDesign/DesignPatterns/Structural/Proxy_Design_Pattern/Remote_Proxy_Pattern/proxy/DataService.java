package SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Remote_Proxy_Pattern.proxy;

class DataService implements IDataService {

    @Override
    public String fetchData() {
        return "Data Fetched!";
    }

}
