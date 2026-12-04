
import java.util.Scanner;

public class AdminDashboard {

    public void show(Scanner input, User user) {

        if (!(user instanceof Admin)) {
            System.out.println("Access denied. Admin account required.");
            return;
        }

        boolean running = true;

        while (running) {

            System.out.println("\n================================================");
            System.out.println("                  PHISH GUARD");
            System.out.println("                   ADMIN PANEL");
            System.out.println("================================================");
            System.out.println("Welcome, " + user.getName());
            System.out.println("Role: " + user.getRole());
            System.out.println("------------------------------------------------");

            System.out.println("1. View system security report");
            System.out.println("2. View registered users");
            System.out.println("3. View all digital evidence");
            System.out.println("4. View investigation cases");
            System.out.println("5. Update investigation case");
            System.out.println("6. Analyse a suspicious link");
            System.out.println("7. Analyse a suspicious SMS");
            System.out.println("8. Analyse a suspicious email");
            System.out.println("0. Logout");

            System.out.println("================================================");

            int choice = InputHelper.readInt(
                    input, "Choose an option: ", 0, 8
            );

            switch (choice) {

                case 1:
                    ReportGenerator.printReport();
                    break;

                case 2:
                    AuthService.viewUsers();
                    break;

                case 3:
                    EvidenceVault.viewEvidence();
                    break;

                case 4:
                    InvestigationService.viewCases();
                    break;

                case 5:
                    InvestigationService.updateCase(input, user);
                    break;

                case 6:
                    analyse(input, user, "LINK");
                    break;

                case 7:
                    analyse(input, user, "SMS");
                    break;

                case 8:
                    analyse(input, user, "EMAIL");
                    break;

                case 0:
                    running = false;
                    System.out.println(
                            "Admin logged out successfully."
                    );
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void analyse(
            Scanner input, User user, String type) {

        System.out.println(
                "\nEnter the " + type + " content below."
        );

        String content = InputHelper.readMultiline(
                input,
                "Type/paste content, then enter END on a new line:"
        );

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

        System.out.print(
                "Save this analysis as digital evidence? (Y/N): "
        );

        String answer = input.nextLine().trim();

        if (answer.equalsIgnoreCase("Y")) {
            EvidenceVault.saveAnalysis(
                    user, type, content, result
            );
        }
    }
}
