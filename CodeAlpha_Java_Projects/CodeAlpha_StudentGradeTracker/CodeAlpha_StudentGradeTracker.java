import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class CodeAlpha_StudentGradeTracker extends JFrame implements ActionListener {
	private static final long serialVersionUID = 1L;
	JTextField nameField, gradeField;
    JTextArea displayArea;
    JButton addButton, reportButton;

    ArrayList<Student> students = new ArrayList<>();

    public CodeAlpha_StudentGradeTracker() {
        setTitle("Student Grade Tracker");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Student Name:"));
        nameField = new JTextField(15);
        add(nameField);

        add(new JLabel("Grade:"));
        gradeField = new JTextField(10);
        add(gradeField);

        addButton = new JButton("Add Student");
        reportButton = new JButton("Generate Report");

        add(addButton);
        add(reportButton);

        displayArea = new JTextArea(20, 40);
        displayArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(displayArea);
        add(scrollPane);

        addButton.addActionListener(this);
        reportButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {

            try {
                String name = nameField.getText();
                double grade = Double.parseDouble(gradeField.getText());

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Please enter a student name.");
                    return;
                }

                students.add(new Student(name, grade));

                JOptionPane.showMessageDialog(this,
                        "Student Added Successfully!");

                nameField.setText("");
                gradeField.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid grade.");
            }
        }

        if (e.getSource() == reportButton) {

            if (students.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "No student records available.");
                return;
            }

            double total = 0;
            double highest = students.get(0).grade;
            double lowest = students.get(0).grade;

            StringBuilder report = new StringBuilder();

            report.append("===== STUDENT GRADE REPORT =====\n\n");

            for (Student s : students) {
                report.append("Name: ")
                      .append(s.name)
                      .append(" | Grade: ")
                      .append(s.grade)
                      .append("\n");

                total += s.grade;

                if (s.grade > highest)
                    highest = s.grade;

                if (s.grade < lowest)
                    lowest = s.grade;
            }

            double average = total / students.size();

            report.append("\n----------------------------\n");
            report.append("Average Score: ")
                  .append(String.format("%.2f", average))
                  .append("\n");

            report.append("Highest Score: ")
                  .append(String.format("%.2f", highest))
                  .append("\n");

            report.append("Lowest Score: ")
                  .append(String.format("%.2f", lowest))
                  .append("\n");

            displayArea.setText(report.toString());
        }
    }

    public static void main(String[] args) {
        new CodeAlpha_StudentGradeTracker();
    }
}