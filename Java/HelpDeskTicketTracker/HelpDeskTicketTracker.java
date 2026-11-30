import java.util.ArrayList;
import java.util.Scanner;

public class HelpDeskTicketTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Ticket> tickets = new ArrayList<>();

        int nextTicketId = 1;
        boolean running = true;

        System.out.println("Welcome to the Help Desk Ticket Tracker!");

        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Create Ticket");
            System.out.println("2. View All Tickets");
            System.out.println("3. Update Ticket Status");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("Create Ticket selected.");
                    break;

                case "2":
                    System.out.println("View All Tickets selected.");
                    break;

                case "3":
                    System.out.println("Update Ticket Status selected.");
                    break;

                case "4":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1 through 4.");
            }
        }

        scanner.close();
    }
}