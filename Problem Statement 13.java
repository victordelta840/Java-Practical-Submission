import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

// Model class to hold individual student details and calculations
class Student {
    String rollNo;
    String name;
    int math, science, english, computer, history;
    int total;
    double percentage;
    double cgpa;
    String grade;
    int rank;

    public Student(String rollNo, String name, int math, int science, int english, int computer, int history) {
        this.rollNo = rollNo;
        this.name = name;
        this.math = math;
        this.science = science;
        this.english = english;
        this.computer = computer;
        this.history = history;
        calculateResult();
    }

    public void calculateResult() {
        total = math + science + english + computer + history;
        percentage = total / 5.0;
        cgpa = percentage / 10.0; // Standard 10-point CGPA scale

        // Passing requirement: at least 35 marks in every subject
        if (math < 35 || science < 35 || english < 35 || computer < 35 || history < 35) {
            grade = "F (Fail)";
        } else if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 40) {
            grade = "D";
        } else {
            grade = "F (Fail)";
        }
    }
}

public class StudentResultGUI extends JFrame implements ActionListener {

    // File names for saving report cards and raw student records
    private static final String REPORT_FILE = "ReportCards.txt";
    private static final String DATA_FILE = "students_data.txt";

    // Input text fields
    private JTextField txtRoll, txtName;
    private JTextField txtMath, txtScience, txtEnglish, txtComputer, txtHistory;

    // Buttons
    private JButton btnAdd, btnSaveReport, btnViewReport, btnClear;

    // Table to display classmates and rankings
    private DefaultTableModel tableModel;
    private JTable resultTable;
    private JLabel lblStatus;

    // List to store all classmates in memory
    private ArrayList<Student> students = new ArrayList<Student>();

    public StudentResultGUI() {
        setTitle("Student Result Processing System");
        setSize(800, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. Input Form Panel
        JPanel inputPanel = new JPanel(new GridLayout(7, 2, 8, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details & Marks (0 - 100)"));

        txtRoll = new JTextField();
        txtName = new JTextField();
        txtMath = new JTextField();
        txtScience = new JTextField();
        txtEnglish = new JTextField();
        txtComputer = new JTextField();
        txtHistory = new JTextField();

        inputPanel.add(new JLabel("Roll Number:"));
        inputPanel.add(txtRoll);
        inputPanel.add(new JLabel("Student Name:"));
        inputPanel.add(txtName);
        inputPanel.add(new JLabel("Mathematics:"));
        inputPanel.add(txtMath);
        inputPanel.add(new JLabel("Science:"));
        inputPanel.add(txtScience);
        inputPanel.add(new JLabel("English:"));
        inputPanel.add(txtEnglish);
        inputPanel.add(new JLabel("Computer Science:"));
        inputPanel.add(txtComputer);
        inputPanel.add(new JLabel("History:"));
        inputPanel.add(txtHistory);

        // 2. Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        btnAdd = new JButton("Add & Calculate");
        btnSaveReport = new JButton("Save Report Cards");
        btnViewReport = new JButton("View Saved Report File");
        btnClear = new JButton("Clear Fields");

        btnAdd.addActionListener(this);
        btnSaveReport.addActionListener(this);
        btnViewReport.addActionListener(this);
        btnClear.addActionListener(this);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnSaveReport);
        buttonPanel.add(btnViewReport);
        buttonPanel.add(btnClear);

        // Combine Input and Button panels at the top
        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        topContainer.add(inputPanel, BorderLayout.CENTER);
        topContainer.add(buttonPanel, BorderLayout.SOUTH);

        // 3. Result Table Panel
        String[] columns = {"Rank", "Roll No", "Name", "Total (/500)", "Percentage", "CGPA", "Grade"};
        tableModel = new DefaultTableModel(columns, 0);
        resultTable = new JTable(tableModel);
        resultTable.setDefaultEditor(Object.class, null); // Make table read-only

        JScrollPane tableScroll = new JScrollPane(resultTable);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Class Leaderboard & Results"));

        JPanel centerContainer = new JPanel(new BorderLayout());
        centerContainer.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        centerContainer.add(tableScroll, BorderLayout.CENTER);

        // 4. Status Bar
        lblStatus = new JLabel(" Ready. Enter marks to add a student.");
        lblStatus.setBorder(BorderFactory.createEmptyBorder(4, 10, 8, 10));

        // Add all sections to the main frame
        add(topContainer, BorderLayout.NORTH);
        add(centerContainer, BorderLayout.CENTER);
        add(lblStatus, BorderLayout.SOUTH);

        // Load previously saved student records if the data file exists
        loadExistingRecords();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAdd) {
            addStudent();
        } else if (e.getSource() == btnSaveReport) {
            saveReportCardsToFile();
        } else if (e.getSource() == btnViewReport) {
            viewReportCardFile();
        } else if (e.getSource() == btnClear) {
            clearFields();
        }
    }

    // Validates inputs, creates Student object, updates ranks and table
    private void addStudent() {
        String rollNo = txtRoll.getText().trim().replace("|", "");
        String name = txtName.getText().trim().replace("|", "");

        if (rollNo.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both Roll Number and Student Name.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Prevent duplicate roll numbers
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).rollNo.equalsIgnoreCase(rollNo)) {
                JOptionPane.showMessageDialog(this, "Roll Number '" + rollNo + "' already exists.", "Duplicate Entry", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        try {
            int math = parseMark(txtMath.getText().trim(), "Mathematics");
            int science = parseMark(txtScience.getText().trim(), "Science");
            int english = parseMark(txtEnglish.getText().trim(), "English");
            int computer = parseMark(txtComputer.getText().trim(), "Computer Science");
            int history = parseMark(txtHistory.getText().trim(), "History");

            Student s = new Student(rollNo, name, math, science, english, computer, history);
            students.add(s);

            calculateRanks();
            refreshTable();
            saveRawRecords();
            clearFields();

            lblStatus.setText(" Added " + s.name + " | Total: " + s.total + " | Grade: " + s.grade + " | Rank: " + s.rank);

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Marks", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Helper method to parse and validate marks between 0 and 100
    private int parseMark(String text, String subject) {
        int mark;
        try {
            mark = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid whole number for " + subject + ".");
        }
        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException(subject + " marks must be between 0 and 100.");
        }
        return mark;
    }

    // Sorts students by total marks (descending) using basic bubble sort and assigns ranks
    private void calculateRanks() {
        int n = students.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (students.get(j).total < students.get(j + 1).total) {
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }

        // Assign ranks (students with identical total marks share the same rank)
        for (int i = 0; i < n; i++) {
            if (i > 0 && students.get(i).total == students.get(i - 1).total) {
                students.get(i).rank = students.get(i - 1).rank;
            } else {
                students.get(i).rank = i + 1;
            }
        }
    }

    // Updates JTable rows with the sorted student list
    private void refreshTable() {
        tableModel.setRowCount(0);
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            Object[] row = {
                s.rank,
                s.rollNo,
                s.name,
                s.total,
                String.format("%.2f%%", s.percentage),
                String.format("%.2f", s.cgpa),
                s.grade
            };
            tableModel.addRow(row);
        }
    }

    // File Handling (Write): Generates formatted report cards in ReportCards.txt
    private void saveReportCardsToFile() {
        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No student records available to save.", "Empty List", JOptionPane.WARNING_MESSAGE);
            return;
        }

        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(REPORT_FILE));
            writer.write("=====================================================\n");
            writer.write("               CLASS STUDENT REPORT CARDS            \n");
            writer.write("=====================================================\n\n");

            for (int i = 0; i < students.size(); i++) {
                Student s = students.get(i);
                writer.write("-----------------------------------------------------\n");
                writer.write("Roll No     : " + s.rollNo + "\n");
                writer.write("Student Name: " + s.name + "\n");
                writer.write("Class Rank  : #" + s.rank + " out of " + students.size() + "\n");
                writer.write("-----------------------------------------------------\n");
                writer.write(String.format("  Mathematics      : %3d / 100\n", s.math));
                writer.write(String.format("  Science          : %3d / 100\n", s.science));
                writer.write(String.format("  English          : %3d / 100\n", s.english));
                writer.write(String.format("  Computer Science : %3d / 100\n", s.computer));
                writer.write(String.format("  History          : %3d / 100\n", s.history));
                writer.write("-----------------------------------------------------\n");
                writer.write(String.format("Total Marks : %d / 500\n", s.total));
                writer.write(String.format("Percentage  : %.2f%%\n", s.percentage));
                writer.write(String.format("CGPA        : %.2f / 10.00\n", s.cgpa));
                writer.write("Final Grade : " + s.grade + "\n");
                writer.write("=====================================================\n\n");
            }

            File file = new File(REPORT_FILE);
            lblStatus.setText(" Report cards saved to: " + file.getAbsolutePath());
            JOptionPane.showMessageDialog(this, "Report cards saved successfully to:\n" + file.getAbsolutePath(), "File Saved", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving report cards: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (writer != null) writer.close();
            } catch (IOException ignored) {
            }
        }
    }

    // File Handling (Read): Reads ReportCards.txt and displays it in a scrollable dialog
    private void viewReportCardFile() {
        File file = new File(REPORT_FILE);
        if (!file.exists()) {
            JOptionPane.showMessageDialog(this, "ReportCards.txt does not exist yet. Click 'Save Report Cards' first.", "File Not Found", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder content = new StringBuilder();
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }

            JTextArea textArea = new JTextArea(content.toString());
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(540, 420));

            JOptionPane.showMessageDialog(this, scrollPane, "Saved Report Cards (" + REPORT_FILE + ")", JOptionPane.PLAIN_MESSAGE);

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading file: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (reader != null) reader.close();
            } catch (IOException ignored) {
            }
        }
    }

    // Persists raw data so classmates remain loaded across application restarts
    private void saveRawRecords() {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(DATA_FILE));
            for (int i = 0; i < students.size(); i++) {
                Student s = students.get(i);
                writer.write(s.rollNo + "|" + s.name + "|" + s.math + "|" + s.science + "|" + s.english + "|" + s.computer + "|" + s.history);
                writer.newLine();
            }
        } catch (IOException ex) {
            lblStatus.setText(" Warning: Could not auto-save backup data.");
        } finally {
            try {
                if (writer != null) writer.close();
            } catch (IOException ignored) {
            }
        }
    }

    // Loads raw data on startup
    private void loadExistingRecords() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return;
        }

        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 7) {
                    Student s = new Student(
                        parts[0],
                        parts[1],
                        Integer.parseInt(parts[2]),
                        Integer.parseInt(parts[3]),
                        Integer.parseInt(parts[4]),
                        Integer.parseInt(parts[5]),
                        Integer.parseInt(parts[6])
                    );
                    students.add(s);
                }
            }
            calculateRanks();
            refreshTable();
            lblStatus.setText(" Loaded " + students.size() + " existing student record(s).");
        } catch (Exception ex) {
            lblStatus.setText(" Could not load previous records.");
        } finally {
            try {
                if (reader != null) reader.close();
            } catch (IOException ignored) {
            }
        }
    }

    private void clearFields() {
        txtRoll.setText("");
        txtName.setText("");
        txtMath.setText("");
        txtScience.setText("");
        txtEnglish.setText("");
        txtComputer.setText("");
        txtHistory.setText("");
        txtRoll.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                StudentResultGUI app = new StudentResultGUI();
                app.setVisible(true);
            }
        });
    }
}