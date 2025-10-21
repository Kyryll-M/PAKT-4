package smartHome;

public class Device {
    private int deviceID;
    private String deviceName;

    public Device(int deviceID, String deviceName) {
        this.deviceID = deviceID;
        this.deviceName = deviceName;
    }

    protected int getDeviceID() { return deviceID; }
    protected String getDeviceName() { return deviceName; }

    public void turnOn() {
        System.out.println(deviceName + " увімкнено (Device)");
    }

    public void turnOff() {
        System.out.println(deviceName + " вимкнено (Device)");
    }

    public void displayInfo() {
        System.out.println("Device: " + deviceName + ", ID: " + deviceID);
    }
}