
import java.util.*;

public class StudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String, Integer> students = new HashMap<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name and marks: ");
            String name = sc.next();
            int marks = sc.nextInt();

            students.put(name, marks);
        }

        System.out.print("\nEnter student name to search: ");
        String search = sc.next();

        if (students.containsKey(search)) {
            System.out.println("Marks: " + students.get(search));
        } else {
            System.out.println("Student not found");
        }

        System.out.print("\nEnter student name to update marks: ");
        String update = sc.next();

        if (students.containsKey(update)) {
            System.out.print("Enter new marks: ");
            int newMarks = sc.nextInt();

            students.put(update, newMarks);
            System.out.println("Marks updated");
        } else {
            System.out.println("Student not found");
        }

        int highest = -1;
        String topper = "";
        int total = 0;

        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            int marks = entry.getValue();

            total += marks;

            if (marks > highest) {
                highest = marks;
                topper = entry.getKey();
            }
        }

        System.out.println("\nHighest Marks: " + highest);
        System.out.println("Topper: " + topper);

        double average = (double) total / students.size();

        System.out.println("Average Marks: " + average);

        System.out.println("\nStudents who passed:");

        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            if (entry.getValue() >= 35) {
                System.out.println(entry.getKey() + " " + entry.getValue());
            }
        }

        sc.close();
    }
}
