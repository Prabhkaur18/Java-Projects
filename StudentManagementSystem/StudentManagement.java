import java.io.*;
import java.util.*;

class Student implements Serializable {
    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return roll + " | " + name + " | " + marks;
    }
}

public class StudentManagement {
    static ArrayList<Student> students = new ArrayList<>();
    static final String FILE_NAME = "students.dat";

    public static void main(String[] args) {
        loadData();
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n---- Student Management System ----");
            System.out.println("1. Add Student");
            System.out.println("2. View All");
            System.out.println("3. Search");
            System.out.println("4. Update");
            System.out.println("5. Delete");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            if (!sc.hasNextInt()) { sc.next(); System.out.println("Please enter a number."); continue; }
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent(sc);
                case 2 -> viewStudents();
                case 3 -> searchStudent(sc);
                case 4 -> updateStudent(sc);
                case 5 -> deleteStudent(sc);
                case 6 -> { saveData(); System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addStudent(Scanner sc) {
        System.out.print("Enter roll: ");
        int roll = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();
        students.add(new Student(roll, name, marks));
        System.out.println("Student added!");
    }

    static void viewStudents() {
        if (students.isEmpty()) System.out.println("No records found!");
        else students.forEach(System.out::println);
    }

    static void searchStudent(Scanner sc) {
        System.out.print("Enter roll to search: ");
        int roll = sc.nextInt();
        for (Student s : students) {
            if (s.roll == roll) {
                System.out.println("Found: " + s);
                return;
            }
        }
        System.out.println("Not found!");
    }

    static void updateStudent(Scanner sc) {
        System.out.print("Enter roll to update: ");
        int roll = sc.nextInt();
        for (Student s : students) {
            if (s.roll == roll) {
                sc.nextLine();
                System.out.print("Enter new name: ");
                s.name = sc.nextLine();
                System.out.print("Enter new marks: ");
                s.marks = sc.nextDouble();
                System.out.println("Updated!");
                return;
            }
        }
        System.out.println("Record not found!");
    }

    static void deleteStudent(Scanner sc) {
        System.out.print("Enter roll to delete: ");
        int roll = sc.nextInt();
        students.removeIf(s -> s.roll == roll);
        System.out.println("Deleted (if existed)!");
    }

    static void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (Exception e) { System.out.println("Error saving data!"); }
    }

    @SuppressWarnings("unchecked")
    static void loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (ArrayList<Student>) ois.readObject();
        } catch (Exception ignored) {}
    }
}
