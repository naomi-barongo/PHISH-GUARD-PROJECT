import java.util.List;

public class ReportGenerator {
    public static void printReport() {
        List<String> evidence = DataStore.readLines(DataStore.EVIDENCE_FILE);
        List<String> cases = DataStore.readLines(DataStore.CASES_FILE);
        int high = 0, medium = 0, low = 0, unknown = 0;
        for (String line : evidence) {
            String[] p = line.split("\\|", -1);
            if (p.length >= 6) {
                String level = DataStore.decode(p[5]);
                if (level.equals("HIGH RISK")) high++;
                else if (level.equals("MEDIUM RISK")) medium++;
                else if (level.equals("LOW RISK")) low++;
                else unknown++;
            }
        }
        int resolved = 0, underInvestigation = 0, newCases = 0, falseAlarm = 0;
        for (String line : cases) {
            String[] p = line.split("\\|", -1);
            if (p.length >= 3) {
                String status = DataStore.decode(p[2]);
                if (status.equals("RESOLVED")) resolved++;
                else if (status.equals("UNDER INVESTIGATION")) underInvestigation++;
                else if (status.equals("FALSE ALARM")) falseAlarm++;
                else newCases++;
            }
        }
        System.out.println("\n========== SECURITY REPORT ==========");
        System.out.println("Total evidence records: " + evidence.size());
        System.out.println("High risk: " + high);
        System.out.println("Medium risk: " + medium);
        System.out.println("Low risk: " + low);
        System.out.println("Unknown/no obvious warning signs: " + unknown);
        System.out.println("\nTotal cases: " + cases.size());
        System.out.println("New: " + newCases);
        System.out.println("Under investigation: " + underInvestigation);
        System.out.println("Resolved: " + resolved);
        System.out.println("False alarm: " + falseAlarm);
        System.out.println("=====================================");
    }
}
