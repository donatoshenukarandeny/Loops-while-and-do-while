package loops1;

import java.awt.Choice;
import java.util.Scanner;

public class Loops1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = -1;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. View");
            System.out.println("2. Status");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            if (input.hasNextInt()) {
                choice = input.nextInt();

                if (choice == 1) {
                    System.out.println("Viewing details...");
                } else if (choice == 2) {
                    System.out.println("Status: Active");
                } else if (choice == 0) {
                    System.out.println("Goodbye!");
                } else {
                    System.out.println("Invalid option. Try again.");
                }
            } else {
                String invalidToken = input.next();
                System.out.println("Invalid input '" + invalidToken + "'. Please enter a number.");
            }
        } while (choice != 0);

        input.close();
    }
}
