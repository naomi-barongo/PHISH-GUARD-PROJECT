public class Investigator extends User {
    public Investigator(String username, String passwordHash, String name) {
        super(username, passwordHash, name, "INVESTIGATOR");
    }

    @Override
    public String getDashboardMessage() {
        return "You can review submitted evidence and update investigation cases.";
    }
}
