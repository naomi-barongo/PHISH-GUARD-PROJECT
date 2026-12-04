public class NormalUser extends User {
    public NormalUser(String username, String passwordHash, String name) {
        super(username, passwordHash, name, "USER");
    }

    @Override
    public String getDashboardMessage() {
        return "You can analyse suspicious content and learn how to stay safe online.";
    }
}
