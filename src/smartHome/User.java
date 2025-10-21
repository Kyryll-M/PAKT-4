
package smartHome;

public class User {
    private int userID;
    private String name;
    private String accessLevel;
    private String settings;

    public User(int userID, String name, String accessLevel, String settings) {
        this.userID = userID;
        this.name = name;
        this.accessLevel = accessLevel;
        this.settings = settings;
    }

    public void showUserInfo() {
        System.out.println("Користувач: " + name + ", рівень доступу: " + accessLevel);
    }

    public void updateSettings(String newSettings) { this.settings = newSettings; }

    @Override
    public String toString() {
        return "User{" + "userID=" + userID + ", name='" + name + '\'' + ", accessLevel='" + accessLevel + '\'' + ", settings='" + settings + '\'' + '}';
    }
}