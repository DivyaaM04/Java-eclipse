package Student;
import java.sql.*;
import java.util.Scanner;

public class StudentApp {

    // Corrected MySQL URL
    static final String URL =
    "jdbc:mysql://localhost:3306/student_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    static final String USER = "root"; 
    static final String PASS = "";  // If password irundha add pannunga

    static Scanner sc = new Scanner(System.in);
    static Connection conn;
    static String loggedUser;

    public static void main(String[] args) {

        try {
            // Connect to MySQL
            conn = DriverManager.getConnection(URL, USER, PASS);

            if (login()) 
                menu();

        } catch (Exception e) {
            System.out.println("Connection Error: " + e.getMessage());
        }
    }

    // ------------------ LOGIN ------------------
    public static boolean login() throws Exception {

        System.out.print("Enter username: ");
        String user = sc.nextLine();

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, user);
        ps.setString(2, pass);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            loggedUser = user;
            System.out.println("\nLogin successful! Welcome " + loggedUser);
            return true;
        } else {
            System.out.println("Invalid credentials.");
            return false;
        }
    }

    // ------------------ MENU ------------------
    public static void menu() throws Exception {

        while (true) {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Update Marks");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student");
            System.out.println("5. View All Students");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();  // FIXED — nextInt() bug

            switch (choice) {
                case 1: addStudent(); break;
                case 2: updateMarks(); break;
                case 3: deleteStudent(); break;
                case 4: searchStudent(); break;
                case 5: viewAll(); break;
                case 6: System.out.println("Thank you!"); return;
                default: System.out.println("Invalid option!");
            }
        }
    }

    // ------------------ ADD STUDENT ------------------
    public static void addStudent() throws Exception {

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        String sql = "INSERT INTO students VALUES(?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, roll);
        ps.setString(2, name);
        ps.setString(3, dept);
        ps.setDouble(4, marks);

        ps.executeUpdate();
        System.out.println("Student added successfully!");
    }

    // ------------------ UPDATE MARKS ------------------
    public static void updateMarks() throws Exception {

        System.out.print("Enter Roll No to update: ");
        int roll = sc.nextInt();

        System.out.print("Enter new marks: ");
        double marks = sc.nextDouble();

        String sql = "UPDATE students SET marks = ? WHERE roll = ?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setDouble(1, marks);
        ps.setInt(2, roll);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Marks updated!");
        else
            System.out.println("Student not found.");
    }

    // ------------------ DELETE STUDENT ------------------
    public static void deleteStudent() throws Exception {

        System.out.print("Enter Roll No to delete: ");
        int roll = sc.nextInt();

        String sql = "DELETE FROM students WHERE roll = ?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, roll);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Student deleted!");
        else
            System.out.println("Student not found.");
    }

    // ------------------ SEARCH STUDENT ------------------
    public static void searchStudent() throws Exception {

        System.out.print("Enter Roll No to search: ");
        int roll = sc.nextInt();

        String sql = "SELECT * FROM students WHERE roll = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, roll);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("\n---- STUDENT FOUND ----");
            System.out.println("Roll   : " + rs.getInt("roll"));
            System.out.println("Name   : " + rs.getString("name"));
            System.out.println("Dept   : " + rs.getString("dept"));
            System.out.println("Marks  : " + rs.getDouble("marks"));
        } else {
            System.out.println("Student not found.");
        }
    }

    // ------------------ VIEW ALL ------------------
    public static void viewAll() throws Exception {

        String sql = "SELECT * FROM students";
        PreparedStatement ps = conn.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n---- ALL STUDENTS ----");

        while (rs.next()) {
            System.out.println(
                rs.getInt("roll") + " | " +
                rs.getString("name") + " | " +
                rs.getString("dept") + " | " +
                rs.getDouble("marks")
            );
        }
    }
}
