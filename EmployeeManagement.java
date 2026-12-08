
import java.util.*;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<Integer, Employee> employees = new HashMap<>();

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter ID, Name, Salary: ");
            int id = sc.nextInt();
            String name = sc.next();
            double salary = sc.nextDouble();

            employees.put(id, new Employee(name, salary));
        }

        System.out.print("\nEnter employee ID to search: ");
        int searchId = sc.nextInt();

        if (employees.containsKey(searchId)) {
            Employee e = employees.get(searchId);
            System.out.println(e.name + " " + e.salary);
        } else {
            System.out.println("Employee not found");
        }

        System.out.print("\nEnter ID to update salary: ");
        int updateId = sc.nextInt();

        if (employees.containsKey(updateId)) {
            System.out.print("Enter new salary: ");
            employees.get(updateId).salary = sc.nextDouble();
            System.out.println("Salary updated");
        } else {
            System.out.println("Employee not found");
        }

        System.out.print("\nEnter ID to remove: ");
        int removeId = sc.nextInt();

        if (employees.remove(removeId) != null) {
            System.out.println("Employee removed");
        } else {
            System.out.println("Employee not found");
        }

        System.out.println("\nEmployees earning above 50000:");

        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            Employee e = entry.getValue();

            if (e.salary > 50000) {
                System.out.println(entry.getKey() + " " + e.name + " " + e.salary);
            }
        }

        sc.close();
    }
}
