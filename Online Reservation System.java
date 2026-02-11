import java.util.Scanner;

class OnlineReservationSystem {

    static Scanner sc = new Scanner(System.in);
    static String pnr = "123456";
    static boolean isBooked = false;

    // Login Module
    static void login() {
        String userId, password;

        System.out.print("Enter Login ID: ");
        userId = sc.nextLine();

        System.out.print("Enter Password: ");
        password = sc.nextLine();

        if (userId.equals("admin") && password.equals("admin123")) {
            System.out.println("\nLogin Successful!\n");
            menu();
        } else {
            System.out.println("\nInvalid Login ID or Password!");
        }
    }

    // Main Menu
    static void menu() {
        int choice;
        System.out.println("----- Online Reservation System -----");
        System.out.println("1. Reservation");
        System.out.println("2. Cancellation");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        switch (choice) {
            case 1:
                reservation();
                break;
            case 2:
                cancellation();
                break;
            case 3:
                System.out.println("Thank you for using the system!");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    // Reservation Module
    static void reservation() {
        sc.nextLine(); // clear buffer

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Train Number: ");
        int trainNo = sc.nextInt();
        sc.nextLine();

        String trainName = "Express Train";
        System.out.println("Train Name: " + trainName);

        System.out.print("Enter Class Type: ");
        String classType = sc.nextLine();

        System.out.print("Enter Date of Journey: ");
        String date = sc.nextLine();

        System.out.print("From: ");
        String from = sc.nextLine();

        System.out.print("To: ");
        String to = sc.nextLine();

        isBooked = true;

        System.out.println("\nReservation Successful!");
        System.out.println("PNR Number: " + pnr);
        menu();
    }

    // Cancellation Module
    static void cancellation() {
        sc.nextLine();

        if (!isBooked) {
            System.out.println("No reservation found!");
            menu();
            return;
        }

        System.out.print("Enter PNR Number: ");
        String enteredPNR = sc.nextLine();

        if (enteredPNR.equals(pnr)) {
            System.out.println("\nReservation Details Found");
            System.out.println("PNR: " + pnr);
            System.out.print("Confirm Cancellation (yes/no): ");
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("yes")) {
                isBooked = false;
                System.out.println("Ticket Cancelled Successfully!");
            } else {
                System.out.println("Cancellation Aborted.");
            }
        } else {
            System.out.println("Invalid PNR Number!");
        }
        menu();
    }

    // Main Method
    public static void main(String[] args) {
        login();
    }
}