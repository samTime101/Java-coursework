package coursework_final_2;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.CardLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * The main graphical user interface for the Competitor Management System.
 * This class handles user interaction, quiz execution, and displays
 * the administrator dashboard for generating reports.
 * @author Samip Regmi
 * @version 1.0
 */
public class UI extends JFrame {

    private static final long serialVersionUID = 1L;

    private CompetitorList manager;

    private JPanel Card;
    
    // Registration Screen Components
    private JTextField firstNameTextField;
    private JTextField ageTextField;
    private JTextField lastNameTextField;
    private JComboBox<String> levelSelectionComboBox;
    
    // Quiz Screen Components
    private JLabel questionLabel;
    private JRadioButton optionOne, optionTwo, optionThree, optionFour;
    private ButtonGroup optionGroup;
    
    // Result Screen Components
    private JTable resultTable;
    
    // Admin Dashboard Components
    private JTextField searchIdField;
    private JTable adminTable; 
    private DefaultTableModel adminModel; 
    private JTextArea statsArea;

    private int currentQuestionIndex = 0;
    private int[] scores = new int[5];
    private String selectedLevel;

    private String[][] questionsBeginner = {
            {"What is 2 + 2?", "1", "2", "3", "4", "4"},
            {"Capital of France?", "London", "Paris", "Rome", "Berlin", "2"},
            {"Color of the sky?", "Green", "Red", "Blue", "Yellow", "3"},
            {"Opposite of Up?", "Left", "Right", "Down", "Back", "3"},
            {"How many legs does a cat have?", "2", "3", "4", "5", "3"}
    };

    private String[][] questionsIntermediate = {
            {"Square root of 64?", "6", "7", "8", "9", "3"},
            {"Capital of Nepal?", "Pokhara", "Lalitpur", "Kathmandu", "Bhaktapur", "3"},
            {"Chemical symbol for Water?", "CO2", "H2O", "O2", "NaCl", "2"},
            {"How many continents?", "5", "6", "7", "8", "3"},
            {"Who wrote Romeo and Juliet?", "Dickens", "Austen", "Shakespeare", "Orwell", "3"}
    };

    private String[][] questionsAdvanced = {
            {"Derivative of x^2?", "x", "2x", "x^2", "2", "2"},
            {"Smallest prime number?", "1", "2", "3", "5", "2"},
            {"Capital of Australia?", "Sydney", "Melbourne", "Perth", "Canberra", "4"},
            {"Planet closest to the sun?", "Venus", "Earth", "Mercury", "Mars", "3"},
            {"Speed of light (km/s)?", "150000", "200000", "250000", "300000", "4"}
    };

    /**
     * Launch the application.
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    UI frame = new UI();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame and initialize all screens.
     */
    public UI() {
        manager = new CompetitorList();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 750, 600);
        Card = new JPanel();
        Card.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(Card);
        Card.setLayout(new CardLayout(0, 0));

        initRegistrationScreen();
        initQuizScreen();
        initResultScreen();
        initAdminScreen();
    }

    /**
     * Initializes the Registration/Home screen.
     */
    private void initRegistrationScreen() {
        JPanel beforeQuiz = new JPanel();
        beforeQuiz.setLayout(null);
        Card.add(beforeQuiz, "before");

        // TITLE
        JLabel lblTitle = new JLabel("Competitor Quiz Registration");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setBounds(200, 30, 350, 30);
        beforeQuiz.add(lblTitle);

        // SUBTITLE
        JLabel sub = new JLabel("Enter your details to begin");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        sub.setBounds(260, 65, 300, 20);
        beforeQuiz.add(sub);

        // FORM START X
        int xLabel = 230;
        int xField = 330;
        int y = 120;
        int gap = 40;

        JLabel lblFirst = new JLabel("First Name:");
        lblFirst.setBounds(xLabel, y, 100, 20);
        beforeQuiz.add(lblFirst);

        firstNameTextField = new JTextField();
        firstNameTextField.setBounds(xField, y, 160, 25);
        beforeQuiz.add(firstNameTextField);

        y += gap;
        JLabel lblLast = new JLabel("Last Name:");
        lblLast.setBounds(xLabel, y, 100, 20);
        beforeQuiz.add(lblLast);

        lastNameTextField = new JTextField();
        lastNameTextField.setBounds(xField, y, 160, 25);
        beforeQuiz.add(lastNameTextField);

        y += gap;
        JLabel lblAge = new JLabel("Age:");
        lblAge.setBounds(xLabel, y, 100, 20);
        beforeQuiz.add(lblAge);

        ageTextField = new JTextField();
        ageTextField.setBounds(xField, y, 60, 25);
        beforeQuiz.add(ageTextField);

        y += gap;
        JLabel lblLevel = new JLabel("Level:");
        lblLevel.setBounds(xLabel, y, 100, 20);
        beforeQuiz.add(lblLevel);

        levelSelectionComboBox = new JComboBox<>(new String[]{"Beginner", "Intermediate", "Advanced"});
        levelSelectionComboBox.setBounds(xField, y, 160, 25);
        beforeQuiz.add(levelSelectionComboBox);

        // BUTTONS
        JButton startQuizButton = new JButton("Start Quiz");
        startQuizButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        startQuizButton.setBounds(270, y + 60, 200, 35);
        beforeQuiz.add(startQuizButton);

        JButton adminButton = new JButton("Admin Dashboard");
        adminButton.setBounds(270, y + 105, 200, 30);
        beforeQuiz.add(adminButton);

        // ACTIONS
        startQuizButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String first = firstNameTextField.getText().trim();
                String last = lastNameTextField.getText().trim();
                String ageText = ageTextField.getText().trim();

                if (first.isEmpty() || last.isEmpty() || ageText.isEmpty()) {
                    JOptionPane.showMessageDialog(UI.this,
                            "Please fill all fields properly.");
                    return;
                }
                if (containsNumber(first) || containsNumber(last)) {
                    JOptionPane.showMessageDialog(UI.this,
                            "Names cannot contain numbers.");
                    return;
                }

                int ageVal;
                try {
                    ageVal = Integer.parseInt(ageText);
                    if (ageVal <= 0) {
                        JOptionPane.showMessageDialog(UI.this,
                                "Age must be greater than 0.");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(UI.this,
                            "Age must be a valid number.");
                    return;
                }

                selectedLevel = levelSelectionComboBox.getSelectedItem().toString();
                currentQuestionIndex = 0;
                scores = new int[5];
                loadQuestion();
                ((CardLayout) Card.getLayout()).show(Card, "quiz");
            }
        });


        adminButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                refreshAdminView();
                ((CardLayout) Card.getLayout()).show(Card, "admin");
            }
        });

    }

    /**
     * Initializes the Quiz screen logic and components.
     */
    private void initQuizScreen() {
        JPanel quiz = new JPanel();
        quiz.setLayout(null);
        Card.add(quiz, "quiz");

        // QUESTION
        questionLabel = new JLabel("Question text here");
        questionLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        questionLabel.setBounds(50, 40, 650, 30);
        quiz.add(questionLabel);

        // OPTIONS
        optionOne = new JRadioButton();
        optionTwo = new JRadioButton();
        optionThree = new JRadioButton();
        optionFour = new JRadioButton();

        Font optionFont = new Font("Segoe UI", Font.PLAIN, 15);

        optionOne.setFont(optionFont);
        optionTwo.setFont(optionFont);
        optionThree.setFont(optionFont);
        optionFour.setFont(optionFont);

        optionOne.setBounds(70, 100, 600, 30);
        optionTwo.setBounds(70, 145, 600, 30);
        optionThree.setBounds(70, 190, 600, 30);
        optionFour.setBounds(70, 235, 600, 30);

        quiz.add(optionOne);
        quiz.add(optionTwo);
        quiz.add(optionThree);
        quiz.add(optionFour);

        optionGroup = new ButtonGroup();
        optionGroup.add(optionOne);
        optionGroup.add(optionTwo);
        optionGroup.add(optionThree);
        optionGroup.add(optionFour);

        JButton nextButton = new JButton("Next Question");
        nextButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nextButton.setBounds(280, 300, 180, 35);
        quiz.add(nextButton);

        nextButton.addActionListener(e -> processAnswer());
    }


    /**
     * Initializes the Result screen shown after a quiz.
     */
    private void initResultScreen() {
        JPanel afterQuiz = new JPanel();
        Card.add(afterQuiz, "result");
        afterQuiz.setLayout(null);

        resultTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(resultTable);
        scrollPane.setBounds(10, 10, 550, 150);
        afterQuiz.add(scrollPane);

        JButton homeButton = new JButton("Return to Home");
        homeButton.setBounds(10, 180, 150, 30);
        afterQuiz.add(homeButton);

        JButton resultAdminButton = new JButton("Go to Admin Dashboard");
        resultAdminButton.setBounds(170, 180, 200, 30);
        afterQuiz.add(resultAdminButton);

        // ACTIONS
        homeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) Card.getLayout()).show(Card, "before");
            }
        });

        resultAdminButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                refreshAdminView(); 
                ((CardLayout) Card.getLayout()).show(Card, "admin");
            }
        });
    }

    /**
     * Initializes the Admin Dashboard for reports and searching.
     */
    private void initAdminScreen() {
        JPanel adminPanel = new JPanel();
        Card.add(adminPanel, "admin");
        adminPanel.setLayout(null);

        JLabel lblAdmin = new JLabel("Admin Dashboard - Competitor Report");
        lblAdmin.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblAdmin.setBounds(10, 11, 400, 20);
        adminPanel.add(lblAdmin);

        // Search Section
        JLabel lblSearch = new JLabel("Search ID:");
        lblSearch.setBounds(10, 50, 80, 14);
        adminPanel.add(lblSearch);
        
        searchIdField = new JTextField();
        searchIdField.setBounds(80, 47, 80, 20);
        adminPanel.add(searchIdField);

        JButton btnSearch = new JButton("Search & View Details");
        btnSearch.setBounds(170, 46, 180, 23);
        adminPanel.add(btnSearch);

        // 1. TABLE (List of Competitors)
        String[] columns = {"ID", "Name", "Level", "S1", "S2", "S3", "S4", "S5", "Overall"};
        adminModel = new DefaultTableModel(columns, 0);
        adminTable = new JTable(adminModel);
        
        JScrollPane tableScroll = new JScrollPane(adminTable);
        tableScroll.setBounds(10, 80, 700, 200); // Top Half
        adminPanel.add(tableScroll);
        
        // 2. STATS AREA (Top Performer & Frequency)
        JLabel lblStats = new JLabel("Statistical Summary:");
        lblStats.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblStats.setBounds(10, 290, 200, 20);
        adminPanel.add(lblStats);

        statsArea = new JTextArea();
        statsArea.setEditable(false);
        statsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane statsScroll = new JScrollPane(statsArea);
        statsScroll.setBounds(10, 310, 700, 150);
        adminPanel.add(statsScroll);

        JButton btnBackHome = new JButton("Back to Main Menu");
        btnBackHome.setBounds(10, 480, 150, 30);
        adminPanel.add(btnBackHome);

        // ACTIONS
        btnBackHome.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ((CardLayout) Card.getLayout()).show(Card, "before");
            }
        });

        // SEARCH BUTTON Logic
        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(searchIdField.getText());
                    SAMCompetitor c = manager.findById(id);
                    if (c != null) {
                        String message = "=== SHORT DETAILS ===\n" + 
                                         c.getShortDetails() + 
                                         "\n\n=== FULL DETAILS ===\n" + 
                                         c.getFullDetails();
                        
                        JTextArea textArea = new JTextArea(message);
                        textArea.setEditable(false);
                        JScrollPane scroll = new JScrollPane(textArea);
                        scroll.setPreferredSize(new java.awt.Dimension(400, 200));
                        
                        JOptionPane.showMessageDialog(UI.this, scroll, "Competitor Details", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(UI.this, "Competitor ID " + id + " not found.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(UI.this, "Please enter a valid numeric ID.");
                }
            }
        });
    }

    /**
     * Refreshes the Admin Dashboard.
     * Updates the Table with all competitors and recalculates statistical reports.
     */
    private void refreshAdminView() {
        adminModel.setRowCount(0);
        for (SAMCompetitor c : manager.getAllCompetitors()) {
            int[] s = c.getScoreArray();
            Object[] row = {
                c.getCompetitorID(),
                c.getName().getFullName(),
                c.getLevel(),
                s[0], s[1], s[2], s[3], s[4],
                String.format("%.1f", c.getOverallScore())
            };
            adminModel.addRow(row);
        }
        
        statsArea.setText(manager.generateReport());
    }
    /**
     * Loads the current question onto the quiz screen.
     * Displays question text and options based on selected level.
     * If all questions are completed, it calls finishQuizAndSave().
     */
    private void loadQuestion() {
        String[][] qs = getQuestionSet();
        if (currentQuestionIndex < qs.length) {
            String[] q = qs[currentQuestionIndex];
            questionLabel.setText("Q" + (currentQuestionIndex + 1) + ": " + q[0]);
            optionOne.setText(q[1]); optionTwo.setText(q[2]);
            optionThree.setText(q[3]); optionFour.setText(q[4]);
            optionGroup.clearSelection();
        } else {
            finishQuizAndSave();
        }
    }
    /**
     * Checks whether a given string contains any numeric digit.
     * Used to validate that names do not contain numbers.
     * 
     * @param text the string to check
     * @return true if a number exists, otherwise false
     */
    private boolean containsNumber(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (Character.isDigit(text.charAt(i))) {
                return true;
            }
        }
        return false;
    }
    /**
     * Processes the selected answer for the current question.
     * Validates that an option is selected, compares with the correct answer,
     * assigns score, and loads the next question.
     */
    private void processAnswer() {
	    	if (!optionOne.isSelected() && !optionTwo.isSelected() &&
	    		    !optionThree.isSelected() && !optionFour.isSelected()) {
	    		    JOptionPane.showMessageDialog(this,"Please select an answer.");
	    		    return;
	    		}
        String[][] qs = getQuestionSet();
        if (currentQuestionIndex >= qs.length) return;
        
        int correct = Integer.parseInt(qs[currentQuestionIndex][5]);
        int selected = -1;
        if (optionOne.isSelected()) selected = 1;
        else if (optionTwo.isSelected()) selected = 2;
        else if (optionThree.isSelected()) selected = 3;
        else if (optionFour.isSelected()) selected = 4;

        scores[currentQuestionIndex] = (selected == correct) ? 5 : 0;
        currentQuestionIndex++;
        loadQuestion();
    }
    /**
     * Returns the question set based on the selected difficulty level.
     * 
     * @return a 2D array of questions for Beginner, Intermediate, or Advanced
     */
    private String[][] getQuestionSet() {
        switch (selectedLevel) {
            case "Intermediate": return questionsIntermediate;
            case "Advanced": return questionsAdvanced;
            default: return questionsBeginner;
        }
    }

    /**
     * Saves the final quiz score to the database and displays the result table.
     */
    private void finishQuizAndSave() {
        int total = 0;
        int ageVal;
        for (int s : scores) total += s;

        Name nameObj = new Name(firstNameTextField.getText(), lastNameTextField.getText());
        //int ageVal = Integer.parseInt(ageTextField.getText());
        try {
            ageVal = Integer.parseInt(ageTextField.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,"Enter valid age");
            return;
        }
        int newId = 200 + manager.getAllCompetitors().size(); 
        
		SAMCompetitor newComp = new SAMCompetitor(newId, nameObj, selectedLevel, ageVal, scores);
        manager.addCompetitor(newComp);

        String[][] data = {
                {"ID", String.valueOf(newId)},
                {"Name", nameObj.getFullName()},
                {"Level", selectedLevel},
                {"Status", "Saved Successfully!"},
                {"Total Score", total + " / 25"}
        };

        resultTable.setModel(new DefaultTableModel(data, new String[]{"Field", "Value"}));
        ((CardLayout) Card.getLayout()).show(Card, "result");
    }
}