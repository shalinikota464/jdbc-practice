import java.sql.*;
import java.util.Scanner;

public class DeleteProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/inventory_db", "root", "root");

            System.out.print("Enter product ID to delete: ");
            int id = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM products WHERE product_id=?");
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            System.out.println("Affected rows: " + rows);
            System.out.println(rows > 0 ? "Product deleted successfully" : "Product not found");

            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM products");
            System.out.println("\nRemaining products:");
            while (rs.next()) {
                System.out.println(rs.getInt("product_id") + " | "
                    + rs.getString("product_name") + " | "
                    + rs.getString("category") + " | "
                    + rs.getDouble("price") + " | "
                    + rs.getInt("quantity"));
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}
