package coursework;

/**
 * Represents a single quiz question with multiple-choice options.
 * Stores the question text, available options, and the index of the correct answer.
 */
public class Question {
    private String questionText;
    private String[] options; // 4 options
    private int correctOption; // 0-based index (0 to 3)

    /**
     * Constructs a new Question object.
     *
     * @param questionText  The text of the question.
     * @param options       An array of 4 possible answers.
     * @param correctOption The index of the correct option (0-3).
     */
    public Question(String questionText, String[] options, int correctOption) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }

    /**
     * Gets the question text.
     *
     * @return The question text.
     */
    public String getQuestionText() {
        return questionText;
    }

    /**
     * Gets the available options for the question.
     *
     * @return An array of option strings.
     */
    public String[] getOptions() {
        return options;
    }

    /**
     * Gets the index of the correct option.
     *
     * @return The 0-based index of the correct option.
     */
    public int getCorrectOption() {
        return correctOption;
    }
}

