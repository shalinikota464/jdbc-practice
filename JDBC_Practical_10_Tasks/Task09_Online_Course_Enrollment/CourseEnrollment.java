import java.sql.*;
import java.util.Scanner;

public class CourseEnrollment {
    static final String URL = "jdbc:mysql://localhost:3306/course_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            int choice;
            do {
                System.out.println("\n1.Insert  2.Display  3.Search Email  4.Update Amount Paid  5.Delete  6.Pending Fees  7.Exit");
                System.out.print("Choice: "); choice = sc.nextInt(); sc.nextLine();

                if (choice == 1) {
                    System.out.print("Student name: "); String name = sc.nextLine();
                    System.out.print("Email: "); String email = sc.nextLine();
                    System.out.print("Course name: "); String course = sc.nextLine();
                    System.out.print("Course fee: "); double fee = sc.nextDouble();
                    System.out.print("Amount paid: "); double paid = sc.nextDouble();
                    sc.nextLine();
                    String status = paid >= fee ? "Paid" : "Pending";
                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO enrollments(student_name,email,course_name,course_fee,amount_paid,status) VALUES(?,?,?,?,?,?)");
                    ps.setString(1,name); ps.setString(2,email); ps.setString(3,course);
                    ps.setDouble(4,fee); ps.setDouble(5,paid); ps.setString(6,status);
                    System.out.println(ps.executeUpdate() > 0 ? "Enrollment inserted" : "Insert failed");
                } else if (choice == 2 || choice == 6) {
                    String sql = choice == 2 ? "SELECT * FROM enrollments" :
                        "SELECT * FROM enrollments WHERE amount_paid < course_fee";
                    ResultSet rs = con.createStatement().executeQuery(sql);
                    while (rs.next()) printEnrollment(rs);
                } else if (choice == 3) {
                    System.out.print("Email: "); String email = sc.nextLine();
                    PreparedStatement ps = con.prepareStatement("SELECT * FROM enrollments WHERE email=?");
                    ps.setString(1,email); ResultSet rs = ps.executeQuery();
                    if (rs.next()) printEnrollment(rs); else System.out.println("Enrollment not found");
                } else if (choice == 4) {
                    System.out.print("Enrollment ID: "); int id = sc.nextInt();
                    System.out.print("New amount paid: "); double paid = sc.nextDouble();
                    PreparedStatement ps = con.prepareStatement(
                        "UPDATE enrollments SET amount_paid=?, status=CASE WHEN ? >= course_fee THEN 'Paid' ELSE 'Pending' END WHERE enrollment_id=?");
                    ps.setDouble(1,paid); ps.setDouble(2,paid); ps.setInt(3,id);
                    System.out.println(ps.executeUpdate() > 0 ? "Payment updated" : "Enrollment not found");
                } else if (choice == 5) {
                    System.out.print("Enrollment ID: "); int id = sc.nextInt();
                    PreparedStatement ps = con.prepareStatement("DELETE FROM enrollments WHERE enrollment_id=?");
                    ps.setInt(1,id);
                    System.out.println(ps.executeUpdate() > 0 ? "Enrollment deleted" : "Enrollment not found");
                }
            } while (choice != 7);
            con.close();
        } catch (Exception e) { System.out.println(e); }
        sc.close();
    }

    static void printEnrollment(ResultSet rs) throws SQLException {
        System.out.println(rs.getInt("enrollment_id") + " | " + rs.getString("student_name")
            + " | " + rs.getString("email") + " | " + rs.getString("course_name")
            + " | Fee: " + rs.getDouble("course_fee") + " | Paid: " + rs.getDouble("amount_paid")
            + " | " + rs.getString("status"));
    }
}
