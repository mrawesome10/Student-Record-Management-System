
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        StorageManager manager = new StorageManager();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\n===== STUDENT RECORD MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Generate Report");
            System.out.println("7. Save Data");
            System.out.println("8. Load From Text File");
            System.out.println("9. Load From Binary File");
            System.out.println("10. Load From Serialized File");
            System.out.println("11. Create Backup");
            System.out.println("12. Show File Information");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            try {

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        try {

                            System.out.print("Student ID: ");
                            int id = Integer.parseInt(scanner.nextLine());

                            System.out.print("Name: ");
                            String name = scanner.nextLine();

                            System.out.print("Department: ");
                            String department = scanner.nextLine();

                            System.out.print("GPA (0.0 - 4.0): ");
                            double gpa = Double.parseDouble(scanner.nextLine());

                            Student student =
                                    new Student(id, name, department, gpa);

                            if (manager.addStudent(student)) {
                                System.out.println("Student added successfully.");
                            } else {
                                System.out.println("Student ID already exists.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Invalid numeric input.");
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 2:

                        System.out.print("Enter Student ID: ");
                        int searchId =
                                Integer.parseInt(scanner.nextLine());

                        Student found =
                                manager.searchStudent(searchId);

                        if (found != null) {
                            System.out.println(found);
                        } else {
                            System.out.println("Student not found.");
                        }

                        break;

                    case 3:

                        try {

                            System.out.print("Student ID: ");
                            int id =
                                    Integer.parseInt(scanner.nextLine());

                            System.out.print("New Name: ");
                            String name =
                                    scanner.nextLine();

                            System.out.print("New Department: ");
                            String department =
                                    scanner.nextLine();

                            System.out.print("New GPA: ");
                            double gpa =
                                    Double.parseDouble(scanner.nextLine());

                            if (manager.updateStudent(
                                    id,
                                    name,
                                    department,
                                    gpa)) {

                                System.out.println(
                                        "Student updated successfully.");

                            } else {

                                System.out.println(
                                        "Student not found.");
                            }

                        } catch (Exception e) {
                            System.out.println(
                                    "Invalid input.");
                        }

                        break;

                    case 4:

                        System.out.print("Student ID: ");
                        int deleteId =
                                Integer.parseInt(scanner.nextLine());

                        if (manager.deleteStudent(deleteId)) {
                            System.out.println(
                                    "Student deleted successfully.");
                        } else {
                            System.out.println(
                                    "Student not found.");
                        }

                        break;

                    case 5:

                        ArrayList<Student> students =
                                manager.getAllStudents();

                        if (students.isEmpty()) {

                            System.out.println(
                                    "No students available.");

                        } else {

                            for (Student s : students) {
                                System.out.println(s);
                            }
                        }

                        break;

                    case 6:

                        System.out.println("\n===== REPORT =====");

                        System.out.println(
                                "Total Students: "
                                        + manager.getTotalStudents());

                        System.out.printf(
                                "Average GPA: %.2f%n",
                                manager.getAverageGPA());

                        Student highest =
                                manager.getHighestGPAStudent();

                        Student lowest =
                                manager.getLowestGPAStudent();

                        if (highest != null) {

                            System.out.println(
                                    "Highest GPA: "
                                            + highest.getGpa()
                                            + " ("
                                            + highest.getName()
                                            + ")");
                        }

                        if (lowest != null) {

                            System.out.println(
                                    "Lowest GPA: "
                                            + lowest.getGpa()
                                            + " ("
                                            + lowest.getName()
                                            + ")");
                        }

                        break;

                    case 7:

                        manager.saveAll();

                        System.out.println(
                                "Data saved successfully.");

                        break;

                    case 8:

                        manager.loadFromTextFile();

                        System.out.println(
                                "Loaded from text file.");

                        break;

                    case 9:

                        manager.loadFromBinaryFile();

                        System.out.println(
                                "Loaded from binary file.");

                        break;

                    case 10:

                        manager.loadFromSerializedFile();

                        System.out.println(
                                "Loaded from serialized file.");

                        break;

                    case 11:

                        manager.createBackup();

                        System.out.println(
                                "Backup created successfully.");

                        break;

                    case 12:

                        manager.printFileInfo(
                                manager.getTextFilePath());

                        manager.printFileInfo(
                                manager.getBinaryFilePath());

                        manager.printFileInfo(
                                manager.getSerialFilePath());

                        break;

                    case 0:

                        running = false;

                        System.out.println(
                                "Goodbye!");

                        break;

                    default:

                        System.out.println(
                                "Invalid option.");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid menu number.");
            }
        }

        scanner.close();
    }
}