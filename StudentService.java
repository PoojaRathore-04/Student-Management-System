import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Add Student
    public void addStudent() {
        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            // Duplicate ID check
            if (searchStudentByIdInternal(id) != null) {
                System.out.println("Student with this ID already exists!");
                return;
            }

            sc.nextLine(); // consume newline
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            System.out.print("Enter Course: ");
            sc.nextLine();
            String course = sc.nextLine();

            System.out.print("Enter Marks (0-100): ");
            double marks = sc.nextDouble();

            if (marks < 0 || marks > 100) {
                System.out.println("Marks must be between 0 and 100!");
                return;
            }

            students.add(new Student(id, name, age, course, marks));
            System.out.println("Student added successfully!");

        } catch (Exception e) {
            System.out.println("Invalid input!");
            sc.nextLine();
        }
    }

    // View All Students
    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        students.forEach(System.out::println);
    }

    // Search Student by ID
    public void searchStudentById(int id) {
        Student student = searchStudentByIdInternal(id);

        if (student == null) {
            System.out.println("Student not found!");
        } else {
            System.out.println(student);
        }
    }

    // Update Student
    public void updateStudent(int id) {
        Student student = searchStudentByIdInternal(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        try {
            sc.nextLine();
            System.out.print("Enter new Name: ");
            student.setName(sc.nextLine());

            System.out.print("Enter new Age: ");
            student.setAge(sc.nextInt());

            sc.nextLine();
            System.out.print("Enter new Course: ");
            student.setCourse(sc.nextLine());

            System.out.print("Enter new Marks: ");
            double marks = sc.nextDouble();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks!");
                return;
            }

            student.setMarks(marks);
            System.out.println("Student updated successfully!");

        } catch (Exception e) {
            System.out.println("Invalid input!");
            sc.nextLine();
        }
    }

    // Delete Student
    public void deleteStudent(int id) {
        Student student = searchStudentByIdInternal(id);

        if (student == null) {
            System.out.println("Student not found!");
        } else {
            students.remove(student);
            System.out.println("Student deleted successfully!");
        }
    }

    // Sort Students by Name
    public void sortByName() {
        students.sort(Comparator.comparing(Student::getName));
        System.out.println("Students sorted by name.");
    }

    // Internal Search Method
    private Student searchStudentByIdInternal(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }
}
