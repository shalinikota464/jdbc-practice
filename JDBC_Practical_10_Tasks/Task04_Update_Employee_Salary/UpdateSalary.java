import java.sql.*;
import java.util.Scanner;

public class UpdateSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company_db", "root", "root");

            System.out.print("Enter employee ID: ");
            int id = sc.nextInt();
            System.out.print("Enter new salary: ");
            double salary = sc.nextDouble();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE employees SET salary=? WHERE employee_id=?");
            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            System.out.println("Affected rows: " + rows);
            System.out.println(rows > 0 ? "Salary updated successfully" : "Employee not found");
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}
