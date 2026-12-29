
public class Student {

    // Private variables (Encapsulation)
    private int id;
    private String name;
    private String department;
    private double marks;

    // Default constructor
    public Student() {
        id = 0;
        name = "";
        department = "";
        marks = 0;
    }

    // Parameterized constructor
    public Student(int id, String name,
                   String department, double marks) {
        setId(id);
        setName(name);
        setDepartment(department);
        setMarks(marks);
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getMarks() {
        return marks;
    }

    // Setter methods with validation
    public boolean setId(int id) {
        if (id > 0) {
            this.id = id;
            return true;
        }
        return false;
    }

    public boolean setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
            return true;
        }
        return false;
    }

    public boolean setDepartment(String department) {
        if (department != null && !department.trim().isEmpty()) {
            this.department = department.trim();
            return true;
        }
        return false;
    }

    public boolean setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
            return true;
        }
        return false;
    }

    // Display student details
    public void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);

        if (marks >= 40) {
            System.out.println("Result: Passed");
        } else {
            System.out.println("Result: Failed");
        }
    }
}
