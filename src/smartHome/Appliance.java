package smartHome;

public class Appliance extends Device {
    private String workMode;

    public Appliance(int deviceID, String deviceName, String workMode) {
        super(deviceID, deviceName);
        this.workMode = workMode;
    }

    public void setWorkMode(String workMode) { this.workMode = workMode; }

    @Override
    public void turnOn() {
        System.out.println(getDeviceName() + " увімкнено у режимі " + workMode);
    }

    @Override
    public void turnOff() {
        System.out.println(getDeviceName() + " вимкнено.");
    }

    @Override
    public void displayInfo() {
        System.out.println("Appliance: " + getDeviceName() + ", Mode: " + workMode);
    }
}