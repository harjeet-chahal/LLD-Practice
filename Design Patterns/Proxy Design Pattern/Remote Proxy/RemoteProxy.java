
interface IDataService {
    String fetchData();
}

// Actual service (simulating a remote server)
class RealDataService implements IDataService {

    public RealDataService() {
        System.out.println("[Server] Service initialized");
    }

    @Override
    public String fetchData() {
        return "[Server] Data from remote server";
    }
}

// Remote Proxy
class DataServiceProxy implements IDataService {

    // Represents communication with the remote server
    private RealDataService remoteService;

    public DataServiceProxy() {
        // In reality, this would establish a remote connection,
        // not instantiate RealDataService locally.
        remoteService = new RealDataService();
    }

    @Override
    public String fetchData() {

        System.out.println("[Proxy] Sending request to remote server...");

        String response = remoteService.fetchData();

        System.out.println("[Proxy] Response received");

        return response;
    }
}

public class RemoteProxy {

    public static void main(String[] args) {

        IDataService dataService = new DataServiceProxy();

        System.out.println(dataService.fetchData());
    }
}
