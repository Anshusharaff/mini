package mini;
import java.util.*;
import java.io.*;

// Student Class
class Student {
    private String name;
    private int rollNo;
    private double marks;

    public Student(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public void updateMarks(double marks) {
        this.marks = marks;
    }

    public String getGrade() {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 50) return "C";
        else return "Fail";
    }

    public void display() {
        System.out.println("Name: " + name +
                " | Roll: " + rollNo +
                " | Marks: " + marks +
                " | Grade: " + getGrade());
    }

    // Convert object to file format
    public String toFileString() {
        return name + "," + rollNo + "," + marks;
    }
}

// Main Class
public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadFromFile(); // load data at start

        int choice;

        do {
            System.out.println("\n==== Student Management System ====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    saveToFile();
                    System.out.println("Data saved. Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // Add Student
    public static void addStudent() {
        sc.nextLine(); // clear buffer
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        students.add(new Student(name, roll, marks));
        saveToFile(); // auto save
        System.out.println("Student added successfully!");
    }

    // Display Students
    public static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // Search Student
    public static void searchStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.getRollNo() == roll) {
                s.display();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Update Student
    public static void updateStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.getRollNo() == roll) {
                System.out.print("Enter new marks: ");
                double marks = sc.nextDouble();
                s.updateMarks(marks);
                saveToFile();
                System.out.println("Updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Delete Student
    public static void deleteStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        Iterator<Student> iterator = students.iterator();

        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getRollNo() == roll) {
                iterator.remove();
                saveToFile();
                System.out.println("Deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Save to File
    public static void saveToFile() {
        try {
            FileWriter writer = new FileWriter("students.txt");

            for (Student s : students) {
                writer.write(s.toFileString() + "\n");
            }

            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }

    // Load from File
    public static void loadFromFile() {
        try {
            File file = new File("students.txt");

            if (!file.exists()) return;

            Scanner fileReader = new Scanner(file);

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String[] data = line.split(",");

                String name = data[0];
                int roll = Integer.parseInt(data[1]);
                double marks = Double.parseDouble(data[2]);

                students.add(new Student(name, roll, marks));
            }

            fileReader.close();
        } catch (Exception e) {
            System.out.println("Error loading file!");
        }
    }
}
