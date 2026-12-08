
import java.util.*;

public class Examination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> participants = new HashSet<>();

        System.out.print("Enter number of registrations: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student ID: ");
            int id = sc.nextInt();

            if (participants.add(id)) {
                System.out.println("Registration successful");
            } else {
                System.out.println("Already registered");
            }
        }

        System.out.print("\nEnter ID to check: ");
        int searchId = sc.nextInt();

        if (participants.contains(searchId)) {
            System.out.println("Student is registered");
        } else {
            System.out.println("Student is not registered");
        }

        System.out.print("\nEnter ID to cancel registration: ");
        int cancelId = sc.nextInt();

        if (participants.remove(cancelId)) {
            System.out.println("Registration cancelled");
        } else {
            System.out.println("Student ID not found");
        }

        System.out.println("\nTotal Participants: " + participants.size());

        sc.close();
    }
}
