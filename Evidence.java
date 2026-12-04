import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evidence {
    private String evidenceId;
    private String submittedBy;
    private String type;
    private String content;
    private int riskScore;
    private String riskLevel;
    private String findings;
    private String dateTime;

    public Evidence(String evidenceId, String submittedBy, String type, String content,
                    int riskScore, String riskLevel, String findings, String dateTime) {
        this.evidenceId = evidenceId;
        this.submittedBy = submittedBy;
        this.type = type;
        this.content = content;
        this.riskScore = riskScore;
        this.riskLevel = riskLevel;
        this.findings = findings;
        this.dateTime = dateTime;
    }

    public static Evidence create(String username, String type, String content, AnalysisResult result) {
        String id = "EV-" + System.currentTimeMillis();
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        result.determineLevel();
        return new Evidence(id, username, type, content, result.getRiskScore(),
                result.getRiskLevel(), result.findingsAsText(), date);
    }

    public String getEvidenceId() { return evidenceId; }
    public String getSubmittedBy() { return submittedBy; }
    public String getType() { return type; }
    public String getContent() { return content; }
    public int getRiskScore() { return riskScore; }
    public String getRiskLevel() { return riskLevel; }
    public String getFindings() { return findings; }
    public String getDateTime() { return dateTime; }
}
