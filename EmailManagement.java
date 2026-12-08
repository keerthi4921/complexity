
import java.util.*;

public class EmailManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<String> emails = new HashSet<>();

        System.out.print("Enter number of emails: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter email: ");
            String email = sc.next();

            emails.add(email);
        }

        System.out.println("\nUnique Emails:");
        System.out.println(emails);

        System.out.print("\nEnter email to search: ");
        String search = sc.next();

        if (emails.contains(search)) {
            System.out.println("Email found");
        } else {
            System.out.println("Email not found");
        }

        System.out.print("\nEnter email to remove: ");
        String remove = sc.next();

        if (emails.remove(remove)) {
            System.out.println("Email removed");
        } else {
            System.out.println("Email not found");
        }

        System.out.println("\nFinal Email List:");
        for (String email : emails) {
            System.out.println(email);
        }

        sc.close();
    }
}
