
import java.util.ArrayList;

public class Student extends Person {

    private ArrayList<Double> grades;

    public Student(String name, String id) {
        super(name, id);
        grades = new ArrayList<>();
    }

    public void addGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
            System.out.println("Grade added successfully.");
        } else {
            System.out.println("Grade must be between 0 and 100.");
        }
    }

    // Used when loading grades from the CSV file
    public void loadGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
        }
    }

    public double calculateAverage() {
        if (grades.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (double grade : grades) {
            total += grade;
        }

        return total / grades.size();
    }

    public int getGradeCount() {
        return grades.size();
    }

    public ArrayList<Double> getGrades() {
        return new ArrayList<>(grades);
    }

    public String calculateLetterGrade() {
        if (grades.isEmpty()) {
            return "Not graded";
        }

        double average = calculateAverage();

        if (average >= 80) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 50) {
            return "D";
        } else if (average >= 40) {
            return "E";
        } else {
            return "F";
        }
    }

    @Override
    public String getRole() {
        return "Student";
    }
}
