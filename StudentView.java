package view;

import util.ValidatorUtil;
import model.Student;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import controller.StudentController;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.awt.*;
import java.util.List;

public class StudentView extends JFrame {
    private JButton listButton;
    private JButton addButton;
    private JTextField nameField;
    private JTextField ageField;
    private JTable table;
    private DefaultTableModel tableModel;
    private StudentController controller = new StudentController();

    public StudentView() {
        setTitle("Student Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Table
        tableModel = new DefaultTableModel(new Object[] { "ID", "Name", "Age" }, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Input panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout());
        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField(10);
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Age:"));
        ageField = new JTextField(5);
        inputPanel.add(ageField);
        addButton = new JButton("Add Student");
        inputPanel.add(addButton);
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = getStudentName();
                int age = getStudentAge();
                if (name.isEmpty() || age < 0) {
                    showError("Please enter a valid name and age.");
                    return;
                }
                controller.addStudent(name, age);
                setStudents(controller.getAllStudents());
                clearFields();
            }
        });
        listButton = new JButton("List All Students");
        inputPanel.add(listButton);
        listButton.addActionListener((ActionEvent e) -> {
            // Refresh the table with all students
            setStudents(controller.getAllStudents());
        });

        add(inputPanel, BorderLayout.SOUTH);
        clearFields();

        setVisible(true);
    }

    private void setStudents(List<Student> students) {
        tableModel.setRowCount(0);
        for (Student s : students) {
            tableModel.addRow(new Object[] { s.getId(), s.getName(), s.getAge() });
        }
    }

    public String getStudentName() {
        if (ValidatorUtil.validateName (nameField.getText())){
            return nameField.getText();
        } else {
            return "";
        }
    }

    public int getStudentAge() {
        if (ValidatorUtil.validateAge(ageField.getText())){
            return Integer.parseInt(ageField.getText());
        } else {
            return -1;
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void clearFields () {
        nameField.setText("");
        ageField.setText("0");
    }
}
