import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class StudentForm extends JFrame implements ActionListener {
    JTextField nameField, ageField, deptField;
    JButton submitButton, clearButton;
    JLabel resultLabel;

    public StudentForm() {
        // Frame settings
        setTitle("Student Registration Form");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        // UI Components
        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();

        JLabel ageLabel = new JLabel("Age:");
        ageField = new JTextField();

        JLabel deptLabel = new JLabel("Department:");
        deptField = new JTextField();

        submitButton = new JButton("Submit");
        clearButton = new JButton("Clear");
        resultLabel = new JLabel("");

        // Add components to frame
        add(nameLabel); add(nameField);
        add(ageLabel); add(ageField);
        add(deptLabel); add(deptField);
        add(submitButton); add(clearButton);
        add(new JLabel("")); add(resultLabel);

        // Add action listeners
        submitButton.addActionListener(this);
        clearButton.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            String name = nameField.getText().trim();
            String age = ageField.getText().trim();
            String dept = deptField.getText().trim();

            // Simple validation
            if (name.isEmpty() || age.isEmpty() || dept.isEmpty()) {
                resultLabel.setText("Please fill all fields!");
            } else {
                resultLabel.setText("Student Registered: " + name);
            }
        }

        if (e.getSource() == clearButton) {
            nameField.setText("");
            ageField.setText("");
            deptField.setText("");
            resultLabel.setText("");
        }
    }

    public static void main(String[] args) {
        new StudentForm();
    }
}
