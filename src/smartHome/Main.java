package smartHome;

public class Main {
    public static void main(String[] args) {
        User user = new User(1, "Кіріл", "Admin", "Нічний режим");
        CentralController controller = new CentralController(100, "v2.0", new String[]{"Освітлення", "Безпека"}, "Wi-Fi");
        Appliance tv = new Appliance(1, "Телевізор", "HD");
        LightingSystem light = new LightingSystem(2, "Світильник", 75, "Теплий");
        ClimateControlSystem climate = new ClimateControlSystem(3, "Кондиціонер", 22.5, 40, "Авто");
        SecuritySystem security = new SecuritySystem(4, "Система безпеки", 4);
        SensorNetwork sensor = new SensorNetwork(5, "Датчик руху", "Руху");

        user.showUserInfo();
        controller.syncDevices();
        controller.showConnectedDevices();

        tv.turnOn();
        light.turnOn();
        climate.displayInfo();
        security.activate();
        sensor.activate();

        System.out.println("\n=== Стан системи ===");
        tv.displayInfo();
        light.displayInfo();
        climate.displayInfo();
        security.displayInfo();
        sensor.displayInfo();
    }
}