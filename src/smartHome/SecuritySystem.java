
package smartHome;

public class SecuritySystem extends SecurityDevice {
    private int camerasCount;

    public SecuritySystem(int deviceID, String deviceName, int camerasCount) {
        super(deviceID, deviceName);
        this.camerasCount = camerasCount;
    }

    @Override
    public void activate() {
        super.activate();
        System.out.println("Кількість камер: " + camerasCount);
    }

    @Override
    public void displayInfo() {
        System.out.println("SecuritySystem: " + getDeviceName() + ", Active: " + isActive() + ", Cameras: " + camerasCount);
    }
}