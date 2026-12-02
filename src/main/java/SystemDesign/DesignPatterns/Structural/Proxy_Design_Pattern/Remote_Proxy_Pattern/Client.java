package SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Remote_Proxy_Pattern;

import SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Remote_Proxy_Pattern.proxy.DataProxy;
import SystemDesign.DesignPatterns.Structural.Proxy_Design_Pattern.Remote_Proxy_Pattern.proxy.IDataService;

public class Client {

    public static void main(String[] args) {
        IDataService dataService = new DataProxy("https://www.GetData.com/api/v1/data");
        String data = dataService.fetchData();

        System.out.println(data);
    }

}
