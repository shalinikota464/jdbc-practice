import java.sql.*;
import java.util.Scanner;

public class VehicleServiceManagement {
    static final String URL = "jdbc:mysql://localhost:3306/vehicle_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            int choice;
            do {
                System.out.println("\n1.Register Service  2.Display  3.Search Vehicle  4.Update Status  5.Update Charge  6.Delete Completed  7.Exit");
                System.out.print("Choice: "); choice = sc.nextInt(); sc.nextLine();

                if (choice == 1) {
                    System.out.print("Customer name: "); String customer = sc.nextLine();
                    System.out.print("Vehicle number: "); String number = sc.nextLine();
                    System.out.print("Vehicle model: "); String model = sc.nextLine();
                    System.out.print("Service type: "); String type = sc.nextLine();
                    System.out.print("Service charge: "); double charge = sc.nextDouble(); sc.nextLine();
                    System.out.print("Service status: "); String status = sc.nextLine();
                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO vehicle_services(customer_name,vehicle_number,vehicle_model,service_type,service_charge,service_status) VALUES(?,?,?,?,?,?)");
                    ps.setString(1,customer); ps.setString(2,number); ps.setString(3,model);
                    ps.setString(4,type); ps.setDouble(5,charge); ps.setString(6,status);
                    System.out.println(ps.executeUpdate() > 0 ? "Service registered" : "Registration failed");
                } else if (choice == 2) {
                    ResultSet rs = con.createStatement().executeQuery("SELECT * FROM vehicle_services");
                    while (rs.next()) printService(rs);
                } else if (choice == 3) {
                    System.out.print("Vehicle number: "); String number = sc.nextLine();
                    PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM vehicle_services WHERE vehicle_number=?");
                    ps.setString(1,number); ResultSet rs = ps.executeQuery();
                    if (rs.next()) printService(rs); else System.out.println("Vehicle service record not found");
                } else if (choice == 4 || choice == 5) {
                    System.out.print("Service ID: "); int id = sc.nextInt(); sc.nextLine();
                    String sql;
                    PreparedStatement ps;
                    if (choice == 4) {
                        System.out.print("New service status: "); String status = sc.nextLine();
                        sql = "UPDATE vehicle_services SET service_status=? WHERE service_id=?";
                        ps = con.prepareStatement(sql); ps.setString(1,status); ps.setInt(2,id);
                    } else {
                        System.out.print("New service charge: "); double charge = sc.nextDouble();
                        sql = "UPDATE vehicle_services SET service_charge=? WHERE service_id=?";
                        ps = con.prepareStatement(sql); ps.setDouble(1,charge); ps.setInt(2,id);
                    }
                    System.out.println(ps.executeUpdate() > 0 ? "Service record updated" : "Service record not found");
                } else if (choice == 6) {
                    PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM vehicle_services WHERE service_status=?");
                    ps.setString(1,"Completed");
                    System.out.println("Deleted records: " + ps.executeUpdate());
                }
            } while (choice != 7);
            con.close();
        } catch (Exception e) { System.out.println(e); }
        sc.close();
    }

    static void printService(ResultSet rs) throws SQLException {
        System.out.println(rs.getInt("service_id") + " | " + rs.getString("customer_name")
            + " | " + rs.getString("vehicle_number") + " | " + rs.getString("vehicle_model")
            + " | " + rs.getString("service_type") + " | " + rs.getDouble("service_charge")
            + " | " + rs.getString("service_status"));
    }
}
