public class CaseFile {
    private String caseId;
    private String evidenceId;
    private String status;
    private String investigator;
    private String notes;

    public CaseFile(String caseId, String evidenceId) {
        this(caseId, evidenceId, "NEW", "Unassigned", "No investigation notes yet");
    }

    public CaseFile(String caseId, String evidenceId, String status,
                    String investigator, String notes) {
        this.caseId = caseId;
        this.evidenceId = evidenceId;
        this.status = status;
        this.investigator = investigator;
        this.notes = notes;
    }

    public String getCaseId() { return caseId; }
    public String getEvidenceId() { return evidenceId; }
    public String getStatus() { return status; }
    public String getInvestigator() { return investigator; }
    public String getNotes() { return notes; }

    public void update(String status, String investigator, String notes) {
        this.status = status;
        this.investigator = investigator;
        this.notes = notes;
    }
}
