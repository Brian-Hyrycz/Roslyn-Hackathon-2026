
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class FoodTrack {

    private static final int DAILY_CALORIE_TARGET = 2000;

    private static final Color BG_CREAM = new Color(250, 247, 242);
    private static final Color CARD_WHITE = Color.WHITE;
    private static final Color BORDER_SOFT = new Color(228, 222, 212);
    private static final Color TEXT_DARK = new Color(52, 48, 44);
    private static final Color TEXT_MUTED = new Color(118, 110, 102);
    private static final Color ACCENT_SAGE = new Color(76, 138, 104);
    private static final Color ACCENT_CORAL = new Color(214, 104, 83);
    private static final Color ACCENT_AMBER = new Color(196, 132, 34);
    private static final Color BTN_NEUTRAL = new Color(240, 236, 229);
    private static final Color CORRECT_BG = new Color(212, 239, 221);
    private static final Color WRONG_BG = new Color(248, 215, 215);

    private static final Map<String, Integer> FOOD_LIBRARY = Map.ofEntries(
        Map.entry("apple", 95),
        Map.entry("banana", 105),
        Map.entry("orange", 62),
        Map.entry("strawberries", 50),
        Map.entry("avocado toast", 290),
        Map.entry("chicken breast", 165),
        Map.entry("rice", 205),
        Map.entry("brown rice", 215),
        Map.entry("pasta", 220),
        Map.entry("egg", 78),
        Map.entry("scrambled eggs", 180),
        Map.entry("oatmeal", 150),
        Map.entry("salad", 120),
        Map.entry("caesar salad", 340),
        Map.entry("salmon", 350),
        Map.entry("tuna sandwich", 360),
        Map.entry("pizza", 285),
        Map.entry("burger", 540),
        Map.entry("tacos", 320),
        Map.entry("burrito bowl", 580),
        Map.entry("sushi roll", 255),
        Map.entry("ramen", 430),
        Map.entry("yogurt", 110),
        Map.entry("greek yogurt", 130),
        Map.entry("bread", 80),
        Map.entry("bagel", 270),
        Map.entry("peanut butter", 190),
        Map.entry("almonds", 165),
        Map.entry("chocolate chip cookie", 180),
        Map.entry("ice cream", 210),
        Map.entry("mango sticky rice", 450),
        Map.entry("gumballs", 20),
        Map.entry("twix", 80),
        Map.entry("lolipop", 20),
        Map.entry("laffy taffy", 60),
        Map.entry("hi-chew", 50)
    );

    private static final List<SweetQuestion> SWEET_QUIZ = List.of(
        new SweetQuestion("Mochi", "Japan", "images/mochi.jpg",
            new Color(245, 214, 220),
            List.of("Japan", "South Korea", "Thailand", "China")),

        new SweetQuestion("Tiramisu", "Italy", "images/tiramisu.jpg",
            new Color(224, 204, 186),
            List.of("France", "Italy", "Spain", "Greece")),

        new SweetQuestion("Baklava", "Turkey", "images/baklava.jpg",
            new Color(242, 223, 182),
            List.of("Turkey", "Morocco", "India", "Italy")),

        new SweetQuestion("Churros", "Spain", "images/churros.jpg",
            new Color(238, 212, 178),
            List.of("Mexico", "Spain", "Brazil", "Portugal")),

        new SweetQuestion("Macaron", "France", "images/macaron.jpg",
            new Color(222, 214, 240),
            List.of("Belgium", "Switzerland", "France", "Austria")),

        new SweetQuestion("Gulab Jamun", "India",
            "images/gulab_jamun.jpg", new Color(245, 208, 175),
            List.of("India", "Egypt", "Iran", "Thailand")),

        new SweetQuestion("Brigadeiro", "Brazil",
            "images/brigadeiro.jpg", new Color(210, 192, 182),
            List.of("Argentina", "Colombia", "Brazil", "Peru")),

        new SweetQuestion("Pavlova", "Australia / New Zealand",
            "images/pavlova.jpg", new Color(242, 234, 228),
            List.of("Australia / New Zealand", "United Kingdom",
                "Canada", "Germany")),

        new SweetQuestion("Stroopwafel", "Netherlands",
            "images/stroopwafel.jpg", new Color(236, 210, 170),
            List.of("Germany", "Belgium", "Netherlands", "Denmark")),

        new SweetQuestion("Alfajor", "Argentina", "images/alfajor.jpg",
            new Color(234, 220, 198),
            List.of("Chile", "Argentina", "Spain", "Uruguay")),

        new SweetQuestion("Pasteis de Nata", "Portugal",
            "images/pasteis_de_nata.jpg", new Color(248, 228, 184),
            List.of("Portugal", "Spain", "France", "Italy")),

        new SweetQuestion("Mango Sticky Rice", "Thailand",
            "images/mango_sticky_rice.jpg", new Color(250, 232, 178),
            List.of("Thailand", "Vietnam", "Philippines", "Japan"))
    );

    private String foodName;
    private int calories;
    private int servings = 1;
    private String pName;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FoodTrack::createAndShowGui);
    }

    private static void createAndShowGui() {

        JFrame frame = new JFrame(
            "FoodTrack — Food Tracker & Sweets Quiz");

        frame.setSize(860, 620);
        frame.setMinimumSize(new Dimension(780, 560));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(BG_CREAM);

        CardLayout cardLayout = new CardLayout();
        JPanel mainContainer = new JPanel(cardLayout);

        mainContainer.setBackground(BG_CREAM);

        JPanel trackerSlide = buildTrackerPanel(
            frame, () -> cardLayout.show(mainContainer, "QUIZ"));

        JPanel quizSlide = buildSweetsQuizPanel(
            () -> cardLayout.show(mainContainer, "TRACKER"));

        mainContainer.add(trackerSlide, "TRACKER");
        mainContainer.add(quizSlide, "QUIZ");

        frame.add(mainContainer);
        frame.setVisible(true);
    }

    private static JPanel buildTrackerPanel(
        JFrame frame, Runnable goToQuiz) {

        JPanel root = new JPanel(new BorderLayout(16, 16));
        root.setBackground(BG_CREAM);
        root.setBorder(BorderFactory.createEmptyBorder(
            18, 20, 20, 20));

        List<FoodTrack> entries = new ArrayList<>();
        DefaultListModel<FoodTrack> listModel =
            new DefaultListModel<>();

        // Header

        JPanel header = new JPanel(new BorderLayout(10, 10));
        header.setOpaque(false);

        JPanel titleStack = new JPanel(new GridLayout(2, 1, 0, 2));
        titleStack.setOpaque(false);

        JLabel appTitle = new JLabel("Daily Food Tracker");
        appTitle.setFont(new Font("SansSerif", Font.BOLD, 24));
        appTitle.setForeground(TEXT_DARK);

        JLabel subtitle = new JLabel(
            "Enter a food and the number of servings.");

        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(TEXT_MUTED);

        titleStack.add(appTitle);
        titleStack.add(subtitle);

        JButton nextSlideButton = createStyledButton(
            "Sweets Quiz →", ACCENT_CORAL, Color.WHITE);

        JPanel navWrap = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 0, 6));

        navWrap.setOpaque(false);
        navWrap.add(nextSlideButton);

        header.add(titleStack, BorderLayout.WEST);
        header.add(navWrap, BorderLayout.EAST);

        // Input card

        RoundedPanel inputCard = new RoundedPanel(
            CARD_WHITE, BORDER_SOFT, 16);

        inputCard.setLayout(new BorderLayout(10, 0));
        inputCard.setBorder(BorderFactory.createEmptyBorder(
            10, 14, 10, 14));

        JPanel inputFields = new JPanel(new BorderLayout(8, 0));
        inputFields.setOpaque(false);

        JTextField inputBox = new JTextField();
        inputBox.setFont(new Font("SansSerif", Font.PLAIN, 14));
        inputBox.setForeground(TEXT_DARK);

        inputBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_SOFT, 1, true),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        JTextField servingsBox = new JTextField("1", 4);
        servingsBox.setFont(new Font("SansSerif", Font.PLAIN, 14));
        servingsBox.setHorizontalAlignment(JTextField.CENTER);

        servingsBox.setPreferredSize(new Dimension(55, 38));

        JPanel servingPanel = new JPanel(new BorderLayout(4, 0));
        servingPanel.setOpaque(false);

        JLabel servingLabel = new JLabel("Servings:");
        servingLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        servingLabel.setForeground(TEXT_MUTED);

        servingPanel.add(servingLabel, BorderLayout.NORTH);
        servingPanel.add(servingsBox, BorderLayout.CENTER);

        inputFields.add(inputBox, BorderLayout.CENTER);
        inputFields.add(servingPanel, BorderLayout.EAST);

        JPanel btnGroup = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 8, 0));

        btnGroup.setOpaque(false);

        JButton submitButton = createStyledButton(
            "Add Food", ACCENT_SAGE, Color.WHITE);

        JButton clearButton = createStyledButton(
            "Clear", BTN_NEUTRAL, TEXT_DARK);

        btnGroup.add(submitButton);
        btnGroup.add(clearButton);

        inputCard.add(inputFields, BorderLayout.CENTER);
        inputCard.add(btnGroup, BorderLayout.EAST);

        JPanel topStack = new JPanel(new BorderLayout(0, 12));
        topStack.setOpaque(false);

        topStack.add(header, BorderLayout.NORTH);
        topStack.add(inputCard, BorderLayout.SOUTH);

        // Food library

        RoundedPanel libraryCard = new RoundedPanel(
            CARD_WHITE, BORDER_SOFT, 16);

        libraryCard.setLayout(new BorderLayout(0, 8));
        libraryCard.setBorder(BorderFactory.createEmptyBorder(
            14, 14, 14, 14));

        JLabel libHeader = new JLabel(
            "Quick Calorie Library (per serving)");

        libHeader.setFont(new Font("SansSerif", Font.BOLD, 14));
        libHeader.setForeground(TEXT_DARK);

        DefaultListModel<String> libraryModel =
            new DefaultListModel<>();

        FOOD_LIBRARY.entrySet().stream()
            .sorted(Map.Entry.comparingByKey())
            .forEach(e -> libraryModel.addElement(
                titleCase(e.getKey()) + " — " +
                e.getValue() + " kcal"));

        JList<String> libraryList = new JList<>(libraryModel);

        libraryList.setFont(new Font("SansSerif", Font.PLAIN, 13));
        libraryList.setForeground(TEXT_DARK);
        libraryList.setBackground(CARD_WHITE);
        libraryList.setFixedCellHeight(26);

        libraryList.setSelectionBackground(
            new Color(235, 244, 238));

        libraryList.setSelectionForeground(TEXT_DARK);

        libraryList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()
                && libraryList.getSelectedValue() != null) {

                String line = libraryList.getSelectedValue();
                inputBox.setText(line.split(" — ")[0]);
            }
        });

        JScrollPane libScroll = new JScrollPane(libraryList);
        libScroll.setBorder(BorderFactory.createEmptyBorder());

        libraryCard.add(libHeader, BorderLayout.NORTH);
        libraryCard.add(libScroll, BorderLayout.CENTER);

        // Logged foods card

        RoundedPanel sideCard = new RoundedPanel(
            CARD_WHITE, BORDER_SOFT, 16);

        sideCard.setPreferredSize(new Dimension(310, 0));
        sideCard.setLayout(new BorderLayout(0, 10));

        sideCard.setBorder(BorderFactory.createEmptyBorder(
            14, 14, 14, 14));

        JLabel loggedHeader = new JLabel("Logged Today");
        loggedHeader.setFont(new Font("SansSerif", Font.BOLD, 14));
        loggedHeader.setForeground(TEXT_DARK);

        JList<FoodTrack> loggedList = new JList<>(listModel);

        loggedList.setFont(new Font("SansSerif", Font.PLAIN, 13));
        loggedList.setForeground(TEXT_DARK);
        loggedList.setBackground(CARD_WHITE);
        loggedList.setFixedCellHeight(30);

        JScrollPane logScroll = new JScrollPane(loggedList);
        logScroll.setBorder(BorderFactory.createEmptyBorder());

        RoundedPanel summaryBox = new RoundedPanel(
            BG_CREAM, BORDER_SOFT, 12);

        summaryBox.setLayout(new GridLayout(2, 1, 0, 4));

        summaryBox.setBorder(BorderFactory.createEmptyBorder(
            10, 12, 10, 12));

        JLabel totalLabel = new JLabel(
            "Total: 0 kcal");

        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        totalLabel.setForeground(TEXT_DARK);

        JLabel statusLabel = new JLabel(
            "No foods logged yet");

        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(TEXT_MUTED);

        summaryBox.add(totalLabel);
        summaryBox.add(statusLabel);

        sideCard.add(loggedHeader, BorderLayout.NORTH);
        sideCard.add(logScroll, BorderLayout.CENTER);
        sideCard.add(summaryBox, BorderLayout.SOUTH);

        // Refresh total

        Runnable refreshSummary = () -> {

            int total = entries.stream()
                .mapToInt(FoodTrack::getCalories)
                .sum();

            totalLabel.setText("Total: " + total + " kcal");

            if (entries.isEmpty()) {
                statusLabel.setText("No foods logged yet");
                statusLabel.setForeground(TEXT_MUTED);
            } else {
                statusLabel.setText(
                    "Foods logged: " + entries.size());

                statusLabel.setForeground(ACCENT_SAGE);
            }
        };

        // Add food with servings

        Runnable handleAdd = () -> {

            String raw = inputBox.getText().trim();

            if (raw.isEmpty()) {
                return;
            }

            int servings;

            try {
                servings = Integer.parseInt(
                    servingsBox.getText().trim());

                if (servings <= 0) {
                    JOptionPane.showMessageDialog(
                        frame,
                        "Please enter at least 1 serving."
                    );
                    return;
                }

                if (servings > 1000) {
                    JOptionPane.showMessageDialog(
                        frame,
                        "Please enter 1000 servings or fewer."
                    );
                    return;
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    frame,
                    "Please enter a valid whole number of servings."
                );

                return;
            }

            FoodTrack entry = resolveFoodEntry(frame, raw);

            if (entry != null) {

                long totalCalories =
                    (long) entry.getCalories() * servings;

                if (totalCalories > Integer.MAX_VALUE) {
                    JOptionPane.showMessageDialog(
                        frame,
                        "The calorie total is too large."
                    );
                    return;
                }

                entry.setCalories((int) totalCalories);
                entry.setServings(servings);

                entries.add(entry);
                listModel.addElement(entry);

                refreshSummary.run();

                inputBox.setText("");
                servingsBox.setText("1");

                inputBox.requestFocusInWindow();
            }
        };

        submitButton.addActionListener(e -> handleAdd.run());

        inputBox.addActionListener(e -> handleAdd.run());

        servingsBox.addActionListener(e -> handleAdd.run());

        clearButton.addActionListener(e -> {

            entries.clear();
            listModel.clear();

            refreshSummary.run();
        });

        nextSlideButton.addActionListener(
            e -> goToQuiz.run());

        root.add(topStack, BorderLayout.NORTH);
        root.add(libraryCard, BorderLayout.CENTER);
        root.add(sideCard, BorderLayout.EAST);

        return root;
    }

    // Sweets quiz

    private static JPanel buildSweetsQuizPanel(Runnable goBack) {

        JPanel root = new JPanel(new BorderLayout(16, 14));

        root.setBackground(BG_CREAM);
        root.setBorder(BorderFactory.createEmptyBorder(
            18, 24, 20, 24));

        JPanel topBar = new JPanel(new BorderLayout(10, 0));
        topBar.setOpaque(false);

        JButton backButton = createStyledButton(
            "← Tracker", BTN_NEUTRAL, TEXT_DARK);

        backButton.addActionListener(e -> goBack.run());

        JLabel titleLabel = new JLabel(
            "Sweets Around the World", SwingConstants.CENTER);

        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setForeground(TEXT_DARK);

        JLabel scoreLabel = new JLabel(
            "Score: 0 / " + SWEET_QUIZ.size(),
            SwingConstants.RIGHT);

        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        scoreLabel.setForeground(ACCENT_SAGE);

        topBar.add(backButton, BorderLayout.WEST);
        topBar.add(titleLabel, BorderLayout.CENTER);
        topBar.add(scoreLabel, BorderLayout.EAST);

        RoundedPanel quizCard = new RoundedPanel(
            CARD_WHITE, BORDER_SOFT, 18);

        quizCard.setLayout(new BorderLayout(12, 14));

        quizCard.setBorder(BorderFactory.createEmptyBorder(
            20, 32, 20, 32));

        JLabel promptLabel = new JLabel(
            "", SwingConstants.CENTER);

        promptLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        promptLabel.setForeground(TEXT_MUTED);

        JLabel imageSlot = new JLabel(
            "", SwingConstants.CENTER);

        imageSlot.setPreferredSize(new Dimension(260, 150));
        imageSlot.setOpaque(true);

        imageSlot.setFont(new Font("SansSerif", Font.BOLD, 22));
        imageSlot.setForeground(TEXT_DARK);

        imageSlot.setBorder(BorderFactory.createLineBorder(
            BORDER_SOFT, 1, true));

        JPanel imageWrap = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 0, 4));

        imageWrap.setOpaque(false);
        imageWrap.add(imageSlot);

        JLabel sweetLabel = new JLabel(
            "", SwingConstants.CENTER);

        sweetLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        sweetLabel.setForeground(TEXT_DARK);

        JPanel topContent = new JPanel(
            new BorderLayout(0, 8));

        topContent.setOpaque(false);

        topContent.add(promptLabel, BorderLayout.NORTH);
        topContent.add(imageWrap, BorderLayout.CENTER);
        topContent.add(sweetLabel, BorderLayout.SOUTH);

        JPanel choicesPanel = new JPanel(
            new GridLayout(2, 2, 12, 12));

        choicesPanel.setOpaque(false);

        JButton[] choiceButtons = new JButton[4];

        for (int i = 0; i < 4; i++) {

            JButton btn = createStyledButton(
                "", BTN_NEUTRAL, TEXT_DARK);

            btn.setFont(new Font("SansSerif", Font.BOLD, 15));
            btn.setPreferredSize(new Dimension(0, 50));

            choiceButtons[i] = btn;
            choicesPanel.add(btn);
        }

        quizCard.add(topContent, BorderLayout.NORTH);
        quizCard.add(choicesPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(
            new BorderLayout(10, 8));

        bottomPanel.setOpaque(false);

        JLabel feedbackLabel = new JLabel(
            "Guess where this sweet is from!",
            SwingConstants.CENTER);

        feedbackLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        feedbackLabel.setForeground(TEXT_MUTED);

        JButton nextButton = createStyledButton(
            "Next Sweet →", ACCENT_SAGE, Color.WHITE);

        nextButton.setEnabled(false);

        JPanel nextWrap = new JPanel(
            new FlowLayout(FlowLayout.CENTER));

        nextWrap.setOpaque(false);
        nextWrap.add(nextButton);

        bottomPanel.add(feedbackLabel, BorderLayout.NORTH);
        bottomPanel.add(nextWrap, BorderLayout.SOUTH);

        final int[] state = {0, 0};

        Runnable loadQuestion = () -> {

            int idx = state[0];

            if (idx >= SWEET_QUIZ.size()) {

                promptLabel.setText("All done!");

                imageSlot.setIcon(null);
                imageSlot.setBackground(
                    new Color(235, 244, 238));

                imageSlot.setText(
                    "★ " + state[1] + " / " +
                    SWEET_QUIZ.size() + " ★");

                sweetLabel.setText("Great job!");

                feedbackLabel.setText(
                    "Quiz complete! Press Restart to play again.");

                feedbackLabel.setForeground(ACCENT_SAGE);

                for (JButton btn : choiceButtons) {
                    btn.setEnabled(false);
                    btn.setText("");
                    btn.setBackground(BTN_NEUTRAL);
                }

                nextButton.setText("Restart Quiz");
                nextButton.setEnabled(true);

                return;
            }

            SweetQuestion q = SWEET_QUIZ.get(idx);

            promptLabel.setText(
                "Question " + (idx + 1) + " of " +
                SWEET_QUIZ.size() +
                " • Which country is this sweet from?");

            sweetLabel.setText(q.sweetName);

            applySweetImage(imageSlot, q);

            feedbackLabel.setText("Pick one answer below");
            feedbackLabel.setForeground(TEXT_MUTED);

            scoreLabel.setText(
                "Score: " + state[1] +
                " / " + SWEET_QUIZ.size());

            List<String> shuffled =
                new ArrayList<>(q.options);

            Collections.shuffle(shuffled);

            for (int i = 0; i < 4; i++) {

                choiceButtons[i].setText(shuffled.get(i));
                choiceButtons[i].setEnabled(true);

                choiceButtons[i].setBackground(BTN_NEUTRAL);
                choiceButtons[i].setForeground(TEXT_DARK);
            }

            nextButton.setText(
                idx == SWEET_QUIZ.size() - 1
                    ? "See Final Score"
                    : "Next Sweet →");

            nextButton.setEnabled(false);
        };

        for (JButton btn : choiceButtons) {

            btn.addActionListener(e -> {

                SweetQuestion q =
                    SWEET_QUIZ.get(state[0]);

                String picked = btn.getText();

                if (picked.equals(q.correctCountry)) {

                    state[1]++;

                    feedbackLabel.setText(
                        "Correct! " + q.sweetName +
                        " is from " + q.correctCountry + ".");

                    feedbackLabel.setForeground(ACCENT_SAGE);
                    btn.setBackground(CORRECT_BG);

                } else {

                    feedbackLabel.setText(
                        "Not quite — " + q.sweetName +
                        " is from " + q.correctCountry + ".");

                    feedbackLabel.setForeground(ACCENT_CORAL);
                    btn.setBackground(WRONG_BG);

                    Arrays.stream(choiceButtons)
                        .filter(b -> b.getText().equals(
                            q.correctCountry))
                        .findFirst()
                        .ifPresent(b -> b.setBackground(
                            CORRECT_BG));
                }

                for (JButton b : choiceButtons) {
                    b.setEnabled(false);
                }

                scoreLabel.setText(
                    "Score: " + state[1] +
                    " / " + SWEET_QUIZ.size());

                nextButton.setEnabled(true);
            });
        }

        nextButton.addActionListener(e -> {

            if (state[0] >= SWEET_QUIZ.size()) {
                state[0] = 0;
                state[1] = 0;
            } else {
                state[0]++;
            }

            loadQuestion.run();
        });

        loadQuestion.run();

        root.add(topBar, BorderLayout.NORTH);
        root.add(quizCard, BorderLayout.CENTER);
        root.add(bottomPanel, BorderLayout.SOUTH);

        return root;
    }

    // Load dessert image

    private static void applySweetImage(
        JLabel target, SweetQuestion q) {

        File file = new File(q.imagePath);

        if (file.exists()) {

            try {

                Image img = ImageIO.read(file);

                if (img != null) {

                    Image scaled = img.getScaledInstance(
                        260, 150, Image.SCALE_SMOOTH);

                    target.setIcon(new ImageIcon(scaled));
                    target.setText("");
                    target.setBackground(CARD_WHITE);

                    return;
                }

            } catch (Exception ignored) {
                // Use fallback card.
            }
        }

        target.setIcon(null);
        target.setBackground(q.cardTint);
        target.setText(q.sweetName);
    }

    // Button styling

    private static JButton createStyledButton(
        String text, Color bg, Color fg) {

        JButton btn = new JButton(text);

        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(fg);

        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);

        btn.setCursor(Cursor.getPredefinedCursor(
            Cursor.HAND_CURSOR));

        btn.setBorder(BorderFactory.createEmptyBorder(
            9, 16, 9, 16));

        return btn;
    }

    // Rounded panel

    private static class RoundedPanel extends JPanel {

        private final Color fillColor;
        private final Color borderColor;
        private final int arc;

        RoundedPanel(
            Color fillColor, Color borderColor, int arc) {

            this.fillColor = fillColor;
            this.borderColor = borderColor;
            this.arc = arc;

            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

            RoundRectangle2D rect =
                new RoundRectangle2D.Float(
                    0, 0, getWidth() - 1,
                    getHeight() - 1, arc, arc);

            g2.setColor(fillColor);
            g2.fill(rect);

            g2.setColor(borderColor);
            g2.draw(rect);

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // Quiz question class

    private static class SweetQuestion {

        final String sweetName;
        final String correctCountry;
        final String imagePath;
        final Color cardTint;
        final List<String> options;

        SweetQuestion(
            String sweetName,
            String correctCountry,
            String imagePath,
            Color cardTint,
            List<String> options) {

            this.sweetName = sweetName;
            this.correctCountry = correctCountry;
            this.imagePath = imagePath;
            this.cardTint = cardTint;
            this.options = options;
        }
    }

    // Resolve food and calories

    private static FoodTrack resolveFoodEntry(
        JFrame parent, String raw) {

        if (raw.contains(",")) {

            String[] parts = raw.split(",", 2);
            String name = parts[0].trim();

            try {

                int kcal = Integer.parseInt(
                    parts[1].trim());

                if (!name.isEmpty() && kcal >= 0) {
                    return new FoodTrack(
                        titleCase(name), kcal);
                }

            } catch (NumberFormatException ignored) {
                // Continue to custom food dialog.
            }
        }

        String key = raw.toLowerCase();

        if (FOOD_LIBRARY.containsKey(key)) {

            return new FoodTrack(
                titleCase(key),
                FOOD_LIBRARY.get(key));
        }

        String input = JOptionPane.showInputDialog(
            parent,
            "'" + raw +
            "' isn't in the library. Enter calories per serving:",
            "Custom Calories",
            JOptionPane.PLAIN_MESSAGE
        );

        if (input == null) {
            return null;
        }

        try {

            int kcal = Integer.parseInt(input.trim());

            if (kcal < 0) {

                JOptionPane.showMessageDialog(
                    parent,
                    "Calories must be 0 or greater.");

                return null;
            }

            return new FoodTrack(titleCase(raw), kcal);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                parent,
                "Please enter a valid whole number.");

            return null;
        }
    }

    // Convert to title case

    private static String titleCase(String text) {

        if (text == null || text.isBlank()) {
            return "";
        }

        String[] words = text.trim().split("\\s+");

        StringBuilder sb = new StringBuilder();

        for (String w : words) {

            if (!sb.isEmpty()) {
                sb.append(' ');
            }

            sb.append(Character.toUpperCase(w.charAt(0)));

            if (w.length() > 1) {
                sb.append(w.substring(1).toLowerCase());
            }
        }

        return sb.toString();
    }

    // FoodTrack object methods

    @Override
    public String toString() {

        return foodName + " (" + servings +
            (servings == 1 ? " serving, " : " servings, ") +
            calories + " kcal)";
    }

    public FoodTrack(String foodName, int calories) {
        this.foodName = foodName;
        this.calories = calories;
    }

    public String getFoodName() {
        return foodName;
    }

    public int getCalories() {
        return calories;
    }

    public int getServings() {
        return servings;
    }

    public void setServings(int servings) {
        this.servings = servings;
    }

    public String getPName() {
        return pName;
    }

    public void setPName(String pName) {
        this.pName = pName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }
}

