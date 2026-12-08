
import java.util.*;

class Student {
    int id;
    String name;
    String department;
    double marks;

    Student(int id, String name, String department, double marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    void display() {
        System.out.println(id + " " + name + " " + department + " " + marks);
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter ID, Name, Department, Marks: ");
            int id = sc.nextInt();
            String name = sc.next();
            String dept = sc.next();
            double marks = sc.nextDouble();

            students.add(new Student(id, name, dept, marks));
        }

        System.out.println("\nAll Students:");
        for (Student s : students) {
            s.display();
        }

        System.out.print("\nEnter ID to search: ");
        int searchId = sc.nextInt();
        boolean found = false;

        for (Student s : students) {
            if (s.id == searchId) {
                s.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found");
        }

        System.out.print("\nEnter ID to update marks: ");
        int updateId = sc.nextInt();

        found = false;
        for (Student s : students) {
            if (s.id == updateId) {
                System.out.print("Enter new marks: ");
                s.marks = sc.nextDouble();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found");
        }

        System.out.print("\nEnter ID to delete: ");
        int deleteId = sc.nextInt();

        found = false;
        Iterator<Student> it = students.iterator();

        while (it.hasNext()) {
            Student s = it.next();
            if (s.id == deleteId) {
                it.remove();
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Student deleted");
        } else {
            System.out.println("Student not found");
        }

        System.out.println("\nStudents scoring above 80:");
        for (Student s : students) {
            if (s.marks > 80) {
                s.display();
            }
        }

        sc.close();
    }
}
