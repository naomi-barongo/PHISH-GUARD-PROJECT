import java.util.Scanner;

public class SocialEngineeringSimulator {
    private Scenario[] scenarios;

    public SocialEngineeringSimulator() {
        scenarios = new Scenario[] {
            new Scenario("Unexpected M-Pesa reward",
                "A message says you have won KSh 50,000 and asks for your M-Pesa PIN.",
                new String[] {"Send the PIN", "Ignore and report the message", "Forward it to friends"},
                2, "Never share your PIN or OTP. Verify promotions through official channels."),
            new Scenario("Fake customer-care call",
                "A caller claims to be support staff and asks you to read an OTP aloud.",
                new String[] {"Read the OTP", "End the call and contact the provider using an official number",
                              "Share your account password"},
                2, "A genuine support agent should not ask you to disclose your OTP or PIN."),
            new Scenario("Online job offer",
                "A recruiter promises a job but asks you to pay a registration fee immediately.",
                new String[] {"Pay immediately", "Check the company independently before taking action",
                              "Send your identity documents to the number"},
                2, "Research the employer independently and be cautious of upfront payment demands.")
        };
    }

    public void start(Scanner input) {
        int score = 0;
        System.out.println("\n--- SOCIAL ENGINEERING SIMULATOR ---");
        for (Scenario scenario : scenarios) {
            System.out.println("\n" + scenario.getTitle());
            System.out.println(scenario.getMessage());
            String[] options = scenario.getOptions();
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ". " + options[i]);
            }
            int answer = InputHelper.readInt(input, "Your response: ", 1, options.length);
            if (answer == scenario.getSafeOption()) {
                System.out.println("Correct! That is the safest response.");
                score++;
            } else {
                System.out.println("That response could put you at risk.");
            }
            System.out.println("Why: " + scenario.getExplanation());
        }
        System.out.println("\nSimulation score: " + score + "/" + scenarios.length);
    }
}
