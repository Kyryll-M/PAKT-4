package smartHome;

public class SecurityDevice extends Device {
    private boolean active;

    public SecurityDevice(int deviceID, String deviceName) { super(deviceID, deviceName); }

    protected boolean isActive() { return active; }

    public void activate() {
        active = true;
        System.out.println(getDeviceName() + " активовано.");
    }

    public void deactivate() {
        active = false;
        System.out.println(getDeviceName() + " деактивовано.");
    }

    @Override
    public void displayInfo() {
        System.out.println("SecurityDevice: " + getDeviceName() + ", Active: " + active);
    }
}