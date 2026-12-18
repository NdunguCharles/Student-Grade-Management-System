
import java.io.*;
import java.util.ArrayList;

public class GradeManager {

    private ArrayList<Student> students;
    private final String fileName = "students.csv";

    public GradeManager() {
        students = new ArrayList<>();
        loadStudents();
    }

    public void addStudent(Student student) {
        if (findStudent(student.getId()) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        students.add(student);
        saveStudents();
        System.out.println("Student added successfully.");
    }

    public Student findStudent(String id) {
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(id)) {
                return student;
            }
        }

        return null;
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students have been registered.");
            return;
        }

        System.out.println("\n--- Student Records ---");

        for (Student student : students) {
            System.out.println("Name: " + student.getName());
            System.out.println("ID: " + student.getId());
            System.out.println("Role: " + student.getRole());
            System.out.println("Average: " +
                    (student.getGradeCount() == 0
                            ? "No grades recorded"
                            : String.format("%.2f", student.calculateAverage())));
            System.out.println("Letter Grade: " +
                    student.calculateLetterGrade());
            System.out.println("-----------------------");
        }
    }

    public void addGrade(String id, double grade) {
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        if (grade < 0 || grade > 100) {
            System.out.println("Grade must be between 0 and 100.");
            return;
        }

        student.addGrade(grade);
        saveStudents();
    }

    public void updateStudent(String id, String newName) {
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        if (newName == null || newName.trim().isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        student.setName(newName);
        saveStudents();
        System.out.println("Student updated successfully.");
    }

    public void deleteStudent(String id) {
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(student);
        saveStudents();
        System.out.println("Student deleted successfully.");
    }

    public ArrayList<Student> getStudents() {
        return new ArrayList<>(students);
    }

    // Save student records to CSV
    private void saveStudents() {
        try (PrintWriter writer = new PrintWriter(
                new FileWriter(fileName))) {

            for (Student student : students) {

                writer.print(student.getId() + ",");
                writer.print(student.getName());

                for (double grade : student.getGrades()) {
                    writer.print("," + grade);
                }

                writer.println();
            }

        } catch (IOException e) {
            System.out.println("Error saving student records: "
                    + e.getMessage());
        }
    }

    // Load student records from CSV
    private void loadStudents() {
        File file = new File(fileName);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length < 2) {
                    continue;
                }

                String id = data[0];
                String name = data[1];

                if (id.isEmpty() || findStudent(id) != null) {
                    continue;
                }

                Student student = new Student(name, id);

                for (int i = 2; i < data.length; i++) {
                    try {
                        student.loadGrade(Double.parseDouble(data[i]));
                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid grade.");
                    }
                }

                students.add(student);
            }

        } catch (IOException e) {
            System.out.println("Error loading student records: "
                    + e.getMessage());
        }
    }
}

