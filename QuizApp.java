package coursework;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * The main application class for the Quiz System.
 * Handles the Graphical User Interface (GUI), user navigation, and quiz logic.
 */
public class QuizApp {

    // --- GUI Components ---
    private JFrame frame;
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 16);
    private static final Font BODY_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Color BG_COLOR = new Color(245, 247, 250);
    private static final Color PRIMARY_COLOR = new Color(51, 122, 183); 
    private static final Color TEXT_COLOR = new Color(51, 51, 51);

    // --- Data ---
    private QuizCompetitor currentUser;
    private Question[] questions;
    private int[] answers;
    private int currentQuestionIndex = 0;

    /**
     * Constructs the QuizApp and initializes the GUI.
     */
    public QuizApp() {
        initializeFrame();
        showLoginPanel();
    }

    /**
     * Initializes the main JFrame settings.
     */
    private void initializeFrame() {
        frame = new JFrame("Quiz Application");
        frame.setSize(800, 600); // Larger default size
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        // Do NOT set visible here yet, or do it after content is added.
        // We will make it visible after first panel is set.
        frame.setVisible(true);
    }

    // --- HELPER: update content pane ---

    /**
     * Switches the current content pane of the frame to the new panel.
     *
     * @param newPanel The JPanel to display.
     */
    private void switchPanel(JPanel newPanel) {
        frame.setContentPane(newPanel);
        frame.revalidate();
        frame.repaint();
        // Do NOT call pack() to preserve window size/state
    }

    // --- 1. LOGIN SCREEN ---

    /**
     * Displays the login panel where users enter their details.
     */
    private void showLoginPanel() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BG_COLOR);

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                new EmptyBorder(30, 40, 30, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        JLabel titleLabel = new JLabel("Welcome to QuizApp", SwingConstants.CENTER);
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(PRIMARY_COLOR);
        card.add(titleLabel, gbc);

        gbc.gridy++;
        gbc.gridwidth = 1;
        JLabel nameLbl = new JLabel("Full Name:");
        nameLbl.setFont(BODY_FONT);
        card.add(nameLbl, gbc);

        gbc.gridx = 1;
        JTextField nameField = new JTextField(15);
        nameField.setFont(BODY_FONT);
        card.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        JLabel countryLbl = new JLabel("Country:");
        countryLbl.setFont(BODY_FONT);
        card.add(countryLbl, gbc);

        gbc.gridx = 1;
        JTextField countryField = new JTextField(15);
        countryField.setFont(BODY_FONT);
        card.add(countryField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        JLabel levelLbl = new JLabel("Level:");
        levelLbl.setFont(BODY_FONT);
        card.add(levelLbl, gbc);

        gbc.gridx = 1;
        String[] levels = {"Beginner", "Intermediate", "Advanced"};
        JComboBox<String> levelBox = new JComboBox<>(levels);
        levelBox.setFont(BODY_FONT);
        levelBox.setBackground(Color.WHITE);
        card.add(levelBox, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JButton loginBtn = createStyledButton("Login");
        card.add(loginBtn, gbc);

        mainPanel.add(card);

        loginBtn.addActionListener(e -> {
            String fullName = nameField.getText().trim();
            String country = countryField.getText().trim();
            String level = (String) levelBox.getSelectedItem();

            if (fullName.isEmpty() || country.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill in all fields.");
                return;
            }

            String[] parts = fullName.split(" ");
            String fName = parts[0];
            String lName = parts.length > 1 ? parts[1] : "";
            Name nameObj = new Name(fName, lName);

            currentUser = new QuizCompetitor(0, nameObj, level, country, new int[5]);
            
            // Generate/Load questions
            loadQuestions();
            
            showMenuPanel();
        });

        switchPanel(mainPanel);
    }

    /**
     * Loads questions from the database based on the user's level.
     * Initializes the answers array.
     */
    private void loadQuestions() {
        questions = QuestionDBHandler.getQuestionsByLevel(currentUser.getLevel());
        if (questions.length != 25) {
            JOptionPane.showMessageDialog(frame, "Error: Expected 25 questions, found " + questions.length);
            // Ideally handle this gracefully, for now we assume DB is correct or exit
            System.exit(1); 
        }
        answers = new int[questions.length];
        
        // Initialize answers with -1 (unanswered)
        for(int i=0; i<answers.length; i++) answers[i] = -1;
    }

    // --- 2. MAIN MENU ---

    /**
     * Displays the main menu panel.
     */
    private void showMenuPanel() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BG_COLOR);

        // Card Panel
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                new EmptyBorder(40, 60, 40, 60)
        ));
        
        // Consistent size with other screens
        card.setPreferredSize(new Dimension(500, 450));

        // 1. Welcome Title
        JLabel title = new JLabel("Quiz Dashboard");
        title.setFont(TITLE_FONT);
        title.setForeground(PRIMARY_COLOR);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(title);
        
        card.add(Box.createVerticalStrut(10));
        
        // 2. User Info
        JLabel userLabel = new JLabel("Welcome, " + currentUser.getName().getFirstName());
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        userLabel.setForeground(Color.GRAY);
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(userLabel);

        card.add(Box.createVerticalStrut(40));

        // 3. Buttons (Centered list)
        // Helper to add gap
        Dimension btnGap = new Dimension(0, 15);
        
        JButton startBtn = createStyledButton("Start New Quiz");
        setBtnWidth(startBtn, 250);
        card.add(startBtn);
        card.add(Box.createRigidArea(btnGap));

        JButton leaderBtn = createStyledButton("View Leaderboard");
        setBtnWidth(leaderBtn, 250);
        card.add(leaderBtn);
        card.add(Box.createRigidArea(btnGap));

        JButton detailsBtn = createStyledButton("My Details");
        setBtnWidth(detailsBtn, 250);
        card.add(detailsBtn);
        card.add(Box.createRigidArea(btnGap));

        JButton quitBtn = createStyledButton("Quit");
        setBtnWidth(quitBtn, 250);
        quitBtn.setBackground(new Color(220, 53, 69)); // Red for quit
        quitBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                quitBtn.setBackground(new Color(200, 35, 51));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                quitBtn.setBackground(new Color(220, 53, 69));
            }
        });
        card.add(quitBtn);

        // Actions
        startBtn.addActionListener(e -> {
            currentQuestionIndex = 0;
            answers = new int[questions.length];
            for(int i=0; i<answers.length; i++) answers[i] = -1; 
            showQuizPanel();
        });

        leaderBtn.addActionListener(e -> showLeaderboardPanel());

        detailsBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, currentUser.getFullDetails(), "Competitor Details", JOptionPane.INFORMATION_MESSAGE);
        });

        quitBtn.addActionListener(e -> System.exit(0));

        mainPanel.add(card);
        switchPanel(mainPanel);
    }

    private void setBtnWidth(JButton btn, int width) {
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(width, 45));
        btn.setPreferredSize(new Dimension(width, 45));
    }

    // --- 3. QUIZ PANEL ---

    /**
     * Displays the quiz panel for the current question.
     */
    private void showQuizPanel() {
        // Main container with centered layout (GridBagLayout centers by default)
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BG_COLOR);

        // The "Card" panel that holds the content
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBackground(Color.WHITE);
        // Add a nice border/shadow effect (LineBorder for simplicity)
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                new EmptyBorder(30, 40, 30, 40)
        ));
        
        // preferred size for the card so it doesn't get too small or too huge
        // We'll let GridBag handling min/max, but setting a preferred size helps
        cardPanel.setPreferredSize(new Dimension(800, 500));
        cardPanel.setMinimumSize(new Dimension(600, 400));

        // -- Content inside the card --

        // 1. Header (Progress)
        JLabel infoLabel = new JLabel("Question " + (currentQuestionIndex + 1) + " of " + questions.length);
        infoLabel.setFont(HEADER_FONT);
        infoLabel.setForeground(PRIMARY_COLOR);
        infoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardPanel.add(infoLabel);
        cardPanel.add(Box.createVerticalStrut(20));

        // 2. Question Text
        Question q = questions[currentQuestionIndex];
        JTextArea qText = new JTextArea(q.getQuestionText());
        qText.setFont(new Font("Segoe UI", Font.BOLD, 18));
        qText.setWrapStyleWord(true);
        qText.setLineWrap(true);
        qText.setEditable(false);
        qText.setOpaque(false);
        qText.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardPanel.add(qText);
        cardPanel.add(Box.createVerticalStrut(20));

        // 3. Options
        ButtonGroup group = new ButtonGroup();
        JRadioButton[] paramButtons = new JRadioButton[4];
        String[] opts = q.getOptions();

        for (int i = 0; i < 4; i++) {
            JRadioButton rb = new JRadioButton(opts[i]);
            rb.setFont(BODY_FONT);
            rb.setBackground(Color.WHITE);
            rb.setAlignmentX(Component.LEFT_ALIGNMENT);
            
            if (answers[currentQuestionIndex] == i) {
                rb.setSelected(true);
            }

            group.add(rb);
            paramButtons[i] = rb;
            cardPanel.add(rb);
            cardPanel.add(Box.createVerticalStrut(10));
        }
        
        // Push everything up/down if needed, or just let it flow. 
        // Adding a strut at the bottom pushes buttons to the bottom of the card
        cardPanel.add(Box.createVerticalGlue());

        // 4. Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonPanel.setMaximumSize(new Dimension(1000, 40));

        JButton backBtn = createStyledButton("Back");
        backBtn.setEnabled(true); // Always enable back button

        JButton nextBtn = createStyledButton(currentQuestionIndex == questions.length - 1 ? "Submit" : "Next");

        // Add a small gap between buttons
        JPanel gap = new JPanel(); 
        gap.setOpaque(false); 
        gap.setPreferredSize(new Dimension(10, 1));
        
        buttonPanel.add(backBtn);
        buttonPanel.add(gap);
        buttonPanel.add(nextBtn);
        
        cardPanel.add(buttonPanel);

        // Add the card to the main panel
        mainPanel.add(cardPanel);

        // -- Actions --
        backBtn.addActionListener(e -> {
            saveAnswer(paramButtons);
            if (currentQuestionIndex > 0) {
                currentQuestionIndex--;
                showQuizPanel();
            } else {
                // If on first question, confirm exit to menu
                int choice = JOptionPane.showConfirmDialog(frame, 
                        "Exit Quiz? Your progress will be lost.", 
                        "Exit Quiz", 
                        JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    showMenuPanel();
                }
            }
        });

        nextBtn.addActionListener(e -> {
            boolean hasSelection = false;
            for (JRadioButton rb : paramButtons) {
                if (rb.isSelected()) hasSelection = true;
            }

            if (!hasSelection) {
                JOptionPane.showMessageDialog(frame, "Please select an answer.");
                return;
            }

            saveAnswer(paramButtons);

            if (currentQuestionIndex < questions.length - 1) {
                currentQuestionIndex++;
                showQuizPanel();
            } else {
                finishQuiz();
            }
        });

        switchPanel(mainPanel);
    }

    /**
     * Saves the selected answer for the current question.
     *
     * @param buttons The array of radio buttons representing options.
     */
    private void saveAnswer(JRadioButton[] buttons) {
        for (int i = 0; i < buttons.length; i++) {
            if (buttons[i].isSelected()) {
                answers[currentQuestionIndex] = i;
                return;
            }
        }
    }

    /**
     * Finishes the quiz, calculates scores, and returns to the menu.
     */
    private void finishQuiz() {
        calculateScores();
        JOptionPane.showMessageDialog(frame, "Quiz Completed! Submitting scores...");
        showMenuPanel();
    }

    /**
     * Calculates the scores for each level and updates the competitor's record.
     */
    private void calculateScores() {
        int[] scores = new int[5]; // Level 1..5 scores
        // Logic: 25 questions total.
        // Assuming questions are ordered by level: 5 per level? 
        // Or if 'getQuestionsByLevel' just returns 25 random/mixed? 
        // The original code assumed structure: 5 levels * 5 questions = 25 total.
        // idx 0-4 = L1, 5-9 = L2, etc.
        
        for (int levelIdx = 0; levelIdx < 5; levelIdx++) {
            int correctCount = 0;
            for (int qIdx = 0; qIdx < 5; qIdx++) {
                int absIdx = (levelIdx * 5) + qIdx;
                if (absIdx < questions.length && absIdx < answers.length) {
                   if (answers[absIdx] == questions[absIdx].getCorrectOption()) {
                       correctCount++;
                   }
                }
            }
            scores[levelIdx] = correctCount;
        }

        // Update current user
        currentUser.setScoreArray(scores);
        // Save to DB
        DatabaseHandler.saveCompetitor(currentUser);
    }

    // --- 4. LEADERBOARD PANEL ---

    /**
     * Displays the leaderboard panel.
     */
    private void showLeaderboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_COLOR);
        JLabel title = new JLabel("Leaderboard", SwingConstants.CENTER);
        title.setFont(TITLE_FONT);
        title.setBorder(new EmptyBorder(20, 0, 20, 0));
        header.add(title, BorderLayout.CENTER);
        
        // Add Back button to header or bottom
        JButton backBtn = createStyledButton("Back to Menu");
        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        backPanel.setOpaque(false);
        backPanel.add(backBtn);
        header.add(backPanel, BorderLayout.WEST);

        panel.add(header, BorderLayout.NORTH);

        // Table
        QuizCompetitor[] competitors = DatabaseHandler.getAllCompetitors();
        CompetitorList list = new CompetitorList(competitors); // Helper to get logic
        
        // Creating table model
        String[] columnNames = {"ID", "Name", "Level", "Country", "S1", "S2", "S3", "S4", "S5", "Overall"};
        Object[][] data = new Object[competitors.length][10];

        for (int i = 0; i < competitors.length; i++) {
            QuizCompetitor c = competitors[i];
            int[] s = c.getScoreArray();
            data[i][0] = c.getCompetitorID();
            data[i][1] = c.getName().getFullName();
            data[i][2] = c.getLevel();
            data[i][3] = c.getCountry();
            data[i][4] = s[0];
            data[i][5] = s[1];
            data[i][6] = s[2];
            data[i][7] = s[3];
            data[i][8] = s[4];
            data[i][9] = String.format("%.1f", c.getOverallScore());
        }

        JTable table = new JTable(data, columnNames);
        table.setFont(BODY_FONT);
        table.setRowHeight(25);
        table.getTableHeader().setFont(HEADER_FONT);
        table.getTableHeader().setBackground(new Color(230, 230, 230));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new EmptyBorder(10, 20, 10, 20));
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        // -- FREQUENCY STATS --
        int[] freq = list.getScoreFrequencies();
        JPanel statsPanel = new JPanel(new BorderLayout());
        statsPanel.setBackground(BG_COLOR);
        statsPanel.setBorder(new EmptyBorder(10, 20, 20, 20));
        
        JLabel statsTitle = new JLabel("Score Frequency Report:");
        statsTitle.setFont(HEADER_FONT);
        statsPanel.add(statsTitle, BorderLayout.NORTH);
        
        String[] freqCols = {"Score", "0", "1", "2", "3", "4", "5"};
        Object[][] freqData = new Object[1][7];
        freqData[0][0] = "Count";
        for(int i=0; i<=5; i++) freqData[0][i+1] = freq[i];
        
        JTable freqTable = new JTable(freqData, freqCols);
        freqTable.setFont(BODY_FONT);
        freqTable.setRowHeight(25);
        
        JScrollPane freqScroll = new JScrollPane(freqTable);
        freqScroll.setPreferredSize(new Dimension(800, 60)); // Small table
        
        statsPanel.add(freqScroll, BorderLayout.CENTER);
        
        // Split pane to show both tables or just place stats at bottom
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        contentPanel.add(statsPanel, BorderLayout.SOUTH);
        
        panel.add(contentPanel, BorderLayout.CENTER);

        backBtn.addActionListener(e -> showMenuPanel());

        switchPanel(panel);
    }

    // --- UTILS ---

    /**
     * Creates a styled JButton with consistent look and feel.
     *
     * @param text The button text.
     * @return The styled JButton.
     */
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(PRIMARY_COLOR);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        // On Mac, background color on buttons can be tricky.
        btn.setOpaque(true); 
        btn.setBorderPainted(false); // Flat look
        
        // Mouse hover effect (simple)
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(PRIMARY_COLOR.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(PRIMARY_COLOR);
            }
        });
        return btn;
    }

    /**
     * Main method to launch the application.
     *
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        // Set Look and Feel to system default for better integration
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        
        SwingUtilities.invokeLater(QuizApp::new);
    }
}
