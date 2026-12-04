import java.util.Scanner;

public class Quiz {
    private Question[] questions;

    public Quiz() {
        questions = new Question[] {
            new Question("Should you share your one-time password (OTP)?",
                new String[] {"Yes, with anyone claiming to help", "No, keep it private", "Post it online"},
                2, "An OTP is private. Never disclose it to another person."),
            new Question("What should you do with an unexpected prize link?",
                new String[] {"Click immediately", "Check it independently before trusting it",
                              "Enter your PIN"},
                2, "Unexpected prizes and links should be verified through official channels."),
            new Question("Does HTTPS guarantee that a website is genuine?",
                new String[] {"Yes, always", "No, it only indicates an encrypted connection",
                              "Only on phones"},
                2, "Scam websites can also use HTTPS."),
            new Question("What is phishing?",
                new String[] {"A method of tricking people into revealing information",
                              "A computer update", "A safe payment method"},
                1, "Phishing uses deceptive messages or websites to steal information.")
        };
    }

    public void start(Scanner input, User user) {
        int score = 0;
        System.out.println("\n--- CYBERSECURITY QUIZ ---");
        for (int i = 0; i < questions.length; i++) {
            Question q = questions[i];
            System.out.println("\nQ" + (i + 1) + ". " + q.getPrompt());
            String[] options = q.getOptions();
            for (int j = 0; j < options.length; j++) {
                System.out.println((j + 1) + ". " + options[j]);
            }
            int answer = InputHelper.readInt(input, "Answer: ", 1, options.length);
            if (answer == q.getCorrectOption()) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Not quite.");
            }
            System.out.println(q.getExplanation());
        }
        System.out.println("\n" + user.getName() + ", your score is " + score + "/" + questions.length);
        DataStore.appendLine(DataStore.SCORES_FILE,
                DataStore.encode(user.getUsername()) + "|" + score + "|" + questions.length);
    }
}
