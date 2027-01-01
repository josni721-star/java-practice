import java.util.ArrayList;
import java.util.Scanner;

class Student {
  int id;
  String name;
  int marks;

  Student(int id, String name, int marks) {
    this.id =id;
    this.name = name;
    this. marks = marks;
  }
  void display() {
    System.out.println("ID: " + id + " | Name: " + name + " | Marks: " + marks);
  }
}

public class StudentManagement {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Student> students = new ArrayList<>();

    while (true) {
      System.out.println("\n1. Add Student");
      System.out.println("2. View Student");
      System.out.println("3. Search Student");
      System.out.println("4. Delete Student");
      System.out.println("5. Exit");
      System.out.print("Enter choice: ");
      int choice = sc.nextInt();

      if (choice == 1) {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();
        students.add(new Student(id, name, marks));
        System.out.println("Student Added!");
      } else if (choice == 2) {
        if (students.isEmpty()) {
          System.outprintln("No students found");
        } else {
          for (Student s : students) {
            s.display();
          }
        }
      } else if (choice == 3) {
        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();
        boolean found = false;
        for (Student s : students) {
          if (s.id == id) {
            s.display();
            found = true;
          }
        }
        if (!found) System.out.println("Stuent not found");
      } else if (choice == 4) {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();
        students.removeIf(s -> s.id == id);
        System.out.println("Deleted if present");
      } else if (choice == 5) {
        System.out.println("Bye!");
        break;
      } else {
        System.out.println("Wrong choice");
      }
    }
    sc.close();
  }
}
