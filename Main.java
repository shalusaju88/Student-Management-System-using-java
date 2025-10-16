import java.util.*;

// Base class
class Student {
    private int rollNo;
    private String name;
    private double marks;

    public Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public double getMarks() { return marks; }

    public String getGrade() {
        if (marks >= 90) return "A+";
        else if (marks >= 75) return "A";
        else if (marks >= 60) return "B";
        else if (marks >= 40) return "C";
        else return "Fail";
    }

    public void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + getGrade());
        System.out.println("---------------------------");
    }
}

// Management class
class StudentManagement {
    private ArrayList<Student> students = new ArrayList<>();
    private Scanner sc;

    public StudentManagement(Scanner sc) {
        this.sc = sc;
    }

    public void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();
        students.add(new Student(roll, name, marks));
        System.out.println("✅ Student added successfully!\n");
    }

    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠️ No student records found!\n");
            return;
        }
        System.out.println("\n📘 Student Details:");
        for (Student s : students)
            s.display();
    }

    public void searchStudent() {
        System.out.print("Enter Roll No to search: ");
        int roll = sc.nextInt();
        for (Student s : students) {
            if (s.getRollNo() == roll) {
                System.out.println("✅ Student Found:\n");
                s.display();
                return;
            }
        }
        System.out.println("❌ Student not found!\n");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagement sm = new StudentManagement(sc);
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: sm.addStudent(); break;
                case 2: sm.viewAllStudents(); break;
                case 3: sm.searchStudent(); break;
                case 4: System.out.println("👋 Exiting..."); break;
                default: System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }
} 