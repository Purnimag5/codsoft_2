import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GradeCalculatorGUI extends JFrame {
    private JTextField subjectField;
    private JButton submitSubjectsBtn;
    private JPanel marksPanel;
    private JButton calculateBtn;
    private JTextField[] marksFields;
    private JTextArea resultArea;  // For displaying results inside window

    public GradeCalculatorGUI() {
        setTitle("Grade Calculator");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Top Panel for entering number of subjects
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Enter number of subjects: "));
        subjectField = new JTextField(5);
        topPanel.add(subjectField);
        submitSubjectsBtn = new JButton("OK");
        topPanel.add(submitSubjectsBtn);
        add(topPanel, BorderLayout.NORTH);

        // Panel for marks (dynamic)
        marksPanel = new JPanel();
        marksPanel.setLayout(new GridLayout(0, 2, 10, 10));
        add(marksPanel, BorderLayout.CENTER);

        // Bottom panel with calculate button + results
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        calculateBtn = new JButton("Calculate Result");
        calculateBtn.setEnabled(false);
        bottomPanel.add(calculateBtn, BorderLayout.NORTH);

        resultArea = new JTextArea(5, 30);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        resultArea.setBorder(BorderFactory.createTitledBorder("Result"));
        bottomPanel.add(new JScrollPane(resultArea), BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);

        // Action when subjects are entered
        submitSubjectsBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int numSubjects = Integer.parseInt(subjectField.getText());
                    if (numSubjects <= 0) {
                        JOptionPane.showMessageDialog(null, "Enter a valid number of subjects.");
                        return;
                    }
                    marksPanel.removeAll();
                    marksFields = new JTextField[numSubjects];
                    for (int i = 0; i < numSubjects; i++) {
                        marksPanel.add(new JLabel("Marks for Subject " + (i + 1) + " (0-100): "));
                        marksFields[i] = new JTextField(5);
                        marksPanel.add(marksFields[i]);
                    }
                    marksPanel.revalidate();
                    marksPanel.repaint();
                    calculateBtn.setEnabled(true);
                    resultArea.setText(""); // clear old result
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Enter a valid number.");
                }
            }
        });

        // Action when calculate button is clicked
        calculateBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int totalMarks = 0;
                    int numSubjects = marksFields.length;

                    for (int i = 0; i < numSubjects; i++) {
                        int marks = Integer.parseInt(marksFields[i].getText());
                        if (marks < 0 || marks > 100) {
                            JOptionPane.showMessageDialog(null, "Marks must be between 0 and 100.");
                            return;
                        }
                        totalMarks += marks;
                    }

                    double average = (double) totalMarks / numSubjects;
                    char grade;
                    if (average >= 90) {
                        grade = 'A';
                    } else if (average >= 80) {
                        grade = 'B';
                    } else if (average >= 70) {
                        grade = 'C';
                    } else if (average >= 60) {
                        grade = 'D';
                    } else {
                        grade = 'F';
                    }

                    // Display results inside text area
                    resultArea.setText("Total Marks: " + totalMarks + "/" + (numSubjects * 100)
                                     + "\nAverage Percentage: " + String.format("%.2f", average) + "%"
                                     + "\nGrade: " + grade);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Enter valid numeric marks for all subjects.");
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GradeCalculatorGUI().setVisible(true);
        });
    }
}
