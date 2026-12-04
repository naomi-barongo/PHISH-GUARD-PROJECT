import java.util.Scanner;

public class InputHelper {
    public static int readInt(Scanner input, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            try {
                int number = Integer.parseInt(value);
                if (number >= min && number <= max) return number;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a number from " + min + " to " + max + ".");
        }
    }

    public static String readNonEmpty(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    public static String readMultiline(Scanner input, String prompt) {
        System.out.println(prompt);
        StringBuilder builder = new StringBuilder();
        while (true) {
            String line = input.nextLine();
            if (line.equalsIgnoreCase("END")) break;
            if (builder.length() > 0) builder.append(" ");
            builder.append(line);
        }
        return builder.toString().trim();
    }
}
