import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EvidenceVault {
    public static void saveAnalysis(User user, String type, String content, AnalysisResult result) {
        Evidence evidence = Evidence.create(user.getUsername(), type, content, result);
        DataStore.appendLine(DataStore.EVIDENCE_FILE, DataStore.encode(evidence.getEvidenceId()) + "|"
                + DataStore.encode(evidence.getSubmittedBy()) + "|"
                + DataStore.encode(evidence.getType()) + "|"
                + DataStore.encode(evidence.getContent()) + "|"
                + evidence.getRiskScore() + "|"
                + DataStore.encode(evidence.getRiskLevel()) + "|"
                + DataStore.encode(evidence.getFindings()) + "|"
                + DataStore.encode(evidence.getDateTime()));

        String caseId = "CASE-" + System.currentTimeMillis();
        CaseFile caseFile = new CaseFile(caseId, evidence.getEvidenceId());
        DataStore.appendLine(DataStore.CASES_FILE, DataStore.encode(caseFile.getCaseId()) + "|"
                + DataStore.encode(caseFile.getEvidenceId()) + "|"
                + DataStore.encode(caseFile.getStatus()) + "|"
                + DataStore.encode(caseFile.getInvestigator()) + "|"
                + DataStore.encode(caseFile.getNotes()));
        System.out.println("Evidence saved. Evidence ID: " + evidence.getEvidenceId());
        System.out.println("A case has been opened. Case ID: " + caseId);
    }

    public static void submitEvidence(User user, Scanner input) {
        System.out.println("\n1. Link  2. SMS  3. Email");
        int typeChoice = InputHelper.readInt(input, "Evidence type: ", 1, 3);
        String type = typeChoice == 1 ? "LINK" : (typeChoice == 2 ? "SMS" : "EMAIL");
        String content = InputHelper.readMultiline(input,
                "Paste the content. Enter END on a new line when finished:");
        ThreatDetector detector = type.equals("LINK") ? new LinkDetector()
                : (type.equals("SMS") ? new SmsDetector() : new EmailDetector());
        AnalysisResult result = detector.analyze(content);
        result.display();

        Evidence evidence = Evidence.create(user.getUsername(), type, content, result);
        DataStore.appendLine(DataStore.EVIDENCE_FILE, DataStore.encode(evidence.getEvidenceId()) + "|"
                + DataStore.encode(evidence.getSubmittedBy()) + "|"
                + DataStore.encode(evidence.getType()) + "|"
                + DataStore.encode(evidence.getContent()) + "|"
                + evidence.getRiskScore() + "|"
                + DataStore.encode(evidence.getRiskLevel()) + "|"
                + DataStore.encode(evidence.getFindings()) + "|"
                + DataStore.encode(evidence.getDateTime()));

        String caseId = "CASE-" + System.currentTimeMillis();
        CaseFile caseFile = new CaseFile(caseId, evidence.getEvidenceId());
        DataStore.appendLine(DataStore.CASES_FILE, DataStore.encode(caseFile.getCaseId()) + "|"
                + DataStore.encode(caseFile.getEvidenceId()) + "|"
                + DataStore.encode(caseFile.getStatus()) + "|"
                + DataStore.encode(caseFile.getInvestigator()) + "|"
                + DataStore.encode(caseFile.getNotes()));
        System.out.println("Evidence saved. Evidence ID: " + evidence.getEvidenceId());
        System.out.println("A case has been opened. Case ID: " + caseId);
    }

    public static void viewEvidence() {
        System.out.println("\n--- DIGITAL EVIDENCE VAULT ---");
        List<String> lines = DataStore.readLines(DataStore.EVIDENCE_FILE);
        if (lines.isEmpty()) {
            System.out.println("No evidence has been submitted yet.");
            return;
        }
        for (String line : lines) {
            try {
                String[] p = line.split("\\|", -1);
                if (p.length < 8) continue;
                System.out.println("--------------------------------");
                System.out.println("ID: " + DataStore.decode(p[0]));
                System.out.println("Submitted by: " + DataStore.decode(p[1]));
                System.out.println("Type: " + DataStore.decode(p[2]));
                System.out.println("Content: " + DataStore.decode(p[3]));
                System.out.println("Risk: " + p[4] + "/100 - " + DataStore.decode(p[5]));
                System.out.println("Findings: " + DataStore.decode(p[6]));
                System.out.println("Date: " + DataStore.decode(p[7]));
            } catch (Exception ex) {
                System.out.println("A stored evidence record could not be read.");
            }
        }
    }
}
