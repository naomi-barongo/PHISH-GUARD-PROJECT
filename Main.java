import java.util.Scanner;

public class Main {
    public static final String APP_NAME = "PHISH GUARD";
    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) {
        DataStore.initialize();
        AuthService auth = new AuthService();
        System.out.println("==============================================");
        System.out.println("                 PHISH GUARD");
        System.out.println("       CYBERSECURITY AWARENESS SYSTEM");
        System.out.println("==============================================");
        System.out.println("Educational prototype - use only test examples.");
        System.out.println();

        boolean running = true;
        while (running) {
            System.out.println("\n1. Register account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            int choice = InputHelper.readInt(INPUT, "Choose: ", 1, 3);

            switch (choice) {
                case 1:
                    auth.register(INPUT);
                    break;
              case 2:
    User user = auth.login(INPUT);

    if (user != null) {

        if (user instanceof Admin) {

            AdminDashboard adminDashboard =
                    new AdminDashboard();

            adminDashboard.show(INPUT, user);

        } else {

            showUserMenu(user);
        }
    }
    break;
                case 3:
                    running = false;
                    System.out.println("Thank you for using PHISH GUARD.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        INPUT.close();
    }

    private static void showUserMenu(User user) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n----------------------------------------------");
            System.out.println("Welcome, " + user.getName() + " (" + user.getRole() + ")");
            System.out.println("----------------------------------------------");
            System.out.println("1. Analyse a link");
            System.out.println("2. Analyse an SMS");
            System.out.println("3. Analyse an email");
            System.out.println("4. Save analysis as evidence");
            System.out.println("5. View saved evidence");
            System.out.println("6. Cybersecurity awareness simulation");
            System.out.println("7. Take cybersecurity quiz");
            if (user instanceof Investigator || user instanceof Admin) {
                System.out.println("8. View investigation cases");
                System.out.println("9. Update case status");
            }
            if (user instanceof Admin) {
                System.out.println("10. View system report");
                System.out.println("11. View registered users");
            }
            System.out.println("0. Logout");

            int choice = InputHelper.readInt(INPUT, "Choose: ", 0, 11);
            switch (choice) {
                case 1:
                    analyse(user, "LINK");
                    break;
                case 2:
                    analyse(user, "SMS");
                    break;
                case 3:
                    analyse(user, "EMAIL");
                    break;
                case 4:
                    EvidenceVault.submitEvidence(user, INPUT);
                    break;
                case 5:
                    EvidenceVault.viewEvidence();
                    break;
                case 6:
                    new SocialEngineeringSimulator().start(INPUT);
                    break;
                case 7:
                    new Quiz().start(INPUT, user);
                    break;
                case 8:
                    if (user instanceof Investigator || user instanceof Admin) {
                        InvestigationService.viewCases();
                    } else {
                        System.out.println("Access denied.");
                    }
                    break;
                case 9:
                    if (user instanceof Investigator || user instanceof Admin) {
                        InvestigationService.updateCase(INPUT, user);
                    } else {
                        System.out.println("Access denied.");
                    }
                    break;
                case 10:
                    if (user instanceof Admin) {
                        ReportGenerator.printReport();
                    } else {
                        System.out.println("Access denied.");
                    }
                    break;
                case 11:
                    if (user instanceof Admin) {
                        AuthService.viewUsers();
                    } else {
                        System.out.println("Access denied.");
                    }
                    break;
                case 0:
                    loggedIn = false;
                    System.out.println("Logged out successfully.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void analyse(User user, String type) {
        System.out.println("\nEnter the " + type + " content below.");
        String content = InputHelper.readMultiline(INPUT,
                "Type/paste content, then enter a line containing only END:");
        ThreatDetector detector;
        if (type.equals("LINK")) {
            detector = new LinkDetector();
        } else if (type.equals("SMS")) {
            detector = new SmsDetector();
        } else {
            detector = new EmailDetector();
        }
        AnalysisResult result = detector.analyze(content);
        result.display();
        System.out.print("Save this analysis as digital evidence? (Y/N): ");
        String answer = INPUT.nextLine().trim();
        if (answer.equalsIgnoreCase("Y")) {
            EvidenceVault.saveAnalysis(user, type, content, result);
        }
    }
}
