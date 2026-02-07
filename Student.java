package student_management;

/**
 * Student entity - same structure as table: id, name, department, marks
 */
public class Student {
    private int id;
    private String name;
    private String department;
    private double marks;

    public Student(int id, String name, String department, double marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getMarks() { return marks; }

    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }
    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) this.marks = marks;
    }

    public void display() {
        System.out.printf("%d | %-15s | %-10s | %.2f%n", id, name, department, marks);
    }
}
