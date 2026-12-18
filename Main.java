import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        GradeManager manager = new GradeManager();

        boolean running = true;

        while (running) {

            System.out.println("\n===== STUDENT GRADE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add student");
            System.out.println("2. Add grade");
            System.out.println("3. View all students");
            System.out.println("4. Search student");
            System.out.println("5. Update student");
            System.out.println("6. Delete student");
            System.out.println("7. Demonstrate polymorphism");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter student ID: ");
                    String id = scanner.nextLine();

                    manager.addStudent(new Student(name, id));
                    break;

                case 2:
                    System.out.print("Enter student ID: ");
                    String studentId = scanner.nextLine();

                    System.out.print("Enter grade: ");

                    try {
                        double grade = Double.parseDouble(scanner.nextLine());
                        manager.addGrade(studentId, grade);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid grade.");
                    }
                    break;

                case 3:
                    manager.displayStudents();
                    break;

                case 4:
                    System.out.print("Enter student ID: ");
                    manager.findStudent(scanner.nextLine());
                    break;

                case 5:
                    System.out.print("Enter student ID: ");
                    String updateId = scanner.nextLine();

                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();

                    manager.updateStudent(updateId, newName);
                    break;

                case 6:
                    System.out.print("Enter student ID: ");
                    manager.deleteStudent(scanner.nextLine());
                    break;

                case 7:
                    Person student = new Student("John", "S001");
                    Person teacher = new Teacher("Mr Smith", "T001");

                    displayRole(student);
                    displayRole(teacher);
                    break;

                case 8:
                    running = false;
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    public static void displayRole(Person person) {
        System.out.println(
                person.getName() + " is a " + person.getRole()
        );
    }
}
