```java
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    int age;
    String department;
    double marks;

    Student(int rollNo, String name, int age, String department, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.department = department;
        this.marks = marks;
    }

    void display() {
        System.out.println("Roll No     : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Age         : " + age);
        System.out.println("Department  : " + department);
        System.out.println("Marks       : " + marks);
        System.out.println("-----------------------------");
    }
}

public class StudentDatabaseSystem {

    static ArrayList<Student> database = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add student
    static void addStudent() {
        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        database.add(new Student(rollNo, name, age, department, marks));

        System.out.println("Student record added successfully!");
    }

    // Display all students
    static void displayStudents() {
        if (database.isEmpty()) {
            System.out.println("Database is empty.");
            return;
        }

        System.out.println("\n===== STUDENT DATABASE =====");

        for (Student student : database) {
            student.display();
        }
    }

    // Search student
    static void searchStudent() {
        System.out.print("Enter Roll Number to search: ");
        int rollNo = sc.nextInt();

        for (Student student : database) {
            if (student.rollNo == rollNo) {
                System.out.println("\nStudent Found:");
                student.display();
                return;
            }
        }

        System.out.println("Student record not found.");
    }

    // Update student
    static void updateStudent() {
        System.out.print("Enter Roll Number to update: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        for (Student student : database) {
            if (student.rollNo == rollNo) {

                System.out.print("Enter New Name: ");
                student.name = sc.nextLine();

                System.out.print("Enter New Age: ");
                student.age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Department: ");
                student.department = sc.nextLine();

                System.out.print("Enter New Marks: ");
                student.marks = sc.nextDouble();

                System.out.println("Student record updated successfully!");
                return;
            }
        }

        System.out.println("Student record not found.");
    }

    // Delete student
    static void deleteStudent() {
        System.out.print("Enter Roll Number to delete: ");
        int rollNo = sc.nextInt();

        for (int i = 0; i < database.size(); i++) {
            if (database.get(i).rollNo == rollNo) {
                database.remove(i);
                System.out.println("Student record deleted successfully!");
                return;
            }
        }

        System.out.println("Student record not found.");
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT DATABASE SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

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
                    System.out.println("Exiting Student Database System...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
```
