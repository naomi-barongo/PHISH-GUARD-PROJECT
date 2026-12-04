import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;

public class LinkDetector extends ThreatDetector {
    private static final String[] SUSPICIOUS_WORDS = {
        "claim", "reward", "prize", "verify", "urgent", "free-money",
        "account-unlock", "login", "bonus", "gift"
    };
    private static final String[] BRANDS = {
        "mpesa", "safaricom", "equity", "kcb", "paypal", "google", "microsoft"
    };

    @Override
    public AnalysisResult analyze(String content) {
        return analyze(content, false);
    }

    // Overloaded method: lets a caller indicate that the URL is only a classroom test sample.
    public AnalysisResult analyze(String content, boolean classroomSample) {
        AnalysisResult result = new AnalysisResult();
        if (content == null || content.trim().isEmpty()) {
            result.addFinding("No URL was entered", 0);
            result.determineLevel();
            return result;
        }

        String url = content.trim();
        String lower = url.toLowerCase(Locale.ROOT);

        for (String word : SUSPICIOUS_WORDS) {
            if (lower.contains(word)) {
                result.addFinding("URL contains a potentially deceptive keyword: " + word, 15);
            }
        }

        if (lower.startsWith("http://")) {
            result.addFinding("URL uses HTTP rather than HTTPS; this is a caution, not proof of fraud", 10);
        }

        try {
            URI uri = new URI(url);
            String host = uri.getHost();
            if (host == null) {
                result.addFinding("The URL could not be parsed as a normal web address", 20);
            } else {
                String domain = host.toLowerCase(Locale.ROOT);
                if (domain.matches("\\d{1,3}(\\.\\d{1,3}){3}")) {
                    result.addFinding("The address uses a numeric IP address instead of a domain name", 20);
                }
                for (String brand : BRANDS) {
                    if (domain.contains(brand) && !isOfficialExample(domain, brand)) {
                        result.addFinding("Brand-related wording appears in the domain; verify the exact official domain", 20);
                        break;
                    }
                }
                if (domain.contains("example.com") || domain.endsWith(".example")) {
                    result.addFinding("This uses a reserved example domain intended for demonstrations", 15);
                }
                if (domain.split("\\.").length >= 5) {
                    result.addFinding("The domain has an unusually deep subdomain structure", 15);
                }
                if (uri.getUserInfo() != null) {
                    result.addFinding("The URL contains user-information before the host", 20);
                }
            }
        } catch (URISyntaxException ex) {
            result.addFinding("The entered text is not a valid URL format", 20);
        }

        if (classroomSample) {
            result.addFinding("Marked as a classroom demonstration sample", 0);
        }
        result.determineLevel();
        return result;
    }

    private boolean isOfficialExample(String domain, String brand) {
        // This list is deliberately not a live trust list. It is only a basic teaching example.
        return (brand.equals("safaricom") && domain.equals("www.safaricom.co.ke"));
    }
}
