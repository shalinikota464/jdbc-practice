import java.sql.*;
import java.util.Scanner;

public class LibraryManagement {
    static final String URL = "jdbc:mysql://localhost:3306/library_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            int choice;

            do {
                System.out.println("\n1.Insert  2.Display  3.Search  4.Update  5.Delete  6.Available Books  7.Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.print("Book name: ");
                    String name = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Available copies: ");
                    int copies = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO books(book_name,author,price,available_copies) VALUES(?,?,?,?)");
                    ps.setString(1, name); ps.setString(2, author);
                    ps.setDouble(3, price); ps.setInt(4, copies);
                    System.out.println(ps.executeUpdate() > 0 ? "Book inserted" : "Insert failed");
                } else if (choice == 2 || choice == 6) {
                    String sql = choice == 2 ? "SELECT * FROM books" :
                        "SELECT * FROM books WHERE available_copies > 0";
                    ResultSet rs = con.createStatement().executeQuery(sql);
                    while (rs.next()) printBook(rs);
                } else if (choice == 3) {
                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    PreparedStatement ps = con.prepareStatement("SELECT * FROM books WHERE book_id=?");
                    ps.setInt(1, id);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) printBook(rs); else System.out.println("Book not found");
                } else if (choice == 4) {
                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    System.out.print("New price: ");
                    double price = sc.nextDouble();
                    System.out.print("New available copies: ");
                    int copies = sc.nextInt();
                    PreparedStatement ps = con.prepareStatement(
                        "UPDATE books SET price=?, available_copies=? WHERE book_id=?");
                    ps.setDouble(1, price); ps.setInt(2, copies); ps.setInt(3, id);
                    System.out.println(ps.executeUpdate() > 0 ? "Book updated" : "Book not found");
                } else if (choice == 5) {
                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    PreparedStatement ps = con.prepareStatement("DELETE FROM books WHERE book_id=?");
                    ps.setInt(1, id);
                    System.out.println(ps.executeUpdate() > 0 ? "Book deleted" : "Book not found");
                }
            } while (choice != 7);
            con.close();
        } catch (Exception e) { System.out.println(e); }
        sc.close();
    }

    static void printBook(ResultSet rs) throws SQLException {
        System.out.println(rs.getInt("book_id") + " | " + rs.getString("book_name")
            + " | " + rs.getString("author") + " | " + rs.getDouble("price")
            + " | Copies: " + rs.getInt("available_copies"));
    }
}
