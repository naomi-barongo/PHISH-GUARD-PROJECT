public class SmsDetector extends ThreatDetector {
    @Override
    public AnalysisResult analyze(String content) {
        AnalysisResult result = new AnalysisResult();
        if (content == null || content.trim().isEmpty()) {
            result.determineLevel();
            return result;
        }
        addIfFound(result, content, "congratulations", 15, "Unexpected congratulatory message");
        addIfFound(result, content, "you have won", 20, "Unexpected prize or winnings claim");
        addIfFound(result, content, "claim your", 15, "Message urges the recipient to claim something");
        addIfFound(result, content, "urgent", 20, "Creates urgency or pressure");
        addIfFound(result, content, "verify your account", 20, "Requests account verification");
        addIfFound(result, content, "pin", 40, "May be requesting a sensitive PIN");
        addIfFound(result, content, "otp", 45, "May be requesting a one-time password");
        addIfFound(result, content, "send money", 20, "Requests a money transfer");
        addIfFound(result, content, "click here", 10, "Encourages the recipient to click a link");
        result.determineLevel();
        return result;
    }
}
