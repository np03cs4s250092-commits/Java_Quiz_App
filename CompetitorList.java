package coursework;

import java.util.*;

/**
 * Manages a list of QuizCompetitor objects.
 * Provides functionality to add competitors, retrieve statistics, and display leaderboards.
 */
public class CompetitorList {

    private List<QuizCompetitor> competitors;

    /**
     * Constructs a new empty CompetitorList.
     */
    public CompetitorList() {
        competitors = new ArrayList<>();
    }

    /**
     * Constructs a new CompetitorList initialized with an array of competitors.
     *
     * @param array An array of QuizCompetitor objects to add to the list.
     */
    public CompetitorList(QuizCompetitor[] array) {
        competitors = new ArrayList<>();
        for (QuizCompetitor c : array) {
            competitors.add(c);
        }
    }

    /**
     * Adds a competitor to the list.
     *
     * @param c The QuizCompetitor to add.
     */
    public void addCompetitor(QuizCompetitor c) {
        competitors.add(c);
    }

    /**
     * Gets the list of all competitors.
     *
     * @return A list of QuizCompetitor objects.
     */
    public List<QuizCompetitor> getCompetitors() {
        return competitors;
    }

    /**
     * Identifies the top performing competitor based on the overall score.
     *
     * @return The QuizCompetitor with the highest overall score, or null if the list is empty.
     */
    public QuizCompetitor getTopPerformer() {
        if (competitors.isEmpty()) return null;

        QuizCompetitor top = competitors.get(0);
        for (QuizCompetitor c : competitors) {
            if (c.getOverallScore() > top.getOverallScore()) {
                top = c;
            }
        }
        return top;
    }

    /**
     * Calculates the frequency of each score (0-5) across all competitors.
     *
     * @return An integer array of size 6, where index i represents the count of score i.
     */
    public int[] getScoreFrequencies() {
        int[] freq = new int[6]; // index 0–5

        for (QuizCompetitor c : competitors) {
            int[] scores = c.getScoreArray();
            for (int s : scores) {
                if (s >= 0 && s <= 5) {
                    freq[s]++;
                }
            }
        }

        return freq;
    }

    /**
     * Displays a formatted leaderboard to the console.
     * Shows ID, Name, Level, Country, individual scores, and overall score.
     */
    public void displayLeaderboard() {
        System.out.println("ID | Name | Level | Country | Score1 | Score2 | Score3 | Score4 | Score5 | OverallScore");
        System.out.println("-------------------------------------------------------------------------------");

        for (QuizCompetitor c : competitors) {
            int[] s = c.getScoreArray();
            System.out.printf("%d | %s | %s | %s | %d | %d | %d | %d | %d | %.2f\n",
                    c.getCompetitorID(),
                    c.getName().getFullName(),
                    c.getLevel(),
                    c.getCountry(),
                    s[0], s[1], s[2], s[3], s[4],
                    c.getOverallScore());
        }
    }

    /**
     * Displays the frequency of scores to the console.
     */
    public void displayScoreFrequencies() {
        int[] freq = getScoreFrequencies();
        System.out.println("\nScore Frequencies:");
        System.out.println("Score: 0 1 2 3 4 5");
        System.out.print("Count: ");
        for (int i = 0; i <= 5; i++) {
            System.out.print(freq[i] + " ");
        }
        System.out.println();
    }
}

