import java.util.ArrayList;
import java.util.Scanner;

// Student class to store student information
class Student {
    private String name;
    private int id;
    private ArrayList<Double> grades;
    
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
        this.grades = new ArrayList<>();
    }
    
    public String getName() {
        return name;
    }
    
    public int getId() {
        return id;
    }
    
    public void addGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
            System.out.println("Grade added successfully!");
        } else {
            System.out.println("Invalid grade! Please enter a grade between 0 and 100.");
        }
    }
    
    public double calculateAverage() {
        if (grades.isEmpty()) {
            return 0;
        }
        
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }
    
    public void displayInfo() {
        System.out.println("\n--- Student Information ---");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Number of grades: " + grades.size());
        System.out.printf("Average grade: %.2f\n", calculateAverage());
        
        if (!grades.isEmpty()) {
            System.out.print("All grades: ");
            for (int i = 0; i < grades.size(); i++) {
                System.out.print(grades.get(i));
                if (i < grades.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }
}

// Main application class
public class StudentGradeManager {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== Welcome to Student Grade Manager ===");
        
        while (true) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addGradeToStudent();
                    break;
                case 3:
                    displayAllStudents();
                    break;
                case 4:
                    displayStudentAverage();
                    break;
                case 5:
                    calculateClassAverage();
                    break;
                case 6:
                    System.out.println("Thank you for using Student Grade Manager!");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n=== Menu ===");
        System.out.println("1. Add new student");
        System.out.println("2. Add grade to student");
        System.out.println("3. Display all students");
        System.out.println("4. Display specific student average");
        System.out.println("5. Calculate class average");
        System.out.println("6. Exit");
    }
    
    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        
        int id = getIntInput("Enter student ID: ");
        
        // Check if ID already exists
        for (Student student : students) {
            if (student.getId() == id) {
                System.out.println("Student with this ID already exists!");
                return;
            }
        }
        
        Student newStudent = new Student(name, id);
        students.add(newStudent);
        System.out.println("Student added successfully!");
    }
    
    private static void addGradeToStudent() {
        if (students.isEmpty()) {
            System.out.println("No students in the system. Please add a student first.");
            return;
        }
        
        System.out.println("\n--- Add Grade ---");
        int id = getIntInput("Enter student ID: ");
        
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student not found!");
            return;
        }
        
        double grade = getDoubleInput("Enter grade (0-100): ");
        student.addGrade(grade);
    }
    
    private static void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
            return;
        }
        
        System.out.println("\n=== All Students ===");
        for (Student student : students) {
            student.displayInfo();
        }
    }
    
    private static void displayStudentAverage() {
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
            return;
        }
        
        int id = getIntInput("Enter student ID: ");
        Student student = findStudentById(id);
        
        if (student == null) {
            System.out.println("Student not found!");
        } else {
            student.displayInfo();
        }
    }
    
    private static void calculateClassAverage() {
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
            return;
        }
        
        double totalAverage = 0;
        int studentCount = 0;
        
        for (Student student : students) {
            double avg = student.calculateAverage();
            if (avg > 0) { // Only count students who have at least one grade
                totalAverage += avg;
                studentCount++;
            }
        }
        
        if (studentCount == 0) {
            System.out.println("No students have grades yet.");
        } else {
            double classAverage = totalAverage / studentCount;
            System.out.printf("\n=== Class Average ===\n");
            System.out.printf("Class average grade: %.2f\n", classAverage);
            System.out.println("Based on " + studentCount + " students with grades.");
        }
    }
    
    private static Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Please enter a number.");
            scanner.next(); // Clear invalid input
            System.out.print(prompt);
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // Clear the newline
        return input;
    }
    
    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid input! Please enter a number.");
            scanner.next(); // Clear invalid input
            System.out.print(prompt);
        }
        double input = scanner.nextDouble();
        scanner.nextLine(); // Clear the newline
        return input;
    }
}
