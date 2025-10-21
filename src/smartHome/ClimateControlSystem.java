package smartHome;

public class ClimateControlSystem extends Device {
    private double temperature;
    private double humidity;
    private String mode;

    public ClimateControlSystem(int deviceID, String deviceName, double temperature, double humidity, String mode) {
        super(deviceID, deviceName);
        this.temperature = temperature;
        this.humidity = humidity;
        this.mode = mode;
    }

    public void setTemperature(double temperature) { this.temperature = temperature; }
    public void setMode(String mode) { this.mode = mode; }

    @Override
    public void displayInfo() {
        System.out.println("ClimateControlSystem: " + getDeviceName() + ", Temp: " + temperature + "°C, Humidity: " + humidity + "%, Mode: " + mode);
    }
}