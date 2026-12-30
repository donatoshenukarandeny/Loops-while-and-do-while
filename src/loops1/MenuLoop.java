package loops1;

import java.util.Scanner;

public class MenuLoop {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = -1;

        do {
            System.out.println("1. View details");
            System.out.println("2. Status : View");
            System.out.println("0. Goodbye");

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
