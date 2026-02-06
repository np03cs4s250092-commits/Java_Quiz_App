package coursework;

import java.sql.*;
import java.util.ArrayList;

/**
 * Handles database operations for Quiz Questions.
 * Retrieves questions based on difficulty level.
 */
public class QuestionDBHandler {

    private static final String URL = "jdbc:mysql://localhost:3306/CompetitionDB";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    /**
     * Retrieves questions from the database for a specific difficulty level.
     *
     * @param level The difficulty level (Beginner, Intermediate, Advanced).
     * @return An array of Question objects.
     */
    public static Question[] getQuestionsByLevel(String level) {

        ArrayList<Question> list = new ArrayList<>();
        String sql = "SELECT * FROM Questions WHERE level = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, level);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String[] options = {
                        rs.getString("option1"),
                        rs.getString("option2"),
                        rs.getString("option3"),
                        rs.getString("option4")
                };

                list.add(new Question(
                        rs.getString("questionText"),
                        options,
                        rs.getInt("correctOption")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list.toArray(new Question[0]);
    }
}

