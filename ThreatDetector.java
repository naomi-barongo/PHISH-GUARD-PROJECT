public abstract class ThreatDetector {
    public static final int MAX_RISK_SCORE = 100;

    public abstract AnalysisResult analyze(String content);

    protected void addIfFound(AnalysisResult result, String content,
                              String phrase, int points, String explanation) {
        if (content.toLowerCase().contains(phrase.toLowerCase())) {
            result.addFinding(explanation, points);
        }
    }
}
