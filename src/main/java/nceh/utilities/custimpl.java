package nceh.utilities;

import java.sql.*;
import java.util.Scanner;

import nceh.cms1.customer;
import nceh.cms1.custservices;

public class custimpl implements custservices {

    static Scanner sc = new Scanner(System.in);
    static final String DB_URL = "jdbc:mysql://localhost:3306/nceh";
    static final String USER = "root";
    static final String PASS = "123456";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    @Override
    public void custAdd() {
        try (Connection conn = getConnection()) {
            System.out.print("Enter customer ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter customer name: ");
            String name = sc.nextLine();

            System.out.print("Enter customer place: ");
            String place = sc.nextLine();

            System.out.print("Enter customer address: ");
            String address = sc.nextLine();

            System.out.print("Enter customer email: ");
            String email = sc.nextLine();

            System.out.print("Enter customer contact: ");
            long contact = sc.nextLong();

            String sql = "INSERT INTO customer (id, name, place, address, email, contact) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.setString(2, name);
            stmt.setString(3, place);
            stmt.setString(4, address);
            stmt.setString(5, email);
            stmt.setLong(6, contact);

            stmt.executeUpdate();
            System.out.println("Customer added to database.");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Customer already exists with this ID.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public customer custSearch(int id) {
        try (Connection conn = getConnection()) {
            String sql = "SELECT * FROM customer WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("place"),
                        rs.getString("address"),
                        rs.getString("email"),
                        rs.getLong("contact")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void removecustomer(int id) {
        try (Connection conn = getConnection()) {
            String sql = "DELETE FROM customer WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            int affected = stmt.executeUpdate();

            if (affected > 0) {
                System.out.println("Customer removed successfully.");
            } else {
                System.out.println("Customer ID not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void printcust() {
        try (Connection conn = getConnection()) {
            String sql = "SELECT * FROM customer";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            if (!rs.isBeforeFirst()) {
                System.out.println("No customers found.");
            } else {
                while (rs.next()) {
                    System.out.println(new customer(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("place"),
                            rs.getString("address"),
                            rs.getString("email"),
                            rs.getLong("contact")
                    ));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        custimpl c = new custimpl();

        while (true) {
            System.out.println("\n1. Add customer");
            System.out.println("2. Remove customer by ID");
            System.out.println("3. Search customer");
            System.out.println("4. Print all customers");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    c.custAdd();
                    break;
                case 2:
                    System.out.print("Enter customer ID: ");
                    int id = sc.nextInt();
                    c.removecustomer(id);
                    break;
                case 3:
                    System.out.print("Enter customer ID: ");
                    id = sc.nextInt();
                    customer cust = c.custSearch(id);
                    if (cust != null) {
                        System.out.println(cust);
                    } else {
                        System.out.println("Customer not found.");
                    }
                    break;
                case 4:
                    c.printcust();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
