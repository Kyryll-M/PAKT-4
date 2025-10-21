package smartHome;

public class CentralController {
    private int controllerID;
    private String osVersion;
    private String[] connectedDevices;
    private String connectionInterfaces;

    public CentralController(int controllerID, String osVersion, String[] connectedDevices, String connectionInterfaces) {
        this.controllerID = controllerID;
        this.osVersion = osVersion;
        this.connectedDevices = connectedDevices;
        this.connectionInterfaces = connectionInterfaces;
    }

    public void syncDevices() { System.out.println("Синхронізація пристроїв..."); }

    public void showConnectedDevices() {
        System.out.println("Підключені пристрої:");
        for (String device : connectedDevices) { System.out.println(" - " + device); }
    }

    @Override
    public String toString() {
        return "CentralController{" + "controllerID=" + controllerID + ", osVersion='" + osVersion + '\'' + ", connectionInterfaces='" + connectionInterfaces + '\'' + '}';
    }
}