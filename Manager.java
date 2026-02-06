package coursework;

/**
 * Manages the quiz competition reports and statistics.
 * Handles the interaction between the data layer and the reporting logic.
 */
public class Manager {

    private CompetitorList competitorList;

    /**
     * Constructs a new Manager object.
     * Retrieves all competitors from the database to initialize the list.
     */
    public Manager() {
        // Get competitors from DB
        QuizCompetitor[] all = DatabaseHandler.getAllCompetitors();
        competitorList = new CompetitorList(all);
    }

    /**
     * Displays the full leaderboard with all competitor details.
     */
    public void showLeaderboard() {
        System.out.println("\n===== LEADERBOARD =====");
        competitorList.displayLeaderboard();
        competitorList.displayScoreFrequencies();
    }

    /**
     * Displays the details of the top performing competitor.
     */
    public void showTopPerformer() {
        QuizCompetitor top = competitorList.getTopPerformer();
        if (top != null) {
            System.out.println("\n===== TOP PERFORMER =====");
            System.out.println(top.getFullDetails());
        } else {
            System.out.println("No competitors found.");
        }
    }

    /**
     * Displays the short details of a competitor given their ID.
     *
     * @param id The ID of the competitor.
     */
    public void showCompetitorByID(int id) {
        for (QuizCompetitor c : competitorList.getCompetitors()) {
            if (c.getCompetitorID() == id) {
                System.out.println(c.getShortDetails());
                return;
            }
        }
        System.out.println("Competitor ID " + id + " not found.");
    }

    /**
     * Gets the CompetitorList object.
     *
     * @return The CompetitorList.
     */
    public CompetitorList getCompetitorList() {
        return competitorList;
    }

    /**
     * Main method for testing the Manager class.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        Manager m = new Manager();

        // Show leaderboard
        m.showLeaderboard();

        // Show top performer
        m.showTopPerformer();

        // Show a competitor by ID (example: 101)
        m.showCompetitorByID(101);
    }
}

