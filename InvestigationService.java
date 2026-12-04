import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InvestigationService {
    public static void viewCases() {
        System.out.println("\n--- INVESTIGATION CASES ---");
        List<String> cases = DataStore.readLines(DataStore.CASES_FILE);
        if (cases.isEmpty()) {
            System.out.println("No cases are available.");
            return;
        }
        for (String line : cases) {
            String[] p = line.split("\\|", -1);
            if (p.length == 5) {
                System.out.println(DataStore.decode(p[0]) + " | Evidence: "
                        + DataStore.decode(p[1]) + " | " + DataStore.decode(p[2])
                        + " | Investigator: " + DataStore.decode(p[3]));
                System.out.println("Notes: " + DataStore.decode(p[4]));
            }
        }
    }

    public static void updateCase(Scanner input, User user) {
        List<String> oldLines = DataStore.readLines(DataStore.CASES_FILE);
        if (oldLines.isEmpty()) {
            System.out.println("There are no cases to update.");
            return;
        }
        viewCases();
        String target = InputHelper.readNonEmpty(input, "Enter case ID to update: ");
        List<String> newLines = new ArrayList<String>();
        boolean found = false;
        for (String line : oldLines) {
            String[] p = line.split("\\|", -1);
            if (p.length == 5 && DataStore.decode(p[0]).equalsIgnoreCase(target)) {
                found = true;
                System.out.println("1. NEW  2. UNDER INVESTIGATION  3. RESOLVED  4. FALSE ALARM");
                int statusChoice = InputHelper.readInt(input, "New status: ", 1, 4);
                String[] statuses = {"NEW", "UNDER INVESTIGATION", "RESOLVED", "FALSE ALARM"};
                String notes = InputHelper.readNonEmpty(input, "Investigation notes: ");
                p[2] = DataStore.encode(statuses[statusChoice - 1]);
                p[3] = DataStore.encode(user.getUsername());
                p[4] = DataStore.encode(notes);
                line = String.join("|", p);
            }
            newLines.add(line);
        }
        if (found) {
            DataStore.writeLines(DataStore.CASES_FILE, newLines);
            System.out.println("Case updated successfully.");
        } else {
            System.out.println("Case ID was not found.");
        }
    }
}
