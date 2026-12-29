
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student[] students = new Student[100];

        int count = 0;
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Find Topper");
            System.out.println("6. Display Passed Students");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    if (count == 100) {
                        System.out.println("Student array is full.");
                        break;
                    }

                    System.out.print("Enter Student ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    if (id <= 0) {
                        System.out.println("ID must be positive.");
                        break;
                    }

                    boolean duplicate = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].getId() == id) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("Duplicate ID not allowed.");
                        break;
                    }

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty.");
                        break;
                    }

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine().trim();

                    if (dept.isEmpty()) {
                        System.out.println("Department cannot be empty.");
                        break;
                    }

                    System.out.print("Enter Marks: ");
                    double marks = Double.parseDouble(sc.nextLine());

                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be between 0 and 100.");
                        break;
                    }

                    students[count] = new Student(id, name, dept, marks);
                    count++;

                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No student records found.");
                        break;
                    }

                    System.out.println("\n===== STUDENT DETAILS =====");

                    System.out.printf("%-10s %-15s %-15s %-10s%n",
                            "ID", "Name", "Department", "Marks");

                    for (int i = 0; i < count; i++) {
                        System.out.printf("%-10d %-15s %-15s %-10.2f%n",
                                students[i].getId(),
                                students[i].getName(),
                                students[i].getDepartment(),
                                students[i].getMarks());
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    id = Integer.parseInt(sc.nextLine());

                    Student found = null;

                    for (int i = 0; i < count; i++) {
                        if (students[i].getId() == id) {
                            found = students[i];
                            break;
                        }
                    }

                    if (found != null) {
                        System.out.println("\nStudent found:");
                        found.display();
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    id = Integer.parseInt(sc.nextLine());

                    found = null;

                    for (int i = 0; i < count; i++) {
                        if (students[i].getId() == id) {
                            found = students[i];
                            break;
                        }
                    }

                    if (found == null) {
                        System.out.println("Student not found.");
                        break;
                    }

                    System.out.print("Enter New Marks: ");
                    marks = Double.parseDouble(sc.nextLine());

                    if (found.setMarks(marks)) {
                        System.out.println("Marks updated successfully.");
                        System.out.println("Updated Marks: " + found.getMarks());
                    } else {
                        System.out.println("Invalid marks. Enter 0 to 100.");
                    }
                    break;

                case 5:
                    if (count == 0) {
                        System.out.println("No student records found.");
                        break;
                    }

                    Student topper = students[0];

                    for (int i = 1; i < count; i++) {
                        if (students[i].getMarks() > topper.getMarks()) {
                            topper = students[i];
                        }
                    }

                    System.out.println("\n===== TOPPER DETAILS =====");
                    topper.display();
                    break;

                case 6:
                    if (count == 0) {
                        System.out.println("No student records found.");
                        break;
                    }

                    boolean passed = false;

                    System.out.println("\n===== PASSED STUDENTS =====");

                    for (int i = 0; i < count; i++) {
                        if (students[i].getMarks() >= 40) {
                            students[i].display();
                            System.out.println("--------------------");
                            passed = true;
                        }
                    }

                    if (!passed) {
                        System.out.println("No students have passed.");
                    }
                    break;

                case 7:
                    System.out.println("Exiting Student Management System.");
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}
