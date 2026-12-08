import java.sql.*;
import java.util.Scanner;

public class StudentInsert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db", "root", "root");

            String sql = "INSERT INTO students(student_name,email,department,marks) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            for (int i = 1; i <= 5; i++) {
                System.out.println("\nEnter details of student " + i);
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Department: ");
                String department = sc.nextLine();
                System.out.print("Marks: ");
                double marks = sc.nextDouble();
                sc.nextLine();

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, department);
                ps.setDouble(4, marks);

                int result = ps.executeUpdate();
                System.out.println(result > 0 ? "Student inserted successfully" : "Insertion failed");
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}
