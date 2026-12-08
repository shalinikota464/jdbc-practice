import java.sql.*;
import java.util.Scanner;

public class BankingManagement {
    static final String URL = "jdbc:mysql://localhost:3306/bank_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            int choice;
            do {
                System.out.println("\n1.Create Account  2.Display  3.Search Account  4.Deposit  5.Withdraw  6.Exit");
                System.out.print("Choice: "); choice = sc.nextInt(); sc.nextLine();

                if (choice == 1) {
                    System.out.print("Account holder: "); String name = sc.nextLine();
                    System.out.print("Account number: "); String number = sc.nextLine();
                    System.out.print("Opening balance: "); double balance = sc.nextDouble();
                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO accounts(account_holder,account_number,balance) VALUES(?,?,?)");
                    ps.setString(1,name); ps.setString(2,number); ps.setBigDecimal(3, new java.math.BigDecimal(balance));
                    System.out.println(ps.executeUpdate() > 0 ? "Account created" : "Creation failed");
                } else if (choice == 2) {
                    ResultSet rs = con.createStatement().executeQuery("SELECT * FROM accounts");
                    while (rs.next()) printAccount(rs);
                } else if (choice == 3) {
                    System.out.print("Account number: "); String number = sc.nextLine();
                    PreparedStatement ps = con.prepareStatement("SELECT * FROM accounts WHERE account_number=?");
                    ps.setString(1,number); ResultSet rs = ps.executeQuery();
                    if (rs.next()) printAccount(rs); else System.out.println("Account not found");
                } else if (choice == 4 || choice == 5) {
                    System.out.print("Account number: "); String number = sc.nextLine();
                    System.out.print("Amount: "); double amount = sc.nextDouble(); sc.nextLine();
                    if (amount <= 0) {
                        System.out.println("Enter an amount greater than zero");
                        continue;
                    }
                    con.setAutoCommit(false);
                    PreparedStatement find = con.prepareStatement(
                        "SELECT account_id, balance FROM accounts WHERE account_number=? FOR UPDATE");
                    find.setString(1,number);
                    ResultSet rs = find.executeQuery();
                    if (!rs.next()) {
                        System.out.println("Account not found");
                        con.rollback();
                    } else {
                        int id = rs.getInt("account_id");
                        double balance = rs.getBigDecimal("balance").doubleValue();
                        if (choice == 5 && amount > balance) {
                            System.out.println("Insufficient balance");
                            con.rollback();
                        } else {
                            double newBalance = choice == 4 ? balance + amount : balance - amount;
                            PreparedStatement update = con.prepareStatement(
                                "UPDATE accounts SET balance=? WHERE account_id=?");
                            update.setBigDecimal(1, new java.math.BigDecimal(String.valueOf(newBalance)));
                            update.setInt(2,id);
                            update.executeUpdate();
                            con.commit();
                            System.out.println(choice == 4 ? "Deposit successful" : "Withdrawal successful");
                            System.out.println("New balance: " + newBalance);
                        }
                    }
                    con.setAutoCommit(true);
                }
            } while (choice != 6);
            con.close();
        } catch (Exception e) { System.out.println(e); }
        sc.close();
    }

    static void printAccount(ResultSet rs) throws SQLException {
        System.out.println(rs.getInt("account_id") + " | " + rs.getString("account_holder")
            + " | " + rs.getString("account_number") + " | Balance: " + rs.getBigDecimal("balance"));
    }
}
