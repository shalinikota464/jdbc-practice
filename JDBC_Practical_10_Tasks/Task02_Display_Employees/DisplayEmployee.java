import java.sql.*;

public class DisplayEmployee {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company_db", "root", "root");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM employees");

            System.out.println("\nID\tName\t\tDesignation\tDepartment\tSalary");
            System.out.println("---------------------------------------------------------------");
            while (rs.next()) {
                System.out.println(rs.getInt("employee_id") + "\t"
                    + rs.getString("employee_name") + "\t"
                    + rs.getString("designation") + "\t"
                    + rs.getString("department") + "\t"
                    + rs.getDouble("salary"));
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
