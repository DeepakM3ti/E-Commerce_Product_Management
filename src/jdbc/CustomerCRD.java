package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerCRD {

    public static boolean register(Customer customer) {

        String sql = """
                INSERT INTO customers
                (username, password, customer_name, email, phone, address)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, customer.getUsername());
            ps.setString(2, customer.getPassword());
            ps.setString(3, customer.getCustomerName());
            ps.setString(4, customer.getEmail());
            ps.setString(5, customer.getPhone());
            ps.setString(6, customer.getAddress());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println(
                    "Customer registration error : "
                    + e.getMessage()
            );

            return false;
        }
    }

    public static Customer login(
            String username,
            String password) {

        String sql = """
                SELECT customer_id,
                       username,
                       password,
                       customer_name,
                       email,
                       phone,
                       address
                FROM customers
                WHERE username = ?
                AND password = ?
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Customer customer =
                        new Customer();

                customer.setCustomerId(
                        rs.getInt("customer_id")
                );

                customer.setUsername(
                        rs.getString("username")
                );

                customer.setPassword(
                        rs.getString("password")
                );

                customer.setCustomerName(
                        rs.getString("customer_name")
                );

                customer.setEmail(
                        rs.getString("email")
                );

                customer.setPhone(
                        rs.getString("phone")
                );

                customer.setAddress(
                        rs.getString("address")
                );

                return customer;
            }

        } catch (Exception e) {

            System.out.println(
                    "Customer login error : "
                    + e.getMessage()
            );
        }

        return null;
    }

    public static boolean isEmailExists(
            String email) {

        String sql = """
                SELECT customer_id
                FROM customers
                WHERE email = ?
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            System.out.println(
                    "Email checking error : "
                    + e.getMessage()
            );

            return false;
        }
    }

    public static boolean isPhoneExists(
            String phone) {

        String sql = """
                SELECT customer_id
                FROM customers
                WHERE phone = ?
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, phone);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            System.out.println(
                    "Mobile checking error : "
                    + e.getMessage()
            );

            return false;
        }
    }

    public static boolean isUsernameExists(
            String username) {

        String sql = """
                SELECT customer_id
                FROM customers
                WHERE username = ?
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            System.out.println(
                    "Username checking error : "
                    + e.getMessage()
            );

            return false;
        }
    }
    public static void viewAllCustomers() {

        String sql = """
                SELECT customer_id,
                       customer_name,
                       username,
                       email,
                       phone,
                       address
                FROM customers
                ORDER BY customer_id
                """;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println();
            System.out.println("==============================================");
            System.out.println("           ALL CUSTOMER DETAILS");
            System.out.println("==============================================");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println();
                System.out.println("Customer ID   : "
                        + rs.getInt("customer_id"));

                System.out.println("Customer Name : "
                        + rs.getString("customer_name"));

                System.out.println("Username      : "
                        + rs.getString("username"));

                System.out.println("Email         : "
                        + rs.getString("email"));

                System.out.println("Phone         : "
                        + rs.getString("phone"));

                System.out.println("Address       : "
                        + rs.getString("address"));

                System.out.println("----------------------------------------------");
            }

            if (!found) {

                System.out.println("No customers found.");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(
                    "Error viewing customers: "
                    + e.getMessage()
            );
        }
    }
}