public class Admin extends User {
    public Admin(String username, String passwordHash, String name) {
        super(username, passwordHash, name, "ADMIN");
    }

    @Override
    public String getDashboardMessage() {
        return "You can manage users and view system-wide security reports.";
    }
}
