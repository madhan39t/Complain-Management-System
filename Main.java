import java.util.*;

class User {
    String username, password;

    User(String u, String p) {
        username = u;
        password = p;
    }
}

class Complaint {
    int id;
    String user, title, desc, status;

    Complaint(int id, String user, String title, String desc) {
        this.id = id;
        this.user = user;
        this.title = title;
        this.desc = desc;
        status = "Pending";
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Complaint> complaints = new ArrayList<>();
    static String currentUser = "";
    static int id = 1001;

    static void registerUser() {
        try {
            System.out.print("Username: ");
            String u = sc.next();

            for (User x : users)
                if (x.username.equals(u))
                    throw new Exception("User already exists!");

            System.out.print("Password: ");
            String p = sc.next();

            users.add(new User(u, p));
            System.out.println("Registration successful!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static void loginUser() {
        try {
            System.out.print("Username: ");
            String u = sc.next();

            System.out.print("Password: ");
            String p = sc.next();

            for (User x : users) {
                if (x.username.equals(u) && x.password.equals(p)) {
                    currentUser = u;
                    System.out.println("Login successful!");
                    return;
                }
            }

            throw new Exception("Invalid credentials!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static void submitComplaint() {
        try {

            if (currentUser.equals(""))
                throw new Exception("Please login first!");

            sc.nextLine();

            System.out.print("Complaint Title: ");
            String title = sc.nextLine();

            System.out.print("Description: ");
            String desc = sc.nextLine();

            complaints.add(new Complaint(id++, currentUser, title, desc));

            System.out.println("Complaint submitted successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static void viewMyComplaints() {
        try {

            if (currentUser.equals(""))
                throw new Exception("Please login first!");

            boolean found = false;

            for (Complaint c : complaints) {

                if (c.user.equals(currentUser)) {

                    found = true;

                    System.out.println("\nID      : " + c.id);
                    System.out.println("Title   : " + c.title);
                    System.out.println("Desc    : " + c.desc);
                    System.out.println("Status  : " + c.status);
                }
            }

            if (!found)
                throw new Exception("No complaints found!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static void adminPanel() {

        try {

            System.out.print("Admin Username: ");
            String u = sc.next();

            System.out.print("Admin Password: ");
            String p = sc.next();

            if (!u.equals("admin") || !p.equals("admin123"))
                throw new Exception("Invalid admin login!");

            while (true) {

                System.out.println("\n----- ADMIN PANEL -----");
                System.out.println("1. View All Complaints");
                System.out.println("2. Update Status");
                System.out.println("3. Back");
                System.out.print("Choice: ");

                int ch = sc.nextInt();

                if (ch == 1) {

                    if (complaints.isEmpty())
                        System.out.println("No complaints available.");

                    for (Complaint c : complaints) {

                        System.out.println("\nID: " + c.id);
                        System.out.println("User: " + c.user);
                        System.out.println("Title: " + c.title);
                        System.out.println("Description: " + c.desc);
                        System.out.println("Status: " + c.status);
                    }

                } else if (ch == 2) {

                    System.out.print("Complaint ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();

                    boolean found = false;

                    for (Complaint c : complaints) {

                        if (c.id == cid) {

                            System.out.print("New Status: ");
                            c.status = sc.nextLine();

                            System.out.println("Status updated!");
                            found = true;
                        }
                    }

                    if (!found)
                        throw new Exception("Complaint not found!");

                } else if (ch == 3) {
                    return;
                } else {
                    System.out.println("Invalid choice!");
                }
            }

        } catch (InputMismatchException e) {
            System.out.println("Numbers only!");
            sc.nextLine();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {

        while (true) {

            try {

                System.out.println("\n===== COMPLAINT MANAGEMENT SYSTEM =====");
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Submit Complaint");
                System.out.println("4. View My Complaints");
                System.out.println("5. Admin Panel");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        registerUser();
                        break;

                    case 2:
                        loginUser();
                        break;

                    case 3:
                        submitComplaint();
                        break;

                    case 4:
                        viewMyComplaints();
                        break;

                    case 5:
                        adminPanel();
                        break;

                    case 6:
                        System.out.println("Thank you!");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Please enter numbers only!");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}