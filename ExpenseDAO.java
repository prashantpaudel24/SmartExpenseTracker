import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ExpenseDAO {

    // Add expense
    public static void addExpense(double amount, String category, String description) {
        try {
            Connection conn = Database.connect();
            String sql = "INSERT INTO expenses(amount, category, description) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setDouble(1, amount);
            stmt.setString(2, category);
            stmt.setString(3, description);
            stmt.executeUpdate();
            System.out.println("Expense saved successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View all expenses
    public static void viewExpenses() {
        try {
            Connection conn = Database.connect();
            String sql = "SELECT * FROM expenses";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            System.out.println("\n--- Expenses ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Amount: " + rs.getDouble("amount"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Description: " + rs.getString("description"));
                System.out.println("------------------");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Calculate total expenses
    public static void totalExpenses() {
        try {
            Connection conn = Database.connect();
            String sql = "SELECT SUM(amount) AS total FROM expenses";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                double total = rs.getDouble("total");
                System.out.println("Total Expenses: " + total);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}