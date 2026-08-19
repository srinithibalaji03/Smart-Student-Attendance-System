import java.util.*;

class Student {
    private int id;
    private String name;
    private int present;
    private int total;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    int getId() { return id; }
    String getName() { return name; }

    void markAttendance(boolean isPresent) {
        total++;
        if (isPresent) present++;
    }

    double percentage() {
        return total == 0 ? 0 : (present * 100.0) / total;
    }

    void display() {
        System.out.printf("%-8d %-20s %-10d %-10d %.2f%%%n",
                id, name, present, total, percentage());
    }
}

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    static Student find(int id) {
        for (Student s : students)
            if (s.getId() == id) return s;
        return null;
    }

    static void addStudent() {
        System.out.print("Enter student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (find(id) != null) {
            System.out.println("Student ID already exists.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        students.add(new Student(id, name));
        System.out.println("Student added successfully.");
    }

    static void markAttendance() {
        System.out.print("Enter student ID: ");
        int id = sc.nextInt();
        Student s = find(id);

        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter P for Present or A for Absent: ");
        char status = sc.next().toUpperCase().charAt(0);

        if (status == 'P') s.markAttendance(true);
        else if (status == 'A') s.markAttendance(false);
        else {
            System.out.println("Invalid status.");
            return;
        }

        System.out.println("Attendance updated.");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.printf("%-8s %-20s %-10s %-10s %s%n",
                "ID", "Name", "Present", "Classes", "Percentage");

        for (Student s : students) s.display();
    }

    static void searchStudent() {
        System.out.print("Enter student ID: ");
        int id = sc.nextInt();
        Student s = find(id);

        if (s == null) System.out.println("Student not found.");
        else {
            System.out.println("Student found:");
            System.out.printf("ID: %d%nName: %s%nAttendance: %.2f%%%n",
                    s.getId(), s.getName(), s.percentage());
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== SMART STUDENT ATTENDANCE SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Mark Attendance");
            System.out.println("3. View Students");
            System.out.println("4. Search Student");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> markAttendance();
                case 3 -> viewStudents();
                case 4 -> searchStudent();
                case 5 -> {
                    System.out.println("Thank you!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }
}
