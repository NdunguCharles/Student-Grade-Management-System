
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentGUI extends JFrame {

    private final GradeManager manager;
    private final DefaultTableModel tableModel;
    private final JTable studentTable;

    private final JLabel studentCountLabel;
    private final JLabel averageLabel;

    public StudentGUI() {

        manager = new GradeManager();

        setTitle("University Student Grade Management");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 45, 75));
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("Student Grade Management");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel subtitle = new JLabel("University Student Administration System");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setOpaque(false);
        titlePanel.add(title);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        // Statistics
        JPanel statistics = new JPanel(new GridLayout(1, 2, 15, 0));
        statistics.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        studentCountLabel = new JLabel("Total Students: 0");
        averageLabel = new JLabel("Average Grade: 0.00");

        studentCountLabel.setFont(new Font("Arial", Font.BOLD, 16));
        averageLabel.setFont(new Font("Arial", Font.BOLD, 16));

        statistics.add(studentCountLabel);
        statistics.add(averageLabel);

        // Table
        String[] columns = {
                "Student Name",
                "Student ID",
                "Number of Grades",
                "Average Grade",
                "Letter Grade"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);
        studentTable.setRowHeight(28);
        studentTable.setFont(new Font("Arial", Font.PLAIN, 14));
        studentTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        JScrollPane scrollPane = new JScrollPane(studentTable);

        // Buttons
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addButton = new JButton("Add Student");
        JButton gradeButton = new JButton("Add Grade");
        JButton editButton = new JButton("Edit Student");
        JButton deleteButton = new JButton("Delete Student");
        JButton searchButton = new JButton("Search");
        JButton refreshButton = new JButton("Refresh");

        buttons.add(addButton);
        buttons.add(gradeButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        buttons.add(searchButton);
        buttons.add(refreshButton);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        centerPanel.add(statistics, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(buttons, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);

        // Button actions
        addButton.addActionListener(e -> addStudent());
        gradeButton.addActionListener(e -> addGrade());
        editButton.addActionListener(e -> editStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        searchButton.addActionListener(e -> searchStudent());
        refreshButton.addActionListener(e -> refreshTable());

        refreshTable();
    }

    private void addStudent() {

        String name = JOptionPane.showInputDialog(
                this, "Enter student name:"
        );

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        String id = JOptionPane.showInputDialog(
                this, "Enter student ID:"
        );

        if (id == null || id.trim().isEmpty()) {
            return;
        }

        if (manager.findStudent(id.trim()) != null) {
            JOptionPane.showMessageDialog(
                    this, "A student with this ID already exists."
            );
            return;
        }

        manager.addStudent(new Student(name.trim(), id.trim()));
        refreshTable();
    }

    private void addGrade() {

        String id = JOptionPane.showInputDialog(
                this, "Enter student ID:"
        );

        if (id == null || id.trim().isEmpty()) {
            return;
        }

        Student student = manager.findStudent(id.trim());

        if (student == null) {
            JOptionPane.showMessageDialog(this, "Student not found.");
            return;
        }

        String input = JOptionPane.showInputDialog(
                this, "Enter grade (0-100):"
        );

        if (input == null) {
            return;
        }

        try {
            double grade = Double.parseDouble(input);

            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(
                        this, "Grade must be between 0 and 100."
                );
                return;
            }

            manager.addGrade(id.trim(), grade);
            refreshTable();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this, "Please enter a valid number."
            );
        }
    }

    private void editStudent() {

        String id = JOptionPane.showInputDialog(
                this, "Enter the student ID to edit:"
        );

        if (id == null || id.trim().isEmpty()) {
            return;
        }

        Student student = manager.findStudent(id.trim());

        if (student == null) {
            JOptionPane.showMessageDialog(this, "Student not found.");
            return;
        }

        String newName = JOptionPane.showInputDialog(
                this, "Enter the new name:", student.getName()
        );

        if (newName == null || newName.trim().isEmpty()) {
            return;
        }

        manager.updateStudent(id.trim(), newName.trim());
        refreshTable();
    }

    private void deleteStudent() {

        String id = JOptionPane.showInputDialog(
                this, "Enter the student ID to delete:"
        );

        if (id == null || id.trim().isEmpty()) {
            return;
        }

        Student student = manager.findStudent(id.trim());

        if (student == null) {
            JOptionPane.showMessageDialog(this, "Student not found.");
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Delete " + student.getName() + "?",
                "Confirm deletion",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation == JOptionPane.YES_OPTION) {
            manager.deleteStudent(id.trim());
            refreshTable();
        }
    }

    private void searchStudent() {

        String id = JOptionPane.showInputDialog(
                this, "Enter student ID to search:"
        );

        if (id == null || id.trim().isEmpty()) {
            return;
        }

        Student student = manager.findStudent(id.trim());

        if (student == null) {
            JOptionPane.showMessageDialog(this, "Student not found.");
            return;
        }

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if (tableModel.getValueAt(i, 1).toString()
                    .equalsIgnoreCase(id.trim())) {

                studentTable.setRowSelectionInterval(i, i);
                studentTable.scrollRectToVisible(
                        studentTable.getCellRect(i, 0, true)
                );
                break;
            }
        }
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        double totalAverage = 0;
        int studentsWithGrades = 0;

        for (Student student : manager.getStudents()) {

            double average = student.calculateAverage();

            String averageText = student.getGradeCount() == 0
                    ? "No grades"
                    : String.format("%.2f", average);

            tableModel.addRow(new Object[]{
                    student.getName(),
                    student.getId(),
                    student.getGradeCount(),
                    averageText,
                    student.calculateLetterGrade()
            });

            if (student.getGradeCount() > 0) {
                totalAverage += average;
                studentsWithGrades++;
            }
        }

        studentCountLabel.setText(
                "Total Students: " + manager.getStudents().size()
        );

        double overallAverage = studentsWithGrades == 0
                ? 0
                : totalAverage / studentsWithGrades;

        averageLabel.setText(
                String.format("Average Grade: %.2f", overallAverage)
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudentGUI gui = new StudentGUI();
            gui.setVisible(true);
        });
    }
}
