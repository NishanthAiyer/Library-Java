[1:05 pm, 2/11/2025] G.Nishanth Aiyer: Bank operations
[1:27 pm, 2/11/2025] shereya: import java.sql.*;
import java.util.*;

public class LibraryManagementSystem {

    // Change DB credentials as needed
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    // Database connection
    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Add book
    private static void addBook(String title, String author) {
        String sql = "INSERT INTO books (title, author) VALUES (?, ?)";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.setString(2, author);
            ps.executeUpdate();
            System.out.println("✅ Book added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View all books
    private static void viewBooks() {
        String sql = "SELECT * FROM books";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n📚 Book List:");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("title") + " | " +
                                   rs.getString("author") + " | " +
                                   (rs.getBoolean("isIssued") ? "Issued" : "Available"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Issue book
    private static void issueBook(int id) {
        String checkSql = "SELECT isIssued FROM books WHERE id = ?";
        String updateSql = "UPDATE books SET isIssued = TRUE WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement check = conn.prepareStatement(checkSql);
             PreparedStatement update = conn.prepareStatement(updateSql)) {

            check.setInt(1, id);
            ResultSet rs = check.executeQuery();
            if (rs.next()) {
                if (rs.getBoolean("isIssued")) {
                    System.out.println("⚠️ Book already issued!");
                } else {
                    update.setInt(1, id);
                    update.executeUpdate();
                    System.out.println("✅ Book issued successfully!");
                }
            } else {
                System.out.println("❌ Book not found!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Return book
    private static void returnBook(int id) {
        String sql = "UPDATE books SET isIssued = FALSE WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("✅ Book returned successfully!");
            else System.out.println("❌ Book not found!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Main menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    addBook(title, author);
                    break;
                case 2:
                    viewBooks();
                    break;
                case 3:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = sc.nextInt();
                    issueBook(issueId);
                    break;
                case 4:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    returnBook(returnId);
                    break;
                case 5:
                    System.out.println("👋 Exiting... Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("⚠️ Invalid choice!");
            }
        }
    }
}
