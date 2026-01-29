import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n====== Student Management System ======");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort Students by Name");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        service.addStudent();
                        break;
                    case 2:
                        service.viewAllStudents();
                        break;
                    case 3:
                        System.out.print("Enter Student ID: ");
                        service.searchStudentById(sc.nextInt());
                        break;
                    case 4:
                        System.out.print("Enter Student ID: ");
                        service.updateStudent(sc.nextInt());
                        break;
                    case 5:
                        System.out.print("Enter Student ID: ");
                        service.deleteStudent(sc.nextInt());
                        break;
                    case 6:
                        service.sortByName();
                        break;
                    case 7:
                        System.out.println("Exiting application...");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}
