import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

public class DataStore {
    public static final String DATA_DIR = "data";
    public static final String USERS_FILE = DATA_DIR + File.separator + "users.txt";
    public static final String EVIDENCE_FILE = DATA_DIR + File.separator + "evidence.txt";
    public static final String CASES_FILE = DATA_DIR + File.separator + "cases.txt";
    public static final String SCORES_FILE = DATA_DIR + File.separator + "scores.txt";

    public static void initialize() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) dir.mkdirs();
        createIfMissing(USERS_FILE);
        createIfMissing(EVIDENCE_FILE);
        createIfMissing(CASES_FILE);
        createIfMissing(SCORES_FILE);

        // First-run demonstration administrator. Change this password after the first login.
        if (readLines(USERS_FILE).isEmpty()) {
            String hash = SecurityUtil.hashPassword("Admin@123");
            appendLine(USERS_FILE, "admin|" + hash + "|System Administrator|ADMIN");
            System.out.println("First-run admin account created: username=admin, password=Admin@123");
        }
    }

    private static void createIfMissing(String path) {
        try {
            File file = new File(path);
            if (!file.exists()) file.createNewFile();
        } catch (IOException ex) {
            System.out.println("Could not create data file: " + path);
        }
    }

    public static List<String> readLines(String path) {
        List<String> lines = new ArrayList<String>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) lines.add(line);
            }
        } catch (IOException ignored) { }
        return lines;
    }

    public static void appendLine(String path, String line) {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(path, true), StandardCharsets.UTF_8))) {
            writer.write(line);
            writer.newLine();
        } catch (IOException ex) {
            System.out.println("Could not save data to " + path);
        }
    }

    public static void writeLines(String path, List<String> lines) {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(path, false), StandardCharsets.UTF_8))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException ex) {
            System.out.println("Could not update data file " + path);
        }
    }

    public static String encode(String value) {
        return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    public static String decode(String value) {
        return new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
    }
}
