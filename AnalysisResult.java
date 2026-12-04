import java.util.ArrayList;
import java.util.List;

public class AnalysisResult {
    private int riskScore;
    private String riskLevel;
    private List<String> findings = new ArrayList<String>();

    public void addFinding(String finding, int points) {
        findings.add(finding + " (+" + points + ")");
        riskScore += points;
        if (riskScore > ThreatDetector.MAX_RISK_SCORE) {
            riskScore = ThreatDetector.MAX_RISK_SCORE;
        }
    }

    public void setRiskScore(int score) {
        riskScore = Math.max(0, Math.min(ThreatDetector.MAX_RISK_SCORE, score));
    }

    public int getRiskScore() { return riskScore; }
    public String getRiskLevel() { return riskLevel; }
    public List<String> getFindings() { return findings; }

    public void determineLevel() {
        if (riskScore >= 60) riskLevel = "HIGH RISK";
        else if (riskScore >= 30) riskLevel = "MEDIUM RISK";
        else if (riskScore >= 1) riskLevel = "LOW RISK";
        else riskLevel = "UNKNOWN / NO OBVIOUS WARNING SIGNS";
    }

    public void display() {
        determineLevel();
        System.out.println("\n========== ANALYSIS RESULT ==========");
        System.out.println("Risk score: " + riskScore + "/100");
        System.out.println("Risk level: " + riskLevel);
        if (findings.isEmpty()) {
            System.out.println("No programmed warning signs were found.");
        } else {
            System.out.println("Warning signs:");
            for (String finding : findings) System.out.println("- " + finding);
        }
        System.out.println("Note: This is a rule-based educational assessment, not proof of fraud.");
        System.out.println("=====================================");
    }

    public String findingsAsText() {
        if (findings.isEmpty()) return "No programmed warning signs found";
        return String.join("; ", findings);
    }
}
