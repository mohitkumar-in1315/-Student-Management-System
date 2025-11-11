/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentproject;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class StudentManagementSystem extends JFrame {
    private JTextField nameField, idField, gradeField, dobField, contactField, emailField, searchField;
    private JRadioButton maleBtn, femaleBtn;
    private JTable studentTable;
    private DefaultTableModel tableModel;

    public StudentManagementSystem() {
        setTitle("Student Management System by Group 5");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Title
        JLabel title = new JLabel("STUDENT MANAGEMENT SYSTEM", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        nameField = new JTextField();
        idField = new JTextField();
        gradeField = new JTextField();
        dobField = new JTextField();
        contactField = new JTextField();
        emailField = new JTextField();

        maleBtn = new JRadioButton("Male");
        femaleBtn = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);

        formPanel.add(new JLabel("Student Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Student ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Student Grade:"));
        formPanel.add(gradeField);
        formPanel.add(new JLabel("Date of Birth:"));
        formPanel.add(dobField);
        formPanel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.add(maleBtn);
        genderPanel.add(femaleBtn);
        formPanel.add(genderPanel);
        formPanel.add(new JLabel("Contact Name:"));
        formPanel.add(contactField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);

        add(formPanel, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addBtn = new JButton("Add Student");
        JButton resetBtn = new JButton("Reset");
        JButton deleteBtn = new JButton("Delete Record");
        JButton searchBtn = new JButton("Search by ID");
        searchField = new JTextField(10);

        buttonPanel.add(addBtn);
        buttonPanel.add(resetBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(new JLabel("Search by ID:"));
        buttonPanel.add(searchField);
        buttonPanel.add(searchBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // Table Panel
        String[] columns = {"Student Name", "Student ID", "Student Grade", "Date of Birth", "Gender", "Contact Name", "Email"};
        tableModel = new DefaultTableModel(columns, 0);
        studentTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(studentTable);
        add(tableScroll, BorderLayout.EAST);

        // Button Actions (basic examples)
        addBtn.addActionListener(e -> {
            String gender = maleBtn.isSelected() ? "Male" : femaleBtn.isSelected() ? "Female" : "";
            tableModel.addRow(new Object[]{
                nameField.getText(), idField.getText(), gradeField.getText(),
                dobField.getText(), gender, contactField.getText(), emailField.getText()
            });
        });

        resetBtn.addActionListener(e -> {
            nameField.setText(""); idField.setText(""); gradeField.setText("");
            dobField.setText(""); contactField.setText(""); emailField.setText("");
            genderGroup.clearSelection();
        });

        deleteBtn.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();
            if (selectedRow != -1) {
                tableModel.removeRow(selectedRow);
            }
        });

        searchBtn.addActionListener(e -> {
            String searchId = searchField.getText();
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (tableModel.getValueAt(i, 1).equals(searchId)) {
                    studentTable.setRowSelectionInterval(i, i);
                    break;
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentManagementSystem().setVisible(true));
    }
}
