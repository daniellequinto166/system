package main;

import config.config;
import java.util.*;

public class main{

    // ===================== PET OWNER METHODS =====================
    public static void viewPetOwners(config db) {
        String qry = "SELECT * FROM PetOwner";
        String[] headers = {"Pet Owner ID", "Name", "Email", "Phone Number", "Password"};
        String[] columns = {"pet_owner_id", "name", "email", "phone_number", "password"};
        db.viewRecords(qry, headers, columns);
    }

    public static void addPetOwner(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Pet Owner Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Phone Number: ");
        String phone = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        String sql = "INSERT INTO PetOwner(name, email, phone_number, password) VALUES (?, ?, ?, ?)";
        db.addRecord(sql, name, email, phone, pass);
        System.out.println("✅ Pet Owner registered successfully!");
    }

    public static void updatePetOwner(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Pet Owner ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter New Name: ");
        String name = sc.nextLine();
        System.out.print("Enter New Email: ");
        String email = sc.nextLine();
        System.out.print("Enter New Phone Number: ");
        String phone = sc.nextLine();
        System.out.print("Enter New Password: ");
        String pass = sc.nextLine();

        String sql = "UPDATE PetOwner SET name = ?, email = ?, phone_number = ?, password = ? WHERE pet_owner_id = ?";
        db.updateRecord(sql, name, email, phone, pass, id);
        System.out.println("✅ Pet Owner updated successfully!");
    }

    public static void deletePetOwner(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Pet Owner ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM PetOwner WHERE pet_owner_id = ?";
        db.deleteRecord(sql, id);
        System.out.println("✅ Pet Owner deleted successfully!");
    }

    // ===================== PET METHODS =====================
    public static void viewPets(config db) {
        String qry = "SELECT * FROM Pet";
        String[] headers = {"Pet ID", "Name", "Species", "Breed", "Date of Death", "Pet Owner ID"};
        String[] columns = {"pet_id", "name", "species", "breed", "date_of_death", "pet_owner_id"};
        db.viewRecords(qry, headers, columns);
    }

    public static void addPet(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Pet Name: ");
        String petName = sc.nextLine();
        System.out.print("Species: ");
        String species = sc.nextLine();
        System.out.print("Breed: ");
        String breed = sc.nextLine();
        System.out.print("Date of Death (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Enter Pet Owner ID: ");
        int ownerId = Integer.parseInt(sc.nextLine());

        String sql = "INSERT INTO Pet(name, species, breed, date_of_death, pet_owner_id) VALUES (?, ?, ?, ?, ?)";
        db.addRecord(sql, petName, species, breed, date, ownerId);
        System.out.println("✅ Pet added successfully!");
    }

    public static void updatePet(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Pet ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("New Name: ");
        String name = sc.nextLine();
        System.out.print("New Species: ");
        String species = sc.nextLine();
        System.out.print("New Breed: ");
        String breed = sc.nextLine();
        System.out.print("New Date of Death (YYYY-MM-DD): ");
        String date = sc.nextLine();

        String sql = "UPDATE Pet SET name = ?, species = ?, breed = ?, date_of_death = ? WHERE pet_id = ?";
        db.updateRecord(sql, name, species, breed, date, id);
        System.out.println("✅ Pet updated successfully!");
    }

    public static void deletePet(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Pet ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM Pet WHERE pet_id = ?";
        db.deleteRecord(sql, id);
        System.out.println("✅ Pet deleted successfully!");
    }

    // ===================== USER METHODS =====================
    public static void viewUsers(config db) {
        String qry = "SELECT * FROM tbl_user";
        String[] headers = {"User ID", "Username", "Name", "Role", "Status"};
        String[] columns = {"user_id", "username", "name", "user_role", "status"};
        db.viewRecords(qry, headers, columns);
    }

    // ===================== ADD USER WITH ADMIN APPROVAL =====================
    public static void addUser(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Username: ");
        String uname = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();
        System.out.print("Full Name: ");
        String name = sc.nextLine();

        String role;
        while (true) {
            System.out.print("Select Role (Super Admin / Admin / Client): ");
            role = sc.nextLine();
            if (role.equalsIgnoreCase("Super Admin") || role.equalsIgnoreCase("Admin") || role.equalsIgnoreCase("Client")) {
                break;
            }
            System.out.println("❌ Invalid role. Try again!");
        }

        if (role.equalsIgnoreCase("Client")) {
            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            System.out.print("Enter Phone Number: ");
            String phone = sc.nextLine();
            String sql = "INSERT INTO PetOwner(name, email, phone_number, password) VALUES (?, ?, ?, ?)";
            db.addRecord(sql, name, email, phone, pass);
            System.out.println("✅ Client (Pet Owner) registered successfully!");
        } else {
            String status = role.equalsIgnoreCase("Admin") ? "Pending" : "Approved";
            String sql = "INSERT INTO tbl_user (username, password, name, user_role, status) VALUES (?, ?, ?, ?, ?)";
            db.addRecord(sql, uname, pass, name, role, status);
            System.out.println("✅ " + role + " registered successfully! Status: " + status);
        }
    }

    // ===================== SUPER ADMIN APPROVE ADMIN =====================
    public static void approveAdminMenu(config db) {
        Scanner sc = new Scanner(System.in);
        List<Map<String, Object>> pendingAdmins = db.fetchRecords(
            "SELECT * FROM tbl_user WHERE user_role = 'Admin' AND status = 'Pending'"
        );

        if (pendingAdmins.isEmpty()) {
            System.out.println("✅ No pending Admins to approve.");
            return;
        }

        System.out.println("\n=== PENDING ADMINS ===");
        for (Map<String, Object> admin : pendingAdmins) {
            System.out.println("ID: " + admin.get("user_id") +
                               " | Username: " + admin.get("username") +
                               " | Name: " + admin.get("name"));
        }

        System.out.print("Enter Admin ID to approve: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "UPDATE tbl_user SET status = 'Approved' WHERE user_id = ?";
        db.updateRecord(sql, id);
        System.out.println("✅ Admin approved successfully!");
    }

    // ===================== LOGIN =====================
    public static void loginMenu(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nUsername: ");
        String uname = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        List<Map<String, Object>> result = db.fetchRecords(
            "SELECT * FROM tbl_user WHERE username = ? AND password = ?", uname, pass);

        if (result.isEmpty()) {
            System.out.println("❌ Invalid credentials!");
            return;
        }

        String role = result.get(0).get("user_role").toString();
        String status = result.get(0).get("status").toString();

        if (role.equalsIgnoreCase("Admin") && status.equalsIgnoreCase("Pending")) {
            System.out.println("❌ Admin account is still pending approval by Super Admin!");
            return;
        }

        System.out.println("✅ Login successful! Role: " + role);

        if (role.equalsIgnoreCase("Super Admin")) superAdminMenu(db);
        else if (role.equalsIgnoreCase("Admin")) adminMenu(db);
        else System.out.println("❌ Unauthorized role!");
    }

    // ===================== MENUS =====================
    public static void superAdminMenu(config db) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=== SUPER ADMIN MENU ===");
            System.out.println("1. Approve Admins");
            System.out.println("2. Manage Users");
            System.out.println("3. Manage Pet Owners");
            System.out.println("4. Manage Pets");
            System.out.println("5. Logout");
            System.out.print("Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: approveAdminMenu(db); break;
                case 2: userCRUDMenu(db); break;
                case 3: petOwnerCRUDMenu(db); break;
                case 4: petCRUDMenu(db); break;
                case 5: System.out.println("👋 Logging out..."); break;
                default: System.out.println("❌ Invalid choice!");
            }
        } while (choice != 5);
    }

    public static void adminMenu(config db) {
        System.out.println("🛠 Admin menu (You can expand this later)");
    }

    public static void userCRUDMenu(config db) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=== USER MANAGEMENT ===");
            System.out.println("1. Add User");
            System.out.println("2. View Users");
            System.out.println("3. Back");
            System.out.print("Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addUser(db); break;
                case 2: viewUsers(db); break;
                case 3: break;
                default: System.out.println("❌ Invalid choice!");
            }
        } while (choice != 3);
    }

    public static void petOwnerCRUDMenu(config db) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=== PET OWNER MANAGEMENT ===");
            System.out.println("1. Add Pet Owner");
            System.out.println("2. View Pet Owners");
            System.out.println("3. Update Pet Owner");
            System.out.println("4. Delete Pet Owner");
            System.out.println("5. Back");
            System.out.print("Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addPetOwner(db); break;
                case 2: viewPetOwners(db); break;
                case 3: updatePetOwner(db); break;
                case 4: deletePetOwner(db); break;
                case 5: break;
                default: System.out.println("❌ Invalid choice!");
            }
        } while (choice != 5);
    }

    public static void petCRUDMenu(config db) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=== PET MANAGEMENT ===");
            System.out.println("1. Add Pet");
            System.out.println("2. View Pets");
            System.out.println("3. Update Pet");
            System.out.println("4. Delete Pet");
            System.out.println("5. Back");
            System.out.print("Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addPet(db); break;
                case 2: viewPets(db); break;
                case 3: updatePet(db); break;
                case 4: deletePet(db); break;
                case 5: break;
                default: System.out.println("❌ Invalid choice!");
            }
        } while (choice != 5);
    }

    // ===================== MAIN =====================
    public static void main(String[] args) {
        config db = new config();
        db.connectDB();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Login");
            System.out.println("2. Register (Super Admin / Admin / Client)");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: loginMenu(db); break;
                case 2: addUser(db); break;
                case 3: System.out.println("👋 Exiting system..."); break;
                default: System.out.println("❌ Invalid choice!");
            }
        } while (choice != 3);
    }
}
