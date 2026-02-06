package coursework;

/**
 * Represents a quiz competitor with personal details and quiz scores.
 * Inherits basic functionality from the class structure but composition is used here with Name.
 */
public class QuizCompetitor {

    private int competitorID;
    private Name name;
    private String level;
    private String country;
    private int[] scores;

    /**
     * Constructs a new QuizCompetitor.
     *
     * @param competitorID The unique ID of the competitor.
     * @param name         The Name object representing the competitor's name.
     * @param level        The difficulty level (Beginner, Intermediate, Advanced).
     * @param country      The country of origin.
     * @param scores       An array of scores achieved in the quiz.
     */
    public QuizCompetitor(int competitorID, Name name, String level, String country, int[] scores) {
        this.competitorID = competitorID;
        this.name = name;
        this.level = level;
        this.country = country;
        this.scores = scores;
    }

    /**
     * Gets the competitor's ID.
     *
     * @return The competitor ID.
     */
    public int getCompetitorID() {
        return competitorID;
    }

    /**
     * Sets the competitor's ID.
     * This is primarily used for synchronizing with database auto-increment values.
     *
     * @param competitorID The new competitor ID.
     */
    public void setCompetitorID(int competitorID) {
        this.competitorID = competitorID;
    }

    /**
     * Gets the competitor's name.
     *
     * @return The Name object.
     */
    public Name getName() {
        return name;
    }

    /**
     * Gets the competitor's level.
     *
     * @return The level string (e.g., "Beginner").
     */
    public String getLevel() {
        return level;
    }

    /**
     * Gets the competitor's country.
     *
     * @return The country name.
     */
    public String getCountry() {
        return country;
    }

    /**
     * Gets the array of scores.
     *
     * @return An integer array of scores.
     */
    public int[] getScoreArray() {
        return scores;
    }

    /**
     * Sets the array of scores.
     *
     * @param scores The new array of scores.
     */
    public void setScoreArray(int[] scores) {
        this.scores = scores;
    }

    /**
     * Calculates the overall score based on the average and difficulty level.
     * Weights: Beginner (0.7), Intermediate (0.8), Advanced (0.9).
     *
     * @return The weighted overall score.
     */
    public double getOverallScore() {
        int total = 0;
        for (int s : scores) {
            total += s;
        }

        double average = total / 5.0;

        if (level.equalsIgnoreCase("Beginner")) return average * 0.7;
        if (level.equalsIgnoreCase("Intermediate")) return average * 0.8;
        if (level.equalsIgnoreCase("Advanced")) return average * 0.9;

        return average;
    }

    /**
     * Returns a formatted string with full details about the competitor.
     *
     * @return A multi-line string description.
     */
    public String getFullDetails() {
        return "Competitor number " + competitorID +
                ", name " + name.getFullName() +
                ", country " + country + ".\n" +
                name.getFirstName() + " is a " + level +
                " and has an overall score of " + getOverallScore() + ".";
    }

    /**
     * Returns a short summary string of the competitor.
     *
     * @return A single-line summary string.
     */
    public String getShortDetails() {
        return "CN " + competitorID +
                " (" + name.getInitials() + ") has overall score " +
                getOverallScore() + ".";
    }
}

