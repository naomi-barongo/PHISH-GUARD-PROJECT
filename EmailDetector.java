public class EmailDetector extends ThreatDetector {
    @Override
    public AnalysisResult analyze(String content) {
        AnalysisResult result = new AnalysisResult();
        if (content == null || content.trim().isEmpty()) {
            result.determineLevel();
            return result;
        }
        addIfFound(result, content, "dear customer", 10, "Generic greeting rather than a personalised message");
        addIfFound(result, content, "account suspended", 20, "Threatens account suspension");
        addIfFound(result, content, "immediately", 10, "Uses pressure language");
        addIfFound(result, content, "password", 40, "Mentions a password request or reset");
        addIfFound(result, content, "verify your identity", 20, "Requests identity verification");
        addIfFound(result, content, "bank details", 35, "Mentions sensitive financial information");
        addIfFound(result, content, "attachment", 10, "Mentions an attachment that should be checked carefully");
        addIfFound(result, content, "click here", 10, "Encourages clicking a link");
        addIfFound(result, content, "otp", 40, "May be requesting a one-time password");
        result.determineLevel();
        return result;
    }
}
