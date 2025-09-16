import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    private static final String FILE_NAME = "students.dat";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = loadData(); // load saved data
        int choice;

        do {
            System.out.println("\n=== Student Grade Tracker ===");
            System.out.println("1. Add Student");
            System.out.println("2. Enter Grades for a Student");
            System.out.println("3. Show Report for All Students");
            System.out.println("4. Delete Student");
            System.out.println("5. Save Data");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    students.add(new Student(name));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students found. Add students first!");
                        break;
                    }
                    System.out.print("Enter student name: ");
                    String searchName = sc.nextLine();
                    Student found = null;
                    for (Student s : students) {
                        if (s.getName().equalsIgnoreCase(searchName)) {
                            found = s;
                            break;
                        }
                    }
                    if (found == null) {
                        System.out.println("Student not found!");
                    } else {
                        System.out.println("Enter grades for " + found.getName() + " (-1 to stop):");
                        while (true) {
                            int grade = sc.nextInt();
                            if (grade == -1) break;
                            found.addGrade(grade);
                        }
                        System.out.println("Grades added!");
                    }
                    sc.nextLine(); // clear buffer
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No students to display!");
                        break;
                    }
                    System.out.println("\n=== Report ===");
                    for (Student s : students) {
                        System.out.println("Student: " + s.getName());
                        System.out.println("Grades: " + s.getGrades());
                        if (!s.getGrades().isEmpty()) {
                            System.out.println("Average: " + s.getAverage());
                            System.out.println("Highest: " + s.getHighest());
                            System.out.println("Lowest: " + s.getLowest());
                        }
                        System.out.println("------------------");
                    }
                    break;

                case 4: // Delete a student
                    if (students.isEmpty()) {
                        System.out.println("No students found!");
                        break;
                    }
                    System.out.print("Enter the name of the student to delete: ");
                    String delName = sc.nextLine();
                    Student toDelete = null;
                    for (Student s : students) {
                        if (s.getName().equalsIgnoreCase(delName)) {
                            toDelete = s;
                            break;
                        }
                    }
                    if (toDelete == null) {
                        System.out.println("Student not found!");
                    } else {
                        students.remove(toDelete);
                        System.out.println("Student " + delName + " deleted successfully!");
                    }
                    break;

                case 5:
                    saveData(students);
                    System.out.println("Data saved successfully!");
                    break;

                case 6:
                    saveData(students); // auto save on exit
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }

    // Save student list to file
    private static void saveData(ArrayList<Student> students) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load student list from file
    private static ArrayList<Student> loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<Student>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}