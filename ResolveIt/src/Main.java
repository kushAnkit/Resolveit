import dao.*;
import model.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();
        ComplaintDAO complaintDAO = new ComplaintDAO();

        System.out.println("==== Welcome to ResolveIt ====");
        System.out.print("1. Register\n2. Login\nChoose: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        if (choice == 1) {
            System.out.print("Enter username: ");
            String username = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            System.out.print("Enter email: ");
            String email = sc.nextLine();

            User user = new User(username, password, email, "user");
            if (userDAO.registerUser(user)) {
                System.out.println("✅ Registration successful! You can now log in.");
            } else {
                System.out.println("❌ Registration failed. Try again.");
            }
        }

        System.out.print("Enter username to login: ");
        String uname = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        User logged = userDAO.login(uname, pass);

        if (logged != null) {
            System.out.println("\nWelcome, " + logged.getUsername() + " (" + logged.getRole() + ")");

            if (logged.getRole().equalsIgnoreCase("admin")) {
                boolean exit = false;
                while (!exit) {
                    System.out.println("\n==== Admin Menu ====");
                    System.out.println("1. View All Complaints");
                    System.out.println("2. Update Complaint Status");
                    System.out.println("3. Logout");
                    System.out.print("Choose: ");
                    int opt = sc.nextInt();
                    sc.nextLine();

                    switch (opt) {
                        case 1:
                            List<Complaint> allComplaints = complaintDAO.getAllComplaints();
                            if (allComplaints.isEmpty()) {
                                System.out.println("No complaints found.");
                            } else {
                                System.out.println("\n--- Complaint List ---");
                                for (Complaint c : allComplaints) {
                                    System.out.println("ID: " + c.getId()
                                            + " | User ID: " + c.getUserId()
                                            + " | Category: " + c.getCategory()
                                            + " | Description: " + c.getDescription()
                                            + " | Status: " + c.getStatus());
                                }
                            }
                            break;

                        case 2:
                            System.out.print("Enter Complaint ID to update: ");
                            int cid = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter new status (Pending/In Progress/Resolved): ");
                            String newStatus = sc.nextLine();
                            if (complaintDAO.updateComplaintStatus(cid, newStatus)) {
                                System.out.println(" Status updated successfully!");
                            } else {
                                System.out.println(" Failed to update status.");
                            }
                            break;

                        case 3:
                            exit = true;
                            System.out.println("Logged out successfully.");
                            break;

                        default:
                            System.out.println("Invalid option. Try again.");
                    }
                }

            }
            else {
                boolean exit = false;
                while (!exit) {
                    System.out.println("\n==== User Menu ====");
                    System.out.println("1. Raise Complaint");
                    System.out.println("2. View My Complaints");
                    System.out.println("3. Logout");
                    System.out.print("Choose: ");
                    int ch = sc.nextInt();
                    sc.nextLine();

                    switch (ch) {
                        case 1:
                            System.out.print("Enter Category: ");
                            String cat = sc.nextLine();
                            System.out.print("Enter Description: ");
                            String desc = sc.nextLine();
                            Complaint c = new Complaint(logged.getId(), cat, desc);
                            if (complaintDAO.addComplaint(c)) {
                                System.out.println(" Complaint submitted successfully!");
                            } else {
                                System.out.println(" Error submitting complaint.");
                            }
                            break;

                        case 2:
                            List<Complaint> myComplaints = complaintDAO.getComplaintsByUser(logged.getId());
                            if (myComplaints.isEmpty()) {
                                System.out.println("You have no complaints yet.");
                            } else {
                                System.out.println("\n--- Your Complaints ---");
                                for (Complaint comp : myComplaints) {
                                    System.out.println("Category: " + comp.getCategory()
                                            + " | Description: " + comp.getDescription()
                                            + " | Status: " + comp.getStatus());
                                }
                            }
                            break;

                        case 3:
                            exit = true;
                            System.out.println("Logged out successfully.");
                            break;

                        default:
                            System.out.println("Invalid choice, try again.");
                    }
                }
            }

        } else {
            System.out.println(" Invalid username or password!");
        }

        sc.close();
    }
}
