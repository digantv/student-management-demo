package student_management;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Student Management System - Database version. Replaces file handling with
 * DBUtils (MySQL).
 */
public class StudentManagement {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
	loadFromDB();

	System.out.println("=============================================");
	System.out.println("  STUDENT MANAGEMENT SYSTEM (Database)");
	System.out.println("  Data stored in MySQL: student_management");
	System.out.println("=============================================");

	int choice;
	do {
	    printMenu();
	    choice = sc.nextInt();

	    switch (choice) {
	    case 1:
		addStudent();
		break;
	    case 2:
		viewAll();
		break;
	    case 3:
		searchById();
		break;
	    case 4:
		updateStudent();
		break;
	    case 5:
		deleteStudent();
		break;
	    case 6:
		System.out.println("Goodbye!");
		break;
	    default:
		System.out.println("Invalid choice. Try again.");
	    }
	} while (choice != 6);

	sc.close();
    }

    static void printMenu() {
	System.out.println("\n===== MENU =====");
	System.out.println("1. Add Student");
	System.out.println("2. View All Students");
	System.out.println("3. Search by ID");
	System.out.println("4. Update Student");
	System.out.println("5. Delete Student");
	System.out.println("6. Exit");
	System.out.print("Enter choice: ");
    }

    static void loadFromDB() {
	students.clear();
	try {
	    ResultSet rs = DBUtils.executeQueryGetResult("SELECT * FROM students");

	    while (rs.next()) {
		int id = rs.getInt("id");
		String name = rs.getString("name");
		String dept = rs.getString("department");
		double marks = rs.getDouble("marks");

		students.add(new Student(id, name, dept, marks));
	    }
	} catch (SQLException e) {
	    e.printStackTrace();
	}
    }

    static void addStudent() {
	System.out.println("\n--- Add Student ---");

	System.out.print("Enter ID: ");
	int id = sc.nextInt();

	for (Student s : students) {
	    if (s.getId() == id) {
		System.out.println("Error: Student with ID " + id + " already exists!");
		return;
	    }
	}

	sc.nextLine();

	System.out.print("Enter Name: ");
	String name = sc.nextLine();

	System.out.print("Enter Department: ");
	String dept = sc.nextLine();

	System.out.print("Enter Marks: ");
	double marks = sc.nextDouble();

	String query = "INSERT INTO students VALUES (" + id + ", '" + name + "', '" + dept + "', " + marks + ")";
	DBUtils.executeQuery(query);

	students.add(new Student(id, name, dept, marks));
	System.out.println("Student added successfully!");
    }

    static void viewAll() {
	System.out.println("\n--- All Students ---");

	if (students.isEmpty()) {
	    System.out.println("No students found.");
	    return;
	}

	System.out.println("ID | Name            | Department | Marks");
	System.out.println("--------------------------------------------");
	for (Student s : students) {
	    s.display();
	}
	System.out.println("--------------------------------------------");
	System.out.println("Total: " + students.size() + " student(s)");
    }

    static void searchById() {
	System.out.println("\n--- Search Student ---");
	System.out.print("Enter ID to search: ");
	int id = sc.nextInt();

	for (Student s : students) {
	    if (s.getId() == id) {
		System.out.println("\nStudent Found:");
		System.out.println("ID | Name            | Department | Marks");
		System.out.println("--------------------------------------------");
		s.display();
		return;
	    }
	}
	System.out.println("Student with ID " + id + " not found.");
    }

    static void updateStudent() {
	System.out.println("\n--- Update Student ---");
	System.out.print("Enter ID to update: ");
	int id = sc.nextInt();

	for (Student s : students) {
	    if (s.getId() == id) {
		System.out.println("Current details:");
		s.display();

		sc.nextLine();

		System.out.print("New Name (press Enter to skip): ");
		String name = sc.nextLine();
		if (!name.isEmpty())
		    s.setName(name);

		System.out.print("New Department (press Enter to skip): ");
		String dept = sc.nextLine();
		if (!dept.isEmpty())
		    s.setDepartment(dept);

		System.out.print("New Marks (-1 to skip): ");
		double marks = sc.nextDouble();
		if (marks >= 0 && marks <= 100)
		    s.setMarks(marks);

		String query = "UPDATE students SET name='" + s.getName() + "', department='" + s.getDepartment()
			+ "', marks=" + s.getMarks() + " WHERE id=" + id;
		DBUtils.executeQuery(query);

		System.out.println("Student updated successfully!");
		return;
	    }
	}
	System.out.println("Student with ID " + id + " not found.");
    }

    static void deleteStudent() {
	System.out.println("\n--- Delete Student ---");
	System.out.print("Enter ID to delete: ");
	int id = sc.nextInt();

	boolean removed = students.removeIf(s -> s.getId() == id);

	if (removed) {
	    String query = "DELETE FROM students WHERE id=" + id;
	    DBUtils.executeQuery(query);
	    System.out.println("Student deleted successfully!");
	} else {
	    System.out.println("Student with ID " + id + " not found.");
	}
    }
}
