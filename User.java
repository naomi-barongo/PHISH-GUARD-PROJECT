public abstract class User {
    private String username;
    private String passwordHash;
    private String name;
    private String role;

    public User(String username, String passwordHash, String name, String role) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.name = name;
        this.role = role;
    }

    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public String getName() { return name; }
    public String getRole() { return role; }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) this.name = name.trim();
    }

    public abstract String getDashboardMessage();
}
