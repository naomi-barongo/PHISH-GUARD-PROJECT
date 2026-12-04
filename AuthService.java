import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AuthService {
    private List<User> users = new ArrayList<User>();

    public AuthService() {
        loadUsers();
    }

    public void register(Scanner input) {
        System.out.println("\n--- CREATE ACCOUNT ---");
        String name = InputHelper.readNonEmpty(input, "Full name: ");
        String username = InputHelper.readNonEmpty(input, "Username: ");
        if (findUser(username) != null) {
            System.out.println("That username already exists.");
            return;
        }
        String password = InputHelper.readNonEmpty(input, "Password: ");
        System.out.println("Account type: 1. Normal user  2. Investigator");
        int type = InputHelper.readInt(input, "Choose: ", 1, 2);
        String hash = SecurityUtil.hashPassword(password);
        User user = type == 2
                ? new Investigator(username, hash, name)
                : new NormalUser(username, hash, name);
        users.add(user);
        saveUsers();
        System.out.println("Account created successfully. You can now log in.");
    }

    public User login(Scanner input) {
        System.out.println("\n--- LOGIN ---");
        String username = InputHelper.readNonEmpty(input, "Username: ");
        String password = InputHelper.readNonEmpty(input, "Password: ");
        User user = findUser(username);
        if (user != null && user.getPasswordHash().equals(SecurityUtil.hashPassword(password))) {
            System.out.println("Login successful. " + user.getDashboardMessage());
            return user;
        }
        System.out.println("Incorrect username or password.");
        return null;
    }

    private User findUser(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) return user;
        }
        return null;
    }

    private void loadUsers() {
        users.clear();
        for (String line : DataStore.readLines(DataStore.USERS_FILE)) {
            String[] p = line.split("\\|", -1);
            if (p.length != 4) continue;
            if (p[3].equals("ADMIN")) users.add(new Admin(p[0], p[1], p[2]));
            else if (p[3].equals("INVESTIGATOR")) users.add(new Investigator(p[0], p[1], p[2]));
            else users.add(new NormalUser(p[0], p[1], p[2]));
        }
    }

    private void saveUsers() {
        List<String> lines = new ArrayList<String>();
        for (User user : users) {
            lines.add(user.getUsername() + "|" + user.getPasswordHash() + "|"
                    + user.getName().replace("|", " ") + "|" + user.getRole());
        }
        DataStore.writeLines(DataStore.USERS_FILE, lines);
    }

    public static void viewUsers() {
        System.out.println("\n--- REGISTERED USERS ---");
        for (String line : DataStore.readLines(DataStore.USERS_FILE)) {
            String[] p = line.split("\\|", -1);
            if (p.length == 4) System.out.println(p[2] + " | " + p[0] + " | " + p[3]);
        }
    }
}
