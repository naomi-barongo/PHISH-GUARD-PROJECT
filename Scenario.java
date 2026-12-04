public class Scenario {
    private String title;
    private String message;
    private String[] options;
    private int safeOption;
    private String explanation;

    public Scenario(String title, String message, String[] options,
                    int safeOption, String explanation) {
        this.title = title;
        this.message = message;
        this.options = options;
        this.safeOption = safeOption;
        this.explanation = explanation;
    }

    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public String[] getOptions() { return options; }
    public int getSafeOption() { return safeOption; }
    public String getExplanation() { return explanation; }
}
