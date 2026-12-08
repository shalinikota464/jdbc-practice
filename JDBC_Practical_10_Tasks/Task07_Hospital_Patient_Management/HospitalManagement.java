import java.sql.*;
import java.util.Scanner;

public class HospitalManagement {
    static final String URL = "jdbc:mysql://localhost:3306/hospital_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            int choice;
            do {
                System.out.println("\n1.Register  2.Display  3.Search ID  4.Update Doctor/Fee  5.Delete  6.Search Doctor  7.Exit");
                System.out.print("Choice: ");
                choice = sc.nextInt(); sc.nextLine();

                if (choice == 1) {
                    System.out.print("Patient name: "); String name = sc.nextLine();
                    System.out.print("Age: "); int age = sc.nextInt(); sc.nextLine();
                    System.out.print("Disease: "); String disease = sc.nextLine();
                    System.out.print("Doctor name: "); String doctor = sc.nextLine();
                    System.out.print("Consultation fee: "); double fee = sc.nextDouble();
                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO patients(patient_name,age,disease,doctor_name,consultation_fee) VALUES(?,?,?,?,?)");
                    ps.setString(1,name); ps.setInt(2,age); ps.setString(3,disease);
                    ps.setString(4,doctor); ps.setDouble(5,fee);
                    System.out.println(ps.executeUpdate() > 0 ? "Patient registered" : "Registration failed");
                } else if (choice == 2) {
                    ResultSet rs = con.createStatement().executeQuery("SELECT * FROM patients");
                    while (rs.next()) printPatient(rs);
                } else if (choice == 3) {
                    System.out.print("Patient ID: "); int id = sc.nextInt();
                    PreparedStatement ps = con.prepareStatement("SELECT * FROM patients WHERE patient_id=?");
                    ps.setInt(1,id); ResultSet rs = ps.executeQuery();
                    if (rs.next()) printPatient(rs); else System.out.println("Patient not found");
                } else if (choice == 4) {
                    System.out.print("Patient ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("New doctor name: "); String doctor = sc.nextLine();
                    System.out.print("New consultation fee: "); double fee = sc.nextDouble();
                    PreparedStatement ps = con.prepareStatement(
                        "UPDATE patients SET doctor_name=?, consultation_fee=? WHERE patient_id=?");
                    ps.setString(1,doctor); ps.setDouble(2,fee); ps.setInt(3,id);
                    System.out.println(ps.executeUpdate() > 0 ? "Patient details updated" : "Patient not found");
                } else if (choice == 5) {
                    System.out.print("Patient ID: "); int id = sc.nextInt();
                    PreparedStatement ps = con.prepareStatement("DELETE FROM patients WHERE patient_id=?");
                    ps.setInt(1,id);
                    System.out.println(ps.executeUpdate() > 0 ? "Patient deleted" : "Patient not found");
                } else if (choice == 6) {
                    System.out.print("Doctor name: "); String doctor = sc.nextLine();
                    PreparedStatement ps = con.prepareStatement("SELECT * FROM patients WHERE doctor_name=?");
                    ps.setString(1,doctor); ResultSet rs = ps.executeQuery();
                    while (rs.next()) printPatient(rs);
                }
            } while (choice != 7);
            con.close();
        } catch (Exception e) { System.out.println(e); }
        sc.close();
    }

    static void printPatient(ResultSet rs) throws SQLException {
        System.out.println(rs.getInt("patient_id") + " | " + rs.getString("patient_name")
            + " | Age: " + rs.getInt("age") + " | " + rs.getString("disease")
            + " | Dr. " + rs.getString("doctor_name") + " | Fee: " + rs.getDouble("consultation_fee"));
    }
}
