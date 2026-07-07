import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Add Student
    public void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Course: ");
        String course = sc.nextLine();

        students.add(new Student(id, name, age, course));

        System.out.println("Student added successfully!");
    }

    // View Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n===== Student List =====");

        for (Student student : students) {
            student.displayStudent();
        }
    }

    // Search Student
    public void searchStudent() {

        System.out.print("Enter Student ID to Search: ");
        int id = sc.nextInt();

        for (Student student : students) {

            if (student.getStudentId() == id) {

                System.out.println("Student Found:");
                student.displayStudent();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Update Student
    public void updateStudent() {

        System.out.print("Enter Student ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student student : students) {

            if (student.getStudentId() == id) {

                System.out.print("Enter New Name: ");
                student.setName(sc.nextLine());

                System.out.print("Enter New Age: ");
                student.setAge(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter New Course: ");
                student.setCourse(sc.nextLine());

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Delete Student
    public void deleteStudent() {

        System.out.print("Enter Student ID to Delete: ");
        int id = sc.nextInt();

        for (Student student : students) {

            if (student.getStudentId() == id) {

                students.remove(student);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }
}