import java.util.Scanner;

public class StudentManagement {
   private Student[] students = new Student[100];
   private int count = 0;
   private Scanner sc;

   public StudentManagement() {
      this.sc = new Scanner(System.in);
   }

   public void addStudent() {
      System.out.print("Enter Student ID: ");
      int var1 = this.sc.nextInt();
      this.sc.nextLine();
      System.out.print("Enter Student Name: ");
      String var2 = this.sc.nextLine();
      System.out.print("Enter Student Age: ");
      int var3 = this.sc.nextInt();
      this.sc.nextLine();
      System.out.print("Enter Student Course: ");
      String var4 = this.sc.nextLine();
      this.students[this.count] = new Student(var1, var2, var3, var4);
      this.count++;
      System.out.println("Student added successfully!");
   }

   public void viewStudents() {
      if (this.count == 0) {
         System.out.println("No students available.");
      } 
      else {
         System.out.println("\n===== Student List =====");

         for(int var1 = 0; var1 < this.count; var1++) {
            this.students[var1].displayStudent();
         }

      }
   }

   public void searchStudent() {
      System.out.print("Enter Student ID to Search: ");
      int var1 = this.sc.nextInt();

      for(int var2 = 0; var2 < this.count; var2++) {
         if (this.students[var2].getStudentId() == var1) {
            System.out.println("Student Found:");
            this.students[var2].displayStudent();
            return;
         }
      }

      System.out.println("Student not found.");
   }

   public void updateStudent() {
      System.out.print("Enter Student ID to Update: ");
      int var1 = this.sc.nextInt();
      this.sc.nextLine();

      for(int var2 = 0; var2 < this.count; var2++) {
         if (this.students[var2].getStudentId() == var1) {
            System.out.print("Enter New Name: ");
            this.students[var2].setName(this.sc.nextLine());
            System.out.print("Enter New Age: ");
            this.students[var2].setAge(this.sc.nextInt());
            this.sc.nextLine();
            System.out.print("Enter New Course: ");
            this.students[var2].setCourse(this.sc.nextLine());
            System.out.println("Student updated successfully!");
            return;
         }
      }

      System.out.println("Student not found.");
   }

   public void deleteStudent() {
      System.out.print("Enter Student ID to Delete: ");
      int var1 = this.sc.nextInt();

      for(int var2 = 0; var2 < this.count; var2++) {
         if (this.students[var2].getStudentId() == var1) {
            for(int var3 = var2; var3 < this.count - 1; var3++) {
               this.students[var3] = this.students[var3 + 1];
            }

            this.students[this.count - 1] = null;
            this.count--;
            System.out.println("Student deleted successfully!");
            return;
         }
      }

      System.out.println("Student not found.");
   }
}
