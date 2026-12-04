public class Question {
    private String prompt;
    private String[] options;
    private int correctOption;
    private String explanation;

    public Question(String prompt, String[] options, int correctOption, String explanation) {
        this.prompt = prompt;
        this.options = options;
        this.correctOption = correctOption;
        this.explanation = explanation;
    }

    public String getPrompt() { return prompt; }
    public String[] getOptions() { return options; }
    public int getCorrectOption() { return correctOption; }
    public String getExplanation() { return explanation; }
}
