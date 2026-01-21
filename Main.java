import service.AuthService;
import model.User;
import exception.InvalidLoginException;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        AuthService auth = new AuthService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Username: ");
                String u = sc.next();
                System.out.print("Password: ");
                String p = sc.next();
                System.out.print("Role: ");
                String r = sc.next();

                auth.register(u, p, r);
                System.out.println("Registered successfully");
            }

            if (choice == 2) {
                try {
                    System.out.print("Username: ");
                    String u = sc.next();
                    System.out.print("Password: ");
                    String p = sc.next();

                    User user = auth.login(u, p);
                    System.out.println("Login successful! Role: " + user.getRole());

                } catch (InvalidLoginException e) {
                    System.out.println(e.getMessage());
                }
            }

            if (choice == 3) {
                break;
            }
        }
    }
}
